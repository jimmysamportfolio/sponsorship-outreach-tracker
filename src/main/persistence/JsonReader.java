package persistence;

import model.Interaction;
import model.LeadTracker;
import model.Sponsor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

// modeled after CPSC 210 JsonSerializationDemo
// Represents a reader that reads leadtracker from JSON data stored in file
public class JsonReader {
    private String source;
    
    //effects: constructs a reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }
    
    // effects: reads leadtracker from file and returns it
    // throws IOException if an error occurs reading data from file
    public LeadTracker read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseLeadTracker(jsonObject);
    }

    // effects: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // effects: parses lead tracker from JSON object and returns it 
    private LeadTracker parseLeadTracker(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        LeadTracker leadTracker = new LeadTracker(name);
        addSponsors(leadTracker, jsonObject);
        return leadTracker;
    }

    // effects: parses sponsors from JSON object and adds them to leadTracker
    private void addSponsors(LeadTracker leadTracker, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("sponsors");
        for (Object json : jsonArray) {
            JSONObject nextSponsor = (JSONObject) json;
            addSponsor(leadTracker, nextSponsor);
        }
    }

    //effects: parses sponsor from JSON object and adds it to leadTracker
    private void addSponsor(LeadTracker leadTracker, JSONObject jsonObject) {
        int id = jsonObject.getInt("id");
        String name = jsonObject.getString("name");
        String company = jsonObject.getString("company");
        String position = jsonObject.getString("position");
        String industry = jsonObject.getString("industry");
        String notes = jsonObject.getString("notes");
        String contact = jsonObject.getString("contact");
        Sponsor sponsor = new Sponsor(id, name, company, position, industry, notes, contact);
        addInteractions(sponsor, jsonObject);
        leadTracker.addSponsor(sponsor);
    }

    // effects: parses interactions from JSON object and adds it to the sponsor
    private void addInteractions(Sponsor sponsor, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("interactions");
        for (Object json : jsonArray) {
            JSONObject nextInteraction = (JSONObject) json;
            addInteraction(sponsor, nextInteraction);
        }
    }

    // effects: parses interaction from JSON object and adds it to the sponsor
    private void addInteraction(Sponsor sponsor, JSONObject jsonObject) {
        int id = jsonObject.getInt("id");
        String type = jsonObject.getString("type");
        String notes = jsonObject.getString("notes");
        String date = jsonObject.getString("date");
        boolean isImportant= jsonObject.getBoolean("isImportant");
        Interaction ineraction = new Interaction(id, type, notes, date, isImportant, sponsor);
        sponsor.addInteraction(ineraction);
    }


}