package ui;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import model.LeadTracker;
import model.Sponsor;

// Represents a panel that displays all Sponsors added to the Lead Tracker
public class LeadTrackerDisplayPanel extends JPanel {
    private JFrame parent;

    // EFFECTS: Constructs the display pannel and initializes its layout 
    public LeadTrackerDisplayPanel(JFrame parent, LeadTracker leadTracker) {
        this.parent = parent;
        setLayout(new BorderLayout());
        refreshSponsorList(leadTracker.getSponsors());
    }

    // EFFECTS: Refreshes and displays the sponsor list with the new given sponsors
    public void refreshSponsorList(List<Sponsor> sponsors) {
        removeAll();
        JPanel sponsorListPanel = new JPanel();
        sponsorListPanel.setLayout(new BoxLayout(sponsorListPanel, BoxLayout.Y_AXIS));
        for (Sponsor sponsor : sponsors) {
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
