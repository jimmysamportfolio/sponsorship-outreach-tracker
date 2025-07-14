package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class InteractionTest {
    private Interaction testInteraction;
    private Sponsor sponsor;
    private List<Event> interestedEvents;
    private User user;

    @Before
    public void runBefore() {
        interestedEvents = new ArrayList<Event>();
        user = new User(1, "Jimmy", "Partnerships Director");
        sponsor = new Sponsor(3, "John Grey", "Google", "Talent Director", "Technology", interestedEvents,
                "notes", "joe@exampleemail.com", user);
        testInteraction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsor);
    }

    @Test
    public void testConstructor() {
        assertEquals(1, testInteraction.getId());
        assertEquals("13/05/2024", testInteraction.getDate());
        assertEquals("Successful meeting.", testInteraction.getNotes());
        assertEquals("meeting", testInteraction.getType());
        assertEquals(true, testInteraction.isImportant());
        assertEquals(sponsor, testInteraction.getSponsor());
    }

    @Test
    public void testToggleImportance() {
        testInteraction.toggleImportance();
        assertFalse(testInteraction.isImportant());
    }

    @Test
    public void testToggleImportanceTwice() {
        testInteraction.toggleImportance();
        testInteraction.toggleImportance();
        assertTrue(testInteraction.isImportant());
    }

    @Test
    public void testSetType() {
        assertEquals("meeting", testInteraction.getType());
        testInteraction.setType("email");
        assertEquals("email", testInteraction.getType());
    }

    @Test
    public void testSameSetType() {
        assertEquals("meeting", testInteraction.getType());
        testInteraction.setType("meeting");
        assertEquals("meeting", testInteraction.getType());
    }

    @Test
    public void testSet() {
        assertEquals("Successful meeting.", testInteraction.getNotes());
        testInteraction.setNotes("hey");
        assertEquals(testInteraction.getNotes(), "hey");
    }

    @Test
    public void testToStringYes() {
        String output = testInteraction.toString();
        assertTrue(output.contains("Interaction id: 1"));
        assertTrue(output.contains("Type: meeting"));
        assertTrue(output.contains("Date: 13/05/2024"));
        assertTrue(output.contains("Notes: Successful meeting."));
        assertTrue(output.contains("Important: Yes"));
        assertTrue(output.contains("Sponsor: John Grey"));
    }

    @Test
    public void testToStringNo() {
        testInteraction.toggleImportance();
        String output = testInteraction.toString();
        assertTrue(output.contains("Interaction id: 1"));
        assertTrue(output.contains("Type: meeting"));
        assertTrue(output.contains("Date: 13/05/2024"));
        assertTrue(output.contains("Notes: Successful meeting."));
        assertTrue(output.contains("Important: No"));
        assertTrue(output.contains("Sponsor: John Grey"));
    }

}