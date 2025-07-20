package persistence;

import model.LeadTracker;
import model.Sponsor;

import java.io.IOException;
import org.json.JSONObject;

// modeled after CPSC 210 JsonSerializationDemo
// Represents a reader that reads leadtracker from JSON data stored in file
public class JsonReader {
    
    //effects: 
    public JsonReader(String source) {
        
    }
    
    // effects: reads leadtracker from file and returns it
    // throws IOException if an error occurs reading data from file
    public LeadTracker read() throws IOException {
    }

    // effects: reads source file as string and returns it
    private String readFile(String source) throws IOException {

    }

    // effects: parses lead tracker from JSON object and returns it 
    private LeadTracker parseLeadTracker(JSONObject jsonObject) {

    }

    // effects: parses sponsors from JSON object and adds them to leadTracker
    private void addSponsors(LeadTracker leadTracker, JSONObject jsonObject) {

    }

    //effects: parses sponsor from JSON object and adds it to leadTracker
    private void addSponsor(LeadTracker leadTracker, JSONObject jsonObject) {

    }

    // effects: parses interactions from JSON object and adds it to the sponsor
    private void addInteractions(Sponsor sponsor, JSONObject jsonObject) {

    }

    // effects: parses interaction from JSON object and adds it to the sponsor
    private void addInteraction(Sponsor sponsor, JSONObject jsonObject) {
        
    }


}