package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SponsorTest {
    private Sponsor testSponsor;
    private List<Event> interestedEvents;
    private User user;
    private Interaction interaction;
    private Deliverable deliverable;

    @Before
    public void runBefore() {
        interestedEvents = new ArrayList<Event>();
        user = new User(1, "Jimmy", "Partnerships Director");
        testSponsor = new Sponsor(3, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);
        interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, testSponsor);
        deliverable = new Deliverable(1, "Create an MOU", "13/04/2026", "13/03/2026", interaction);
    }

    @Test
    public void testConstructor() {
        assertEquals(3, testSponsor.getId());
        assertEquals("John Grey", testSponsor.getName());
        assertEquals("Google", testSponsor.getCompany());
        assertEquals("Talent Director", testSponsor.getPosition());
        assertEquals("Technology", testSponsor.getIndustry());
        assertEquals(interestedEvents, testSponsor.getInterestedEvents());

        List<Interaction> emptyInteractionsList = new ArrayList<Interaction>();
        List<Deliverable> emptyDeliverablesList = new ArrayList<Deliverable>();
        assertEquals(emptyInteractionsList, testSponsor.getInteractions());
        // assertEquals(emptyDeliverablesList, testSponsor.getDeliverables());
        assertEquals(user, testSponsor.getPointOfContact());
        assertEquals("notes...", testSponsor.getNotes());
        assertEquals("joe@exampleemail.com", testSponsor.getContact());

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

        Interaction interaction2 = new Interaction(2, "meeting", "Successful meeting.", "13/06/2025", true,
                testSponsor);
        testSponsor.addInteraction(interaction2);
        assertEquals(2, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));
        assertEquals(interaction2, testSponsor.getInteractions().get(1));

    }

    @Test
    public void testAddOneDeliverable() {
        testSponsor.addDeliverable(deliverable);
        assertEquals(1, testSponsor.getDeliverables().size());
        assertEquals(deliverable, testSponsor.getDeliverables().get(0));
    }

    // the first added has the closer due date
    @Test
    public void testAddTwoDeliverablesFirstCloser() {
        testSponsor.addDeliverable(deliverable);
        assertEquals(1, testSponsor.getDeliverables().size());
        assertEquals(deliverable, testSponsor.getDeliverables().get(0));

        Deliverable deliverable2 = new Deliverable(2, "Create an MOU", "13/04/2027", "13/03/2023", interaction);
        testSponsor.addDeliverable(deliverable2);
        assertEquals(2, testSponsor.getDeliverables().size());
        assertEquals(deliverable, testSponsor.getDeliverables().get(0));
        assertEquals(deliverable2, testSponsor.getDeliverables().get(1));
    }

    // the second added has the closer due date
    // @Test
    //public void testAddTwoDeliverablesSecondCloser() {
    //  Deliverable deliverable2 = new Deliverable(2, "Create an MOU", "13/04/2027", "13/03/2023", interaction);
    //  testSponsor.addDeliverable(deliverable2);
    //    assertEquals(1, testSponsor.getDeliverables().size());
    //    assertEquals(deliverable2, testSponsor.getDeliverables().get(0));

    //    testSponsor.addDeliverable(deliverable);
    //    assertEquals(2, testSponsor.getDeliverables().size());
    //    assertEquals(deliverable2, testSponsor.getDeliverables().get(1));
    //    assertEquals(deliverable, testSponsor.getDeliverables().get(0));
        
    //}

    @Test
    public void testToStringContainsFields() {
        String output = testSponsor.toString();

        assertTrue(output.contains("Sponsor id: 3"));
        assertTrue(output.contains("Name: John Grey"));
        assertTrue(output.contains("Company: Google"));
        assertTrue(output.contains("Position: Talent Director"));
        assertTrue(output.contains("Industry: Technology"));
        assertTrue(output.contains("Contact: joe@exampleemail.com"));
        assertTrue(output.contains("Notes: notes..."));
        assertTrue(output.contains("Events Interested In:"));
        assertTrue(output.contains("Interactions:"));
        assertTrue(output.contains("Deliverables:"));
        assertTrue(output.contains("Point of Contact: Jimmy"));
    }
}
