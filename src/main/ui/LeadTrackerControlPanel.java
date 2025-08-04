package ui;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.LeadTracker;
import model.Sponsor;
import persistence.JsonWriter;

// Represents a panel with user controls
// Handles user interactions 
public class LeadTrackerControlPanel extends JPanel {
    private static final String JSON_DATA_LOCATION = "./data/leadtracker.json";

    private LeadTracker leadTracker;
    private JButton addSponsorButton;
    private JButton saveButton;
    private LeadTrackerDisplayPanel displayPanel;
    private JFrame parent;
    private JButton showIndustryChartButton;
    private JButton filterButton;
    private JButton resetFilterButton;

    private JsonWriter jsonWriter;

    // EFFECTS: Constructs the control pannel with buttons and event handlers
    public LeadTrackerControlPanel(JFrame parent, LeadTracker leadTracker, LeadTrackerDisplayPanel displayPanel) {
        this.leadTracker = leadTracker;
        this.displayPanel = displayPanel;
        this.parent = parent;
        jsonWriter = new JsonWriter(JSON_DATA_LOCATION);

        initButtons();
        addButtonsToPanel();
        addEventListeners();
    }

    // MODIFIES: this
    // EFFECTS: Initializes all buttons
    private void initButtons() {
        addSponsorButton = new JButton("Add Sponsor");
        saveButton = new JButton("Save");
        showIndustryChartButton = new JButton("View industry chart");
        filterButton = new JButton("Filter");
        resetFilterButton = new JButton("Reset Filter");
    }

    // MODIFIES: this
    // EFFECTS: Adds the buttons required in the panel to the panel
    private void addButtonsToPanel() {
        add(addSponsorButton);
        add(saveButton);
        add(showIndustryChartButton);
        add(filterButton);
        add(resetFilterButton);
    }

    // MODIFIES: this
    // EFFECTS: Adds event listeners to the panel
    private void addEventListeners() {
        addSponsorButton.addActionListener(e -> handleAddSponsor());
        saveButton.addActionListener(e -> handleSaveApplication());
        showIndustryChartButton.addActionListener(e -> handleShowIndustryChart());
        filterButton.addActionListener(e -> handleFilter());
        resetFilterButton.addActionListener(e -> handleResetFilter());
    }

    // MODIFIES: displayPanel
    // EFFECTS: Prompts the user to select a filter option and criteria, then
    // filters the sponsor list
    private void handleFilter() {
        
    }

    // EFFECTS: Checks if a sponsor matches the given filter type and criteria
    private boolean matchesFilter(Sponsor sponsor, String filterType, String criteria) {
        
        }
    }

    // MODIFIES: displayPanel
    // EFFECTS: Resets the display to show all sponsors
    private void handleResetFilter() {
        
    }

    // EFFECTS: Displays a chart showing sponsor distribution by industry
    private void handleShowIndustryChart() {
        JDialog dialog = new JDialog(parent, "Industry Chart", true);
        IndustryBarChartPanel chart = new IndustryBarChartPanel(leadTracker);
        dialog.add(chart);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setVisible(true);
    }

    // MODIFIES: leadTracker, displayPanel
    // EFFECTS: Prompts user for sponsor details and adds new sponsor
    private void handleAddSponsor() {
        Sponsor sponsor = promptForSponsor();
        if (sponsor == null) {
            JOptionPane.showMessageDialog(parent, "Failed to add sponsor. Please enter complete fields.");
            return;
        }
        leadTracker.addSponsor(sponsor);
        JOptionPane.showMessageDialog(parent, "Sponsor added successfully.");
        displayPanel.refreshSponsorList(leadTracker.getSponsors());
    }

    // EFFECTS: prompts user to enter sponsor information
    private Sponsor promptForSponsor() {
        int id = leadTracker.getNumSponsors();
        String name = JOptionPane.showInputDialog(parent, "Enter sponsor name:");
        String company = JOptionPane.showInputDialog(parent, "Enter company:");
        String position = JOptionPane.showInputDialog(parent, "Enter position:");
        String industry = JOptionPane.showInputDialog(parent, "Enter industry:");
        String contact = JOptionPane.showInputDialog(parent, "Enter contact info:");
        String notes = JOptionPane.showInputDialog(parent, "Enter notes:");
        if (isNullOrEmpty(name) || isNullOrEmpty(company) || isNullOrEmpty(position)
                || isNullOrEmpty(industry) || isNullOrEmpty(contact) || isNullOrEmpty(notes)) {
            return null;
        }
        return new Sponsor(id, name, company, position, industry, contact, notes);
    }

    // EFFECTS: returns true if s is empty or null
    private boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // MODIFIES: jsonWriter
    // EFFECTS: Handles Saving the application to file
    private void handleSaveApplication() {
        try {
            jsonWriter.open();
            jsonWriter.write(leadTracker);
            jsonWriter.close();
            JOptionPane.showMessageDialog(parent, "Succesfully saved application");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(parent, "Unable to save to file");
        }
    }

}