package model;

import java.util.List;
import java.util.ArrayList;

// Represents a sponsorship lead with an id name, company name, position, industry, event(s) interested in, notes, contact information, interaction log, deliverables and the POC 
public class Sponsor {
    private int id;
    private String name;
    private String company;
    private String position;
    private String industry;
    private List<Event> eventsInterestedIn;
    private List<Interaction> interactions;
    private List<Deliverable> deliverables;
    private String notes;
    private String contact;
    private User POC;

    // requires: name, company, position, industry < 50 chars 
    //           eventsInterestedIn to be part of the events given in the Events class 
    //           notes and contact information < 250 chars 
    // effects: constructs a sponsor with an id, name, company name, position, industry, event(s) interested in, notes, contact information, interactions, deliverables and the POC 
    public Sponsor() {
        
    }


    // modifies: this
    // effects: adds an interaction to the list of interactions with a sponsor
    public void addInteraction() {

    }


    // modifies: this
    // effects: adds a deliverable to the list of deliverables regarding a specific sponsor
    public void addDeliverable() {

    }


    // effects: returns sponsor deliverables in order of closest due date
    //          if empty, returns null
    public List<Deliverable> getDeliverablesByDueDate() {

    }

    // effects: returns interactions ordered by most recent
    //          if empty, returns null
    public List<Interaction> getInteractions() {

    }
   
}
