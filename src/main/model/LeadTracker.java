package model;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadTracker {
    private String name;
    private List<Sponsor> sponsors;
    
    // effects: constructs a lead tracker with a name and empty list of leads
    public LeadTracker() {

    }

    public String getName() {
        return name;
    }

    // modifies: this
    // effects: adds sponsors to this lead tracker
    public void addSponsor(Sponsor sponsor) {

    }

    // effects: returns an unmodifiable list of sponsors in the lead tracker 
    public void getSponsors() {

    }

    // effects: returns the number of sponsors in this lead tracker
    public int numSponsors() {
    }

}
