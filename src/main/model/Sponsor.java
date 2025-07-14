package model;

import java.util.List;
import java.util.ArrayList;
import java.lang.Math;
import java.util.Collections;

// Represents a sponsorship lead with an id name, company name, position, industry, event(s) 
// interested in, notes, contact information, 
// interaction log, deliverables and the POC 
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
    private User pointOfContact;

    // requires: name, company, position, industry < 50 chars
    // eventsInterestedIn to be part of the events given in the Events class
    // notes and contact information < 250 chars
    // effects: constructs a sponsor with an id, name, company name, position,
    // industry, event(s) interested in, notes,
    // contact information, interactions, deliverables and the POC
    public Sponsor(int id, String name, String company, String position, String industry,
            List<Event> eventsInterestedIn, String notes, String contact, User pointOfContact) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.position = position;
        this.industry = industry;
        this.eventsInterestedIn = eventsInterestedIn;
        interactions = new ArrayList<Interaction>();
        deliverables = new ArrayList<Deliverable>();
        this.notes = notes;
        this.contact = contact;
        this.pointOfContact = pointOfContact;
    }

    // modifies: this
    // effects: adds an interaction to the list of interactions with a sponsor
    public void addInteraction(Interaction interaction) {
        interactions.add(interaction);
    }

    // modifies: this
    // effects: adds a deliverable to the list of deliverables regarding a specific
    // sponsor
    public void addDeliverable(Deliverable deliverable) {
        deliverables.add(deliverable);
    }

    // Commented out because unsure if allowed to use sorted method
    // effects: returns sponsor deliverables in order of closest due date
    // public List<Deliverable> getDeliverablesByDueDate() {
    // List<Deliverable> sorted = new ArrayList<>(deliverables);
    // Collections.sort(sorted);
    // return sorted;
    // }

    public List<Deliverable> getDeliverables() {
        return deliverables;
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

    public List<Event> getInterestedEvents() {
        return eventsInterestedIn;
    }

    public String getNotes() {
        return notes;
    }

    public String getContact() {
        return contact;
    }

    public User getPointOfContact() {
        return pointOfContact;
    }

    @Override
    public String toString() {
        return "Sponsor ID: " + id + "\n"
                + "Name: " + name + "\n"
                + "Company: " + company + "\n"
                + "Position: " + position + "\n"
                + "Industry: " + industry + "\n"
                + "Contact: " + contact + "\n"
                + "Notes: " + notes + "\n"
                + "Events Interested In: " + "\n"
                + "Interactions: " + getInteractions() + " \n"
                + "Deliverables: " + getDeliverables() + " \n"
                + "Point of Contact: " + pointOfContact.getName();
    }
}
