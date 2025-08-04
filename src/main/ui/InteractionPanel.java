package ui;

import model.Interaction;
import model.Sponsor;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * A panel for displaying and modifying a sponsor's interactions.
 */
public class InteractionPanel extends JPanel {
    private Sponsor sponsor;
    private JFrame parent;

    /**
     * REQUIRES: parent and sponsor are non-null
     * MODIFIES: this
     * EFFECTS: creates a panel displaying all of the sponsor’s interactions,
     *          and allows adding or editing them
     */
    public InteractionPanel(JFrame parent, Sponsor sponsor) {
        this.parent = parent;
        this.sponsor = sponsor;
        setLayout(new BorderLayout());

        JPanel interactionContainer = new JPanel();
        interactionContainer.setLayout(new BoxLayout(interactionContainer, BoxLayout.Y_AXIS));

        JScrollPane scrollPane = new JScrollPane(interactionContainer);
        add(scrollPane, BorderLayout.CENTER);

        JButton addInteractionButton = new JButton("Add Interaction");
        addInteractionButton.addActionListener(e -> handleAddInteraction(interactionContainer));
        add(addInteractionButton, BorderLayout.SOUTH);
        refreshInteractionDisplay(interactionContainer);
    }

    /**
     * MODIFIES: interactionContainer
     * EFFECTS: populates the interaction container with all interactions from sponsor
     */
    private void refreshInteractionDisplay(JPanel interactionContainer) {
        interactionContainer.removeAll();
        List<Interaction> interactions = sponsor.getInteractions();

        if (interactions.isEmpty()) {
            interactionContainer.add(new JLabel("No interactions yet."));
        } else {
            for (Interaction i : interactions) {
                interactionContainer.add(buildInteractionRow(i));
            }
        }

        interactionContainer.revalidate();
        interactionContainer.repaint();
    }

    
    // EFFECTS: creates and returns a visual row for displaying an interaction
    private JPanel buildInteractionRow(Interaction i) {
        JPanel row = new JPanel(new BorderLayout());
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);

        infoPanel.add(new JLabel("ID: " + i.getId()));
        infoPanel.add(new JLabel("Type: " + i.getType()));
        infoPanel.add(new JLabel("Notes: " + i.getNotes()));
        infoPanel.add(new JLabel("Date: " + i.getDate()));
        infoPanel.add(new JLabel(i.isImportant() ? "IMPORTANT" : "Not Important"));

        JButton editButton = new JButton("Edit Notes");
        editButton.addActionListener(e -> handleEditInteractionNotes(i));

        row.add(infoPanel, BorderLayout.CENTER);
        row.add(editButton, BorderLayout.EAST);
        row.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        return row;
    }

    
    // MODIFIES: sponsor, interactionContainer
    // EFFECTS: prompts user to enter new interaction info and adds it to sponsor;
    //          updates the interaction panel
    private void handleAddInteraction(JPanel interactionContainer) {
        int id = sponsor.getInteractions().size();
        String type = JOptionPane.showInputDialog(parent, "Enter interaction type:");
        String notes = JOptionPane.showInputDialog(parent, "Enter interaction notes:");
        String date = JOptionPane.showInputDialog(parent, "Enter date:");

        if (isNullOrEmpty(type) || isNullOrEmpty(notes) || isNullOrEmpty(date)) {
            JOptionPane.showMessageDialog(parent, "Failed to add Interaction. Please enter complete fields.");
            return;
        }

        boolean importance = JOptionPane.showConfirmDialog(parent,
                "Is this interaction important?", "Importance", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;

        Interaction interaction = new Interaction(id, type, notes, date, importance);
        sponsor.addInteraction(interaction);

        refreshInteractionDisplay(interactionContainer);
    }

    /**
     * MODIFIES: interaction
     * EFFECTS: prompts user to update notes for the given interaction and refreshes display
     */
    private void handleEditInteractionNotes(Interaction interaction) {
        String newNotes = JOptionPane.showInputDialog(parent, "Edit notes:", interaction.getNotes());
        if (newNotes != null) {
            interaction.setNotes(newNotes);
            revalidate();
            repaint();
        }
    }

    /**
     * EFFECTS: returns true if string is null or empty after trimming
     */
    private boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}