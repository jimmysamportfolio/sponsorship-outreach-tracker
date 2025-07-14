package model;

import java.util.List;
import java.util.ArrayList;

// represents the model for the lead tracker that holds a list of sponsors
public class LeadTracker {
    private List<Sponsor> leads;

    // effects constructs a LeadTracker with initial field values
    public LeadTracker() {
        leads = new ArrayList<Sponsor>();
    }

    // modifies: this
    // effects: adds a lead to list of leads
    public void addLead(Sponsor sponsor) {
        leads.add(sponsor);
    }

    public List<Sponsor> getLeads() {
        return leads;
    }

    public void removeLead(Sponsor sponsor) {
        leads.remove(sponsor);
    }

    // effects: returns leads in an organized way
    @Override
    public String toString() {
        if (leads.isEmpty()) {
            return "No Leads.";
        }
        String output = "Leads:\n";
        for (int i = 0; i < leads.size(); i++) {
            output += (i + 1) + ". " + leads.get(i).getCompany() + "\n";
        }

        return output;
    }
}
