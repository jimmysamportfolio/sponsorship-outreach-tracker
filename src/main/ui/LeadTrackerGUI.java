package ui;

import java.awt.BorderLayout;

import model.Event;
import model.EventLog;
import model.LeadTracker;
import persistence.JsonReader;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;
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
    private LeadTrackerControlPanel controlPanel;
    private LeadTrackerDisplayPanel displayPanel;

    // EFFECTS: Constructs the main application GUI window.
    // Sets title, layout, size, and initializes GUI component.
    public LeadTrackerGUI() {
        super(TITLE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(GUI_WIDTH, GUI_HEIGHT);
        setLayout(new BorderLayout());
        setUndecorated(false);
        pack();
        jsonReader = new JsonReader(JSON_DATA_LOCATION);
        startingPrompt();
        displayPanel = new LeadTrackerDisplayPanel(this, leadTracker);
        controlPanel = new LeadTrackerControlPanel(this, leadTracker, displayPanel);
        add(controlPanel, BorderLayout.WEST);
        add(new JScrollPane(displayPanel), BorderLayout.CENTER);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logEventsToConsole();  
                dispose();
            }
        });
    }

    private void logEventsToConsole() {
        EventLog eventLog = EventLog.getInstance();
        for (Event e : eventLog) {
            System.out.println(e);
        }
    }

    // MODIFIES: this
    // EFFECTS: Prompts user to either create a new lead tracker app or load the
    // existing one from file.
    private void startingPrompt() {
        String[] options = { "Create New", "Load from File" };
        int choice = JOptionPane.showOptionDialog(
                this,
                "Would you like to create a new Lead Tracker or load from file?",
                "Welcome",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == JOptionPane.YES_OPTION) {
            createNewLeadTracker();
        } else if (choice == JOptionPane.NO_OPTION) {
            loadLeadTrackerFromFile();
        } else {
            System.exit(0);
        }
    }

    // MODIIES: this
    // EFFECTS: Creates a new empty leadTracker instance with only name
    private void createNewLeadTracker() {
        boolean keepGoing = true;
        while (keepGoing) {
            String name = JOptionPane.showInputDialog(this, "Enter name for new Lead Tracker:");
            if (name == null) {
                // User clicked "Cancel" or closed the dialog
                keepGoing = false;
                System.exit(0);
            } else if (!name.trim().isEmpty()) {
                leadTracker = new LeadTracker(name);
                keepGoing = false;
            } else {
                JOptionPane.showMessageDialog(this, "Name cannot be empty. Try again.");
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: Loads an existing lead tracker from file
    private void loadLeadTrackerFromFile() {
        boolean keepGoing = true;
        while (keepGoing) {
            try {
                leadTracker = jsonReader.read();
                keepGoing = false;
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Unable to load from file",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

}
