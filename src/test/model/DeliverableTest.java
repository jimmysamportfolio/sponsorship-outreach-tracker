package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class DeliverableTest {
    private Deliverable testDeliverable;
    private Interaction interaction;

    @Before
    public void runBefore() {
        interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsor);
        testDeliverable = new Deliverable("Create an MOU", "13/04/2026", "13/03/2026", interaction, false)
    }

    @Test
    public void toggleIsComplete() {
        assertFalse(testDeliverable.isComplete());
        toggleIsComplete();
        assertTrue(testDeliverable.isComplete());
    }

    @Test
    public void toggleIsCompleteTwice() {
        assertFalse(testDeliverable.isComplete());
        toggleIsComplete();
        assertTrue(testDeliverable.isComplete());
        toggleIsComplete();
        assertFalse(testDeliverable.isComplete());
    }

}
