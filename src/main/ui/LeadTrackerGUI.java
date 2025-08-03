package ui;

import java.awt.BorderLayout;

import model.LeadTracker;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import java.io.IOException;

// Represents the main application window.
// Sets up layout and contains control and display panels.
public class LeadTrackerGUI extends JFrame {
    private static final String TITLE = "Sponsor Lead Tracker";
    private static final int GUI_WIDTH = 1000;
    private static final int GUI_HEIGHT = 800;
    private static final String JSON_DATA_LOCATION = "./data/leadTracker.json";
    
    private LeadTracker leadTracker;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    
    // EFFECTS: Constructs the main application GUI window.
    // Sets title, layout, size, and initializes GUI component.
    public LeadTrackerGUI() {
        super(TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(GUI_WIDTH, GUI_HEIGHT);
        setLayout(new BorderLayout());
        setVisible(true);
        setUndecorated(false);
        pack();
    }
    
    // MODIFIES: this
    // EFFECTS: Prompts user to either create a new lead tracker app or load the existing one from file. 
    private void startingPrompt() {

    }

    // MODIIES: this
    // EFFECTS: Creates a new empty leadTracker instance with only name
    private void createNewLeadTracker() {

    }

    // MODIFIES: this
    // EFFECTS: Loads an existing lead tracker from file
    private void loadLeadTrackerFromFile() {

    }




}
