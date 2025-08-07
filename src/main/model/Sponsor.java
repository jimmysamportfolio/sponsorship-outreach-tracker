package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.util.ArrayList;

// Represents a sponsorship lead with an id name, company name, position, industry, event(s) 
// interested in, notes, contact information, 
// interaction log, deliverables and the POC 
public class Sponsor implements Writable {
    private int id;
    private String name;
    private String company;
    private String position;
    private String industry;
    private List<Interaction> interactions;
    private String notes;
    private String contact;

    // effects: constructs a sponsor with an id, name, company name, position,
    // industry, 
    // contact information, and initializes with 0 interactions,
    public Sponsor(int id, String name, String company, String position, String industry,
            String notes, String contact) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.position = position;
        this.industry = industry;
        interactions = new ArrayList<Interaction>();
        this.notes = notes;
        this.contact = contact;
    }

    // modifies: this
    // effects: adds an interaction to the list of interactions with a sponsor
    public void addInteraction(Interaction interaction) {
        interactions.add(interaction);
        EventLog.getInstance().logEvent(new Event("Add interaction to " + this.name));
    }

    public List<Interaction> getInteractions() {
        return interactions;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public String getIndustry() {
        return industry;
    }

    public String getNotes() {
        return notes;
    }

    public String getContact() {
        return contact;
    }

    // EFFECTS: returns object fields as a JSONObject 
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("name", name);
        json.put("company", company);
        json.put("position", position);
        json.put("industry", industry);
        json.put("interactions", interactionsToJson());
        json.put("notes", notes);
        json.put("contact", contact);
        return json;
    }

    // EFFECTS: returns sponsor interactions as a JSONArray
    private JSONArray interactionsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Interaction i : interactions) {
            jsonArray.put(i.toJson());
        }

        return jsonArray;
    }
}
