package model;

import org.json.JSONObject;

import persistence.Writable;

// Represents an interaction with a sponsor lead 
public class Interaction implements Writable {
    private int id;
    private String type;
    private String notes;
    private String date;
    private boolean isImportant;

    // requires: type must be one of: "meeting", "email", "message" or "in-person"
    // date must be in format DD/MM/YYYY
    // effects: constructs an interaction with the initial field values
    public Interaction(int id, String type, String notes, String date, boolean isImportant) {
        this.id = id;
        this.type = type;
        this.notes = notes;
        this.date = date;
        this.isImportant = isImportant;
    }

    // modifies: this
    // effects: toggles the importance of interaction
    public void toggleImportance() {
        isImportant = !isImportant;
    }

    public void setNotes(String notes) {
        EventLog.getInstance().logEvent(new Event("Edited Interaction notes with ID:" + this.id + "\n From: " + this.notes + " to " + notes));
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

    // effects: displays detailed information about an interaction
    @Override 
    public String toString() {
        return
                "Interaction Id: " + getId() + "\n"
                + "Type: " + getType() + "\n"
                + "Notes: " + getNotes() + "\n"
                + "Date: " + getDate() + "\n"
                + "Important: " + (isImportant() ? "Yes" : "No") + "\n";
    }

    // effects: returns object with field values as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("type", type);
        json.put("notes", notes);
        json.put("date", date);
        json.put("isImportant", isImportant);
        return json;
    }

}

