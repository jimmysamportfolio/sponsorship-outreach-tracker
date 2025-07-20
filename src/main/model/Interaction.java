package model;

// Represents an interaction with a sponsor lead 
public class Interaction {
    private int id;
    private String type;
    private String notes;
    private String date;
    private boolean isImportant;
    private Sponsor sponsor;

    // requires: type must be one of: "meeting", "email", "message" or "in-person"
    // date must be in format DD/MM/YYYY
    // effects: constructs an interaction with the initial field values
    public Interaction(int id, String type, String notes, String date, boolean isImportant, Sponsor sponsor) {
        this.id = id;
        this.type = type;
        this.notes = notes;
        this.date = date;
        this.isImportant = isImportant;
        this.sponsor = sponsor;
    }

    // modifies: this
    // effects: toggles the importance of interaction
    public void toggleImportance() {
        isImportant = !isImportant;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public String getNotes() {
        return notes;
    }

    public String getType() {
        return type;
    }

    public String getDate() {
        return date;
    }

    public boolean isImportant() {
        return isImportant;
    }

    public Sponsor getSponsor() {
        return sponsor;
    }

    // effects: displays detailed information about an interaction
    @Override 
    public String toString() {
        return
                "Interaction Id: " + getId() + "\n"
                + "Type: " + getType() + "\n"
                + "Notes: " + getNotes() + "\n"
                + "Date: " + getDate() + "\n"
                + "Important: " + (isImportant() ? "Yes" : "No") + "\n"
                + "Sponsor: " + getSponsor().getName() + "\n";
    }

}

