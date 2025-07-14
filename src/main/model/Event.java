package model;

import java.util.List;
import java.util.ArrayList;

// Represents an event that the organization is putting on, including the budget, amtAllocated, date, name & a list of the names of sponsor companies
// and status of the event: Completed, Soon, Next
// TODO: add more fields & features 
public class Event {
    private String name; 
    private String date;
    private String status;
    private List<String> sponsors;
    private int Budget;
    private int amtAllocated;
    
    // effects: initializes fields to initial values,
    // AND sets amtAllocated to 0 & sponsors empty
    // given sponsors should be the company name
    public Event() {

    }

    // modifies: this
    // effects: adds the name of a sponsor to the list of event sponsors
    public void addSponsor() {

    }

    // requires: getBudget() - getAmtAllocated() >= amount AND amount > 0
    // modifies: this
    // effects: allocates money to the event object, cannot add up to more than the budget
    public void allocateFunding() {

    }

    // requires: given status must be one of: "Completed", "Upcoming" or "Next"
    // modifies: this
    // effects: updates event status 
    public void setStatus() {

    }

    public int getBudget() {

    }

    public String getDate() {

    }

    public String getName() {

    }

    public int getAmtAllocated() {

    }

    public String getStatus() {

    }

    public List<String> getSponsors() {

    }
}
