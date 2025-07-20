package model;

import static org.junit.Assert.*;

import java.util.Collections;

import org.junit.Before;
import org.junit.Test;

public class InteractionTest {
    private Interaction testInteraction;
    private Interaction testInteraction2;

    @Before
    public void runBefore() {
        testInteraction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true);
        testInteraction2 = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", false);
    }

    @Test
    public void testConstructor() {
        assertEquals(1, testInteraction.getId());
        assertEquals("13/05/2024", testInteraction.getDate());
        assertEquals("Successful meeting.", testInteraction.getNotes());
        assertEquals("meeting", testInteraction.getType());
        assertEquals(true, testInteraction.isImportant());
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

    @Test
    public void testToString() {
        String expected = "Interaction Id: 1\n"
                + "Type: meeting\n"
                + "Notes: Successful meeting.\n"
                + "Date: 13/05/2024\n"
                + "Important: Yes\n";

        assertEquals(expected, testInteraction.toString());
    }

    @Test
    public void testToStringNo() {
        String expected = "Interaction Id: 1\n"
                + "Type: meeting\n"
                + "Notes: Successful meeting.\n"
                + "Date: 13/05/2024\n"
                + "Important: No\n";
        assertEquals(expected, testInteraction2.toString());
    }
}

