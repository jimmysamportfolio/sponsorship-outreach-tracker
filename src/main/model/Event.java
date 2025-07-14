package model;

import java.util.List;
import java.util.ArrayList;

// Represents an event that the organization is putting on, including the budget, amtAllocated, date, 
// name & a list of the names of sponsor companies
// and status of the event
public class Event {
    private String name; 
    private String date;
    private String status;
    private List<String> sponsors;
    private int budget;
    private int amtAllocated;
    
    // required: status should be one of "Completed", "Soon" or "Next"
    // effects: initializes fields to initial values,
    // AND sets amtAllocated to 0 & sponsors empty
    // given sponsors should be the company name
    public Event(String name, String date, String status, int budget) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.budget = budget;
        amtAllocated = 0;
        sponsors = new ArrayList<String>();
    }

    // modifies: this
    // effects: adds the name of a sponsor to the list of event sponsors
    public void addSponsor(String company) {
        sponsors.add(company);
    }

    // requires: getBudget() - getAmtAllocated() >= amount AND amount > 0
    // modifies: this
    // effects: allocates money in $ to the event object, cannot add up to more than the budget
    public void allocateFunding(int amount) {
        amtAllocated += amount;
    }

    // requires: status must be one of: "Completed", "Upcoming" or "Next"
    // modifies: this
    // effects: updates event status 
    public void setStatus(String status) {
        this.status = status;
    }

    public int getBudget() {
        return budget;
    }

    public String getDate() {
        return date;
    }

    public String getName() {
        return name;
    }

    public int getAmtAllocated() {
        return amtAllocated;
    }

    public String getStatus() {
        return status;
    }

    public List<String> getSponsors() {
        return sponsors;
    }
}
