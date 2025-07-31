package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class LeadTrackerTest {
    private LeadTracker leadTracker;
    private Sponsor sponsor1;
    private Sponsor sponsor2;

    @Before
    public void setup() {
        leadTracker = new LeadTracker("Joe's Lead Tracker");
        sponsor1 = new Sponsor(1, "Joe", "BizTech", "Engineering Talent Director", "AI Tech", "Joe@openai.com",
                "notes..");
        sponsor2 = new Sponsor(2, "Lol", "Amazon", "TA Director", "Technology", "John@google.com", "notes..");
    }

    @Test
    public void testConstructor() {
        assertEquals("Joe's Lead Tracker", leadTracker.getName());
        assertEquals(0, leadTracker.getNumSponsors());
        assertTrue(leadTracker.getSponsors().isEmpty());
    }

    @Test
    public void testAddSponsor() {
        leadTracker.addSponsor(sponsor1);
        assertEquals(1, leadTracker.getNumSponsors());
        assertEquals(sponsor1, leadTracker.getSponsors().get(0));

        leadTracker.addSponsor(sponsor2);
        assertEquals(2, leadTracker.getNumSponsors());
        assertEquals(sponsor2, leadTracker.getSponsors().get(1));
    }

}