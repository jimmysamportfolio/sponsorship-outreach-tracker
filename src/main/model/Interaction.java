package model;


// Represents an interaction with a sponsor lead 
public class Interaction {
    private int id;
    private String type;
    private String notes;
    private String date;
    private boolean isImportant;
    private Sponsor sponsor; 

    // requires: notes must contain < 500 chars AND type must be one of: "meeting", "email", "message" or "in-person"
    // date must be in format DD/MM/YYYY
    // effects: constructs an interaction with the initial field values
    public Interaction() {

    }

    // modifies: this
    // effects: toggles the importance of interaction
    public void toggleImportance() {

    }
 
    public void setType() {

    }

    public void setNotes() {

    }

    public int getId() {

    }

    public String getNotes() {

    }

    public String getType() {

    }

    public String getDate() {

    }

    public boolean IsImportant() {

    }

    public Sponsor getSponsor() {

    }
}