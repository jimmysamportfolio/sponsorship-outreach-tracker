package model;

import java.util.List;
import java.util.ArrayList;

// Represents an event that the organization is putting on, including the budget, amtAllocated, date, name & a list of the names of sponsor companies
// and status of the event: Completed, Soon, Next
// TODO: add more fields & features 
public class Event {
    private String name; 
    private String date;
    private List<String> sponsors;
    private int Budget;
    private int amtAllocated;
    private String status;
    
    
    // effects: initializes fields to initial values, setting amtAllocated to 0 & rest to given inputs
    // given sponsors should be the company name
    public Event() {
    }

    public List<String> getSponsors() {

    }

    // modifies: this
    // effects: adds the name of a sponsor to the list of event sponsors
    public void addSponsor() {

    }

    // requires: getTargetBudget() - getAmtAllocated() >= amount
    // modifies: this
    // effects: allocates money to the event object, cannot add more than the 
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
}
