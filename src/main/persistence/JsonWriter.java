package persistence;
import org.json.JSONObject;
import model.LeadTracker;

import java.io.*;

// modeled after UBC CPSC 210 JsonSerializationDemo
// Represents a writer that writes JSON representation of LeadTracker to file
public class JsonWriter {
    

    // effects: constructs writer to write to destination file
    public JsonWriter(String destination) {

    }

    // modifies: this
    // effects: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {

    }

    // modifies: this
    // effects: writes JSON representation of Sponsor to file
    public void write(LeadTracker leadTracker) {

    }

    // modifies: this
    // effects: closes writer
    public void close() {

    }

    // modifies: this
    // effects: writes string to file
    private void saveToFile(String json) {

    }

}

