package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class InteractionTest {
    private Interaction testInteraction;
    private Sponsor sponsor;

    @Before
    public void runBefore() {
        sponsor = new Sponsor();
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

}