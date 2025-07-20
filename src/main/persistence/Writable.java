package persistence;

import org.json.JSONObject;

// modeled after UBC CPSC 210 JsonSerializationDemo
public interface Writable {
    // effects: returns this as a JSON Object
    JSONObject toJson();

}
