package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class SponsorTest {
    private Sponsor testSponsor;
    private Interaction interaction;

    @Before
    public void runBefore() {
        testSponsor = new Sponsor(3, "John Grey", "Google", "Talent Director",
                "Technology", "notes...", "joe@exampleemail.com");
        interaction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true, testSponsor);
    
    }
    @Test
    public void testConstructor() {
        assertEquals(3, testSponsor.getId());
        assertEquals("John Grey", testSponsor.getName());
        assertEquals("Google", testSponsor.getCompany());
        assertEquals("Talent Director", testSponsor.getPosition());
        assertEquals("Technology", testSponsor.getIndustry());

        List<Interaction> emptyInteractionsList = new ArrayList<Interaction>();
        assertEquals(emptyInteractionsList, testSponsor.getInteractions());
        assertEquals("notes...", testSponsor.getNotes());
        assertEquals("joe@exampleemail.com", testSponsor.getContact());
    }

    @Test
    public void testAddOneInteraction() {
        testSponsor.addInteraction(interaction);
        assertEquals(1, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));
    }

    @Test
    public void testAddMultipleInteractions() {
        testSponsor.addInteraction(interaction);
        assertEquals(1, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));

        Interaction interaction2 = new Interaction(2, "meeting", "Successful meeting.", "13/06/2025", true,
                testSponsor);
        testSponsor.addInteraction(interaction2);
        assertEquals(2, testSponsor.getInteractions().size());
        assertEquals(interaction, testSponsor.getInteractions().get(0));
        assertEquals(interaction2, testSponsor.getInteractions().get(1));

    }


}
