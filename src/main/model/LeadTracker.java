package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.ArrayList;
import java.util.List;

// represents a leadtracker with name and sponsors in the tracker
public class LeadTracker implements Writable {
    private String name;
    private List<Sponsor> sponsors;
    
    // effects: constructs a lead tracker with a name and empty list of leads
    public LeadTracker(String name) {
        this.name = name;
        sponsors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // modifies: this
    // effects: adds sponsors to this lead tracker
    public void addSponsor(Sponsor sponsor) {
        sponsors.add(sponsor);
        EventLog.getInstance().logEvent(new Event("Added sponsor to lead tracker"));
    }

    // effects: returns an unmodifiable list of sponsors in the lead tracker 
    public List<Sponsor> getSponsors() {
        return sponsors;
    }

    // effects: returns the number of sponsors in this lead tracker
    public int getNumSponsors() {
        return sponsors.size();
    }

    // effects: Logs filtering sponsors
    public void logFilteringSponsors(String typeAndCriteria) {
        EventLog.getInstance().logEvent(new Event("Filtered sponsors by " + typeAndCriteria));
    }

    public void logResettingSponsorFilter() {
        EventLog.getInstance().logEvent(new Event("Reset Sponsor Filter"));
    }

    public void logSavingToFile() {
        
    }

    // effects: returns object with fields as a JSONObject 
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("sponsors", sponsorsToJson());
        return json;
    }

    // effects: returns sponsors in this lead tracker as a JSON Array
    private JSONArray sponsorsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Sponsor s : sponsors) {
            jsonArray.put(s.toJson());
        }
        return jsonArray;

    }

}
