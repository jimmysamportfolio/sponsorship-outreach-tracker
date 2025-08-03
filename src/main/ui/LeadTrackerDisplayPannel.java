package ui;

import javax.swing.*;
import java.awt.*;

import model.LeadTracker;
import model.Sponsor;

// Represents a panel that displays all Sponsors added to the Lead Tracker
public class LeadTrackerDisplayPannel extends JPanel {
    private LeadTracker leadTracker;
    private JFrame parent;

    // EFFECTS: Constructs the display pannel and initializes its layout 
    public LeadTrackerDisplayPannel(JFrame parent, LeadTracker leadTracker) {
        this.leadTracker = leadTracker;
        this.parent = parent;
        setLayout(new BorderLayout());
        refreshSponsorList();
    }

    // MODIFIES: leadTracker
    // EFFECTS: Refreshes and displays the sponsor list
    public void refreshSponsorList() {
        removeAll();
        JPanel sponsorListPanel = new JPanel();
        sponsorListPanel.setLayout(new BoxLayout(sponsorListPanel, BoxLayout.Y_AXIS));
        for (Sponsor sponsor : leadTracker.getSponsors()) {
            JPanel row = new JPanel(new BorderLayout());
            JLabel title = new JLabel(sponsor.getName() + " (" + sponsor.getCompany() + ")");
            JButton detailsButton = new JButton("Details");
            detailsButton.addActionListener(e -> new SponsorDetailPanel(parent, sponsor));
            row.add(title, BorderLayout.CENTER);
            row.add(detailsButton, BorderLayout.EAST);
            row.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            sponsorListPanel.add(row);
        }
        JScrollPane scrollPane = new JScrollPane(sponsorListPanel);
        add(scrollPane, BorderLayout.CENTER);

        revalidate();
        repaint();
    }
    

}
