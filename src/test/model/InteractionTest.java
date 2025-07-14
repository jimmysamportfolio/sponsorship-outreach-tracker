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
        sponsor = new Sponsor(3, "John Grey", "Google", "Talent Director", "Technology", interestedEvents, "notes", "joe@exampleemail.com", user);
        testInteraction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsor);
    }

    @Test
    public void testConstructor() {
        assertEquals(1, testInteraction.getId());
        assertEquals("13/05/2024", testInteraction.getDate());
        assertEquals("Successful meeting.", testInteraction.getNotes());
        assertEquals("meeting", testInteraction.getType());
        assertEquals(true, testInteraction.IsImportant());
        assertEquals(sponsor, testInteraction.getSponsor());   
    }

    @Test
    public void testToggleImportance() {
        testInteraction.toggleImportance();
        assertFalse(testInteraction.IsImportant());    
    }

    @Test
    public void testToggleImportanceTwice() {
        testInteraction.toggleImportance();
        testInteraction.toggleImportance();
        assertTrue(testInteraction.IsImportant());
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
    public void testSetNotesFiveHundredChars() {
        assertEquals("notes", testInteraction.getNotes());
        testInteraction.setNotes("hey");
        assertEquals(testInteraction.getNotes(), "hey");
    }
    

}