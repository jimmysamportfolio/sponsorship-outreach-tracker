package ui;

import java.util.List;
import java.util.ArrayList;

import model.Deliverable;
import model.Interaction;
import model.Sponsor;
import model.User;
import model.Event;

import model.LeadTracker;

public class Main {
    public static void main(String[] args) throws Exception {
        LeadTracker leadTracker = new model.LeadTracker();
        List<Event> interestedEvents = new ArrayList<Event>();
        User user = new User(1, "Jimmy", "Partnerships Director");
        Sponsor sponsor = new Sponsor(3, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);
        Interaction interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsor);
        Deliverable deliverable = new Deliverable(1, "Create an MOU", "13/04/2026", "13/03/2026", interaction);

        System.out.println("----------- add and view sponsorship leads -----------");
        leadTracker.addLead(sponsor);
        System.out.println("----------- Added sponsor -----------");
        System.out.println(leadTracker);
        leadTracker.removeLead(sponsor);
        System.out.println("----------- Removed sponsor -----------");
        System.out.println(leadTracker);
        
        System.out.println("----------- add and edit information about interaction -----------");
        sponsor.addInteraction(interaction);
        System.out.println(sponsor);
        System.out.println("----------- Add and view interaction -------------");
        Interaction updateInteraction = sponsor.getInteractions().get(0);
        updateInteraction.setNotes("haha");
        System.out.println(sponsor);
        System.out.println("-----------------------------------------------");

        

    }
}
