package ui;

import model.Interaction;
import model.Sponsor;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// Represents a popup window that displays detailed information about a sponsor.
public class SponsorDetailPanel extends JDialog {
    private Sponsor sponsor;
    private static final String TAB = "    ";
    private JTextArea sponsorDetails;
    private JPanel interactionPanel;
    private JFrame parent;

    // EFFECTS: Constructs a panel with information about the sponsor, as well as
    // the option to add an interaction
    public SponsorDetailPanel(JFrame parent, Sponsor sponsor) {
        super(parent, "Sponsor Details: " + sponsor.getName(), true);
        this.sponsor = sponsor;
        this.parent = parent;

        setLayout(new BorderLayout());
        setSize(600, 400);
        setLocationRelativeTo(parent);

        setupSplitPane(sponsor);

        // Buttons: Add Interaction + Close
        JButton addInteractionButton = new JButton("Add Interaction");
        addInteractionButton.addActionListener(e -> handleAddInteraction());

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addInteractionButton);
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void setupSplitPane(Sponsor sponsor) {
        // Left pane: sponsor info
        sponsorDetails = new JTextArea();
        sponsorDetails.setEditable(false);
        sponsorDetails.setText(formatSponsorInformation());

        // Right pane: interaction panel
        interactionPanel = new JPanel();
        interactionPanel.setLayout(new BoxLayout(interactionPanel, BoxLayout.Y_AXIS));
        refreshInteractionDisplay();

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(sponsorDetails), new JScrollPane(interactionPanel));
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: repopulates the interaction panel with current interaction data and
    // edit buttons
    private void refreshInteractionDisplay() {
        interactionPanel.removeAll();
        List<Interaction> interactions = sponsor.getInteractions();
        if (interactions.isEmpty()) {
            interactionPanel.add(new JLabel("No interactions yet."));
        } else {
            for (Interaction i : interactions) {
                addInteractionRow(i);
            }
        }
        interactionPanel.revalidate();
        interactionPanel.repaint();
    }

    private void addInteractionRow(Interaction i) {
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
        interactionPanel.add(row);
    }

    // EFFECTS: Handles adding interactions to the sponsor
    private void handleAddInteraction() {
        // Retrieving information necessary
        int id = sponsor.getInteractions().size();
        String type = JOptionPane.showInputDialog(this, "Enter interaction type:");
        String notes = JOptionPane.showInputDialog(this, "Enter interaction notes:");
        String date = JOptionPane.showInputDialog(this, "Date:");
        if (isNullOrEmpty(type) || isNullOrEmpty(notes) || isNullOrEmpty(date)) {
            JOptionPane.showMessageDialog(parent, "Failed to add Interaction. Please enter complete fields.");
            return;
        }
        int result = JOptionPane.showConfirmDialog(this, "Is this interaction important?",
                "Importance", JOptionPane.YES_NO_OPTION);
        boolean importance = (result == JOptionPane.YES_OPTION);

        // Creating new interaction
        Interaction interaction = new Interaction(id, type, notes, date, importance);
        sponsor.addInteraction(interaction);

        // Refresh interaction display
        refreshInteractionDisplay();
    }

    // EFFECTS: Prompts user to edit notes for the given interaction and updates the
    // display
    private void handleEditInteractionNotes(Interaction interaction) {
        String newNotes = JOptionPane.showInputDialog(this, "Edit notes:", interaction.getNotes());
        if (newNotes != null) {
            interaction.setNotes(newNotes);
            refreshInteractionDisplay();
        }
    }

    // EFFECTS: returns true if string is null or empty after trimming
    private boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // EFFECTS: Returns a formatted string of sponsor information
    private String formatSponsorInformation() {
        StringBuilder sb = new StringBuilder();
        sb.append("Id: ").append(sponsor.getId()).append("\n");
        sb.append("Name: ").append(sponsor.getName()).append("\n");
        sb.append("Company: ").append(sponsor.getCompany()).append("\n");
        sb.append("Position: ").append(sponsor.getPosition()).append("\n");
        sb.append("Industry: ").append(sponsor.getIndustry()).append("\n");
        sb.append("Notes: ").append(sponsor.getNotes()).append("\n");
        sb.append("Contact: ").append(sponsor.getContact()).append("\n");
        if (sponsor.getInteractions().isEmpty()) {
            sb.append("No interactions yet.\n");
        } else {
            sb.append("Interactions:\n");
            for (int i = 0; i < sponsor.getInteractions().size(); i++) {
                sb.append(TAB).append(i + 1)
                        .append(sponsor.getInteractions().get(i).getType())
                        .append(" — ").append(sponsor.getInteractions().get(i).getNotes())
                        .append("\n");
            }
        }
        return sb.toString();
    }

}
