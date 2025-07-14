package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Event;

public class EventTest {
    private Event testEvent;
    private List<String> eventSponsors;

    @Before
    public void runBefore() {
        testEvent = new Event("KickStart", "November 19th, 2025", "Soon", 10000);
        eventSponsors = testEvent.getSponsors();
    }

    @Test
    public void testConstructor() {
        assertEquals("KickStart", testEvent.getName());
        assertEquals("November 19th, 2025", testEvent.getDate());
        assertEquals("Soon", testEvent.getStatus());
        assertEquals(10000, testEvent.getBudget());
        assertEquals(0, testEvent.getAmtAllocated());
        assertEquals(0, eventSponsors.size());
    }

    @Test
    public void testAddOneSponsor() {
        
        testEvent.addSponsor("Google");
        assertEquals(1, eventSponsors.size());
        assertTrue(eventSponsors.contains("Google"));
        assertEquals("Google", eventSponsors.get(0));
    }

    @Test
    public void testAddTwoSponsors() {
        testEvent.addSponsor("Google");
        assertEquals(1, eventSponsors.size());
        assertTrue(eventSponsors.contains("Google"));
        assertEquals("Google", eventSponsors.get(0));

        testEvent.addSponsor("Amazon");
        assertEquals(2, eventSponsors.size());

        assertTrue(eventSponsors.contains("Google"));
        assertEquals("Google", eventSponsors.get(0));

        assertTrue(eventSponsors.contains("Amazon"));
        assertEquals("Amazon", eventSponsors.get(1));

    }


    @Test
    public void testAllocateFunding() {
        testEvent.allocateFunding(5000);
        assertEquals(testEvent.getAmtAllocated(), 5000);
    }

    @Test
    public void testAllocateFundingMultipleTimes() {
        testEvent.allocateFunding(5000);
        assertEquals(testEvent.getAmtAllocated(), 5000);

        testEvent.allocateFunding(2000);
        assertEquals(testEvent.getAmtAllocated(), 7000);
    }

    @Test
    public void testAllocateFundingOneDollar() {
        testEvent.allocateFunding(1);
        assertEquals(1, testEvent.getAmtAllocated());
    }

    @Test
    public void testAllocateFundingToBudget() {
        testEvent.allocateFunding(10000);
        assertEquals(10000, testEvent.getAmtAllocated());
    }

    @Test
    public void testSetStatusCompleted() {
        testEvent.setStatus("Completed");
        assertEquals(testEvent.getStatus(), "Completed");
    }

    @Test
    public void testSetStatusSame() {
        testEvent.setStatus("Soon");
        assertEquals(testEvent.getStatus(), "Soon");
    }


}
