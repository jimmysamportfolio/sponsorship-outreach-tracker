package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class InteractionTest {
    private Interaction testInteraction;
    private Sponsor sponsor;

    @Before
    public void runBefore() {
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
    public void testSetNotes() {
        testInteraction.setNotes("Updated notes with more detail.");
        assertEquals("Updated notes with more detail.", testInteraction.getNotes());
    }
}
