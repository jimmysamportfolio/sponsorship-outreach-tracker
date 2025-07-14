package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class DeliverableTest {
    private Deliverable testDeliverable;
    private Interaction interaction;
    private Sponsor sponsor;

    @Before
    public void runBefore() {
        sponsor = new Sponsor();
        interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsor);
        testDeliverable = new Deliverable(1, "Create an MOU", "13/04/2026", "13/03/2026", interaction);
    }

    @Test
    public void testConstructor() {
        assertEquals(1, testDeliverable.getId());
        assertEquals("Create an MOU", testDeliverable.getDescription());
        assertEquals("13/04/2026", testDeliverable.getDueDate());
        assertEquals("13/03/2026", testDeliverable.getDateCreated());
        assertEquals(interaction, testDeliverable.getAssociatedInteraction());
        assertEquals(false, testDeliverable.isComplete());
    }

    @Test
    public void testToggleIsComplete() {
        assertFalse(testDeliverable.isComplete());
        testDeliverable.toggleIsComplete();
        assertTrue(testDeliverable.isComplete());
    }

    @Test
    public void testToggleIsCompleteTwice() {
        assertFalse(testDeliverable.isComplete());
        testDeliverable.toggleIsComplete();
        assertTrue(testDeliverable.isComplete());
        testDeliverable.toggleIsComplete();
        assertFalse(testDeliverable.isComplete());
    }

    @Test
    public void testDueDateToDouble() {
        assertEquals(2026.0413, testDeliverable.dueDateToDouble());
    }

}
