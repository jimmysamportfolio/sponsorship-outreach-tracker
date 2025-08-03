package ui;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.LeadTracker;
import model.Sponsor;
import persistence.JsonReader;
import persistence.JsonWriter;

// Represents a panel with user controls
// Handles user interactions 
public class LeadTrackerControlPanel extends JPanel {
    private static final String JSON_DATA_LOCATION = "./data/leadtracker.json";

    private LeadTracker leadTracker;
    private JButton addSponsorButton;
    private JButton saveButton;
    private JButton loadButton;
    private LeadTrackerDisplayPanel displayPanel;
    private JFrame parent;

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: Constructs the control pannel with buttons and event handlers
    public LeadTrackerControlPanel(JFrame parent, LeadTracker leadTracker, LeadTrackerDisplayPanel displayPanel) {
        this.leadTracker = leadTracker;
        this.displayPanel = displayPanel;
        this.parent = parent;
        jsonWriter = new JsonWriter(JSON_DATA_LOCATION);
        jsonReader = new JsonReader(JSON_DATA_LOCATION);

        initButtons();
        addButtonsToPanel();
        addEventListeners();
    }

    // MODIFIES: this
    // EFFECTS: Initializes all buttons
    private void initButtons() {
        addSponsorButton = new JButton("Add Sponsor");
        saveButton = new JButton("Save");
        loadButton = new JButton("Load");
    }

    // MODIFIES: this
    // EFFECTS: Adds ONLY the buttons required in the panel to the panel
    private void addButtonsToPanel() {
        add(addSponsorButton);
        add(saveButton);
        add(loadButton);
    }

    // MODIFIES: this
    // EFFECTS: Adds event listeners to the panel
    private void addEventListeners() {
        addSponsorButton.addActionListener(e -> handleAddSponsor());
        saveButton.addActionListener(e -> handleSaveApplication());
        loadButton.addActionListener(e -> handleLoadApplication());
    }

    // MODIFIES: leadTracker
    // EFFECTS: Prompts user for sponsor details and adds new sponsor
    private void handleAddSponsor() {
        Sponsor sponsor = promptForSponsor();
        if (sponsor == null) {
            JOptionPane.showMessageDialog(parent, "Failed to add sponsor. Please enter complete fields.");
            return;
        }
        leadTracker.addSponsor(sponsor);
        JOptionPane.showMessageDialog(parent, "Sponsor added successfully.");
        displayPanel.refreshSponsorList();
    }

    private Sponsor promptForSponsor() {
        int id = leadTracker.getNumSponsors();
        String name = JOptionPane.showInputDialog(parent, "Enter sponsor name:");
        String company = JOptionPane.showInputDialog(parent, "Enter company:");
        String position = JOptionPane.showInputDialog(parent, "Enter position:");
        String industry = JOptionPane.showInputDialog(parent, "Enter industry:");
        String contact = JOptionPane.showInputDialog(parent, "Enter contact info:");
        String notes = JOptionPane.showInputDialog(parent, "Enter notes:");
        if (notes == null || name == null || company == null
                || position == null || industry == null || contact == null) {
            return null;
        }
        return new Sponsor(id, name, company, position, industry, contact, notes);
    }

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

    // MODIFIES: leadTracker
    // EFFECTS: Handles loading applications to file
    private void handleLoadApplication() {
        try {
            leadTracker = jsonReader.read();
            JOptionPane.showMessageDialog(parent, "Succesfully saved application");
            displayPanel.refreshSponsorList();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(parent, "An error occured while reading from file");
        }
    }

}
