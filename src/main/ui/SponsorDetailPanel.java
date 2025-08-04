package ui;

import model.Sponsor;

import javax.swing.*;
import java.awt.*;

/**
 * Represents a dialog window that displays details about a sponsor
 * and their associated interactions.
 */
public class SponsorDetailPanel extends JDialog {
    private Sponsor sponsor;
    private JTextArea sponsorDetails;
    private JFrame parent;
    private InteractionPanel interactionPanel;

    // EFFECTS: constructs a modal dialog displaying sponsor info and
    // associated interaction panel
    public SponsorDetailPanel(JFrame parent, Sponsor sponsor) {
        super(parent, "Sponsor Details: " + sponsor.getName(), true);
        this.sponsor = sponsor;
        this.parent = parent;

        setLayout(new BorderLayout());
        setSize(600, 400);
        setLocationRelativeTo(parent);

        setupSplitPane();

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: initializes the left and right panes with sponsor and interaction
    // info
    private void setupSplitPane() {
        sponsorDetails = new JTextArea();
        sponsorDetails.setEditable(false);
        sponsorDetails.setText(formatSponsorInformation());

        interactionPanel = new InteractionPanel(parent, sponsor);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(sponsorDetails), interactionPanel);
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);
    }

    // EFFECTS: returns formatted sponsor information as a string
    private String formatSponsorInformation() {
        StringBuilder sb = new StringBuilder();
        sb.append("Id: ").append(sponsor.getId()).append("\n");
        sb.append("Name: ").append(sponsor.getName()).append("\n");
        sb.append("Company: ").append(sponsor.getCompany()).append("\n");
        sb.append("Position: ").append(sponsor.getPosition()).append("\n");
        sb.append("Industry: ").append(sponsor.getIndustry()).append("\n");
        sb.append("Notes: ").append(sponsor.getNotes()).append("\n");
        sb.append("Contact: ").append(sponsor.getContact()).append("\n");
        return sb.toString();
    }
}