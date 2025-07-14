package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class TestSponsor {
    private Sponsor testSponsor;
    private List<Event> interestedEvents;
    private List<Interaction> interactions;
    private List<Deliverable> deliverables;
    private User user;
    private Interaction interaction;
    private Deliverable deliverable;
    
    @Before
    public void runBefore() {
        interestedEvents = new ArrayList<Event>();
        interactions = new ArrayList<Interaction>();
        deliverables = new ArrayList<Deliverable>();
        user = new User(1, "Jimmy", "Partnerships Director");
        testSponsor = new Sponsor(3, "John Grey", "Google", "Talent Director", "Technology", interestedEvents, interactions, deliverables "", "", user);
        interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, testSponsor);
        deliverable = new Deliverable("Create an MOU", "13/04/2026", "13/03/2026", interaction);
    }

    @Test
    public void testConstructor() {
        assertEquals(3, testSponsor.getId());
        assertEquals("John Grey", testSponsor.getName());
        assertEquals("Google", testSponsor.getCompany());
        assertEquals("Talent Director", testSponsor.getPosition());
        assertEquals("Technology", testSponsor.getIndustry());
        assertEquals(interestedEvents, testSponsor.getInterestedEvents());
        assertEquals(interactions, testSponsor.getInteractions());
        assertEquals(deliverables, testSponsor.getDeliverables());
        assertEquals(user, testSponsor.getUser());
        
    }

    @Test
    public void testAddOneInteraction() {
        testSponsor.addInteraction(interaction);
        assertEquals(1, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));
    }

    @Test
    public void testAddMultipleInteractions() {
        testSponsor.addInteraction(interaction);
        assertEquals(1, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));

        Interaction interaction2 = new Interaction(2, "meeting", "Successful meeting.", "13/06/2025", true, testSponsor);
        testSponsor.addInteraction(interaction2);
        assertEquals(2, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));
        assertEquals(interaction2, testSponsor.getInteractions().get(1));
        
    }

    @Test
    public void testAddOneDeliverable() {
        testSponsor.addDeliverable(deliverable);
        assertEquals(1, testSponsor.getDeliverablesByDueDate().size());
        assertEquals(deliverable, testSponsor.getDeliverablesByDueDate().get(0));
    }

    // the first added has the closer due date 
    @Test
    public void testAddTwoDeliverablesFirstCloser() {
        testSponsor.addDeliverable(deliverable);
        assertEquals(1, testSponsor.getDeliverablesByDueDate().size());
        assertEquals(deliverable, testSponsor.getDeliverablesByDueDate().get(0));

        Deliverable deliverable2 = new Deliverable("Create an MOU", "13/04/2027", "13/03/2023", interaction);
        testSponsor.addDeliverable(deliverable2);
        assertEquals(2, testSponsor.getDeliverablesByDueDate().size());
        assertEquals(deliverable, testSponsor.getDeliverablesByDueDate().get(0));
        assertEquals(deliverable2, testSponsor.getDeliverablesByDueDate().get(1));
    }

    // the second added has the closer due date
    @Test
    public void testAddTwoDeliverablesSecondCloser() {
        Deliverable deliverable2 = new Deliverable("Create an MOU", "13/04/2027", "13/03/2023", interaction);
        testSponsor.addDeliverable(deliverable2);
        assertEquals(1, testSponsor.getDeliverablesByDueDate().size());
        assertEquals(deliverable2, testSponsor.getDeliverablesByDueDate().get(0));

        testSponsor.addDeliverable(deliverable);
        assertEquals(2, testSponsor.getDeliverablesByDueDate().size());
        assertEquals(deliverable, testSponsor.getDeliverablesByDueDate().get(0));
        assertEquals(deliverable2, testSponsor.getDeliverablesByDueDate().get(1));
    }
}
