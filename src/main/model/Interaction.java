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

    public void setType(String type) {
        this.type = type;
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

    @Override
    public String toString() {
        return "Interaction id: " + id + "\n"
                + "Type: " + type + "\n"
                + "Date: " + date + "\n"
                + "Notes: " + notes + "\n"
                + "Important: " + (isImportant ? "Yes" : "No") + "\n"
                + "Sponsor: " + sponsor.getName();
    }
}