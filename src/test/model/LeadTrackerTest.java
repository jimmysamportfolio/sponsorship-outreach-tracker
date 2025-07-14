package model;

import static org.junit.Assert.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class LeadTrackerTest {
    private LeadTracker testLeads;
    private List<Event> interestedEvents;
    private User user;
    private Sponsor sponsor;

    @Before
    public void runBefore() {
        testLeads = new LeadTracker();
        interestedEvents = new ArrayList<Event>();
        user = new User(1, "Jimmy", "Partnerships Director");
        sponsor = new Sponsor(3, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);

    }

    @Test
    public void testConstructor() {
        List<Sponsor> emptyLeads = new ArrayList<Sponsor>();
        assertEquals(testLeads.getLeads(), emptyLeads);
    }

    @Test
    public void testAddLead() {
        testLeads.addLead(sponsor);
        assertEquals(testLeads.getLeads().size(), 1);
        assertEquals(testLeads.getLeads().get(0), sponsor);
    }

    @Test
    public void testAddMultipleLeads() {
        testLeads.addLead(sponsor);
        assertEquals(testLeads.getLeads().size(), 1);
        assertEquals(testLeads.getLeads().get(0), sponsor);

        Sponsor sponsor2 = new Sponsor(4, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);

        testLeads.addLead(sponsor2);
        assertEquals(testLeads.getLeads().size(), 2);
        assertEquals(testLeads.getLeads().get(0), sponsor);
        assertEquals(testLeads.getLeads().get(1), sponsor2);

    }

    @Test
    public void testRemoveLead() {
        testLeads.addLead(sponsor);
        assertEquals(testLeads.getLeads().size(), 1);
        assertEquals(testLeads.getLeads().get(0), sponsor);

        testLeads.removeLead(sponsor);
        assertEquals(testLeads.getLeads().size(), 0);

    }

    @Test
    public void testRemoveNonExistentLead() {
        testLeads.addLead(sponsor);
        Sponsor sponsor2 = new Sponsor(4, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);
        testLeads.removeLead(sponsor2);
        assertEquals(testLeads.getLeads().size(), 1);
        assertEquals(testLeads.getLeads().get(0), sponsor);
    }

    @Test
    public void testToStringWithNoLeads() {
        assertEquals("No Leads.", testLeads.toString());
    }

    @Test
    public void testToStringWithLeads() {

        testLeads.addLead(sponsor);
        Sponsor sponsor2 = new Sponsor(4, "John Grey", "Google", "Talent Director",
                "Technology", interestedEvents, "notes...", "joe@exampleemail.com", user);
        testLeads.addLead(sponsor2);

        String output = testLeads.toString();

        assertTrue(output.contains("1. Google"));
        assertTrue(output.contains("2. Google"));
    }
}
