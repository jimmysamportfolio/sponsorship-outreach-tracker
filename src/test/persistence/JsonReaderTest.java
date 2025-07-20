package persistence;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.Test;

import model.Interaction;
import model.LeadTracker;
import model.Sponsor;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            LeadTracker leadTracker = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testReaderEmptyLeadTracker() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyLeadTracker.json");
        try {
            LeadTracker leadTracker = reader.read();
            assertEquals("Jimmy's Lead Tracker", leadTracker.getName());
            assertEquals(0, leadTracker.getNumSponsors());
        } catch (IOException e) {
            fail("Couldn't properly read from file");
        }
    }

    @Test
    public void testReaderGeneralLeadTracker() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralLeadTracker.json");
        try {
            LeadTracker leadTracker = reader.read();
            assertEquals("Jimmy's Lead Tracker", leadTracker.getName());
            List<Sponsor> sponsors = leadTracker.getSponsors();
            assertEquals(2, sponsors.size());
            checkSponsor(0, "Jimbo", "Amazon", "Tech consultant", "Consulting", "idk", "N/A", Collections.emptyList(), sponsors.get(0));
            
            // get interactions from sponsor 2
            List<Interaction> sponsor2Interactions = leadTracker.getSponsors().get(1).getInteractions();
            // doesn't properly test reading interactions, but tests rest of sponsor fields
            checkSponsor(2, "Lol", "Amazon", "TA Director", "Technology", "John@google.com", "notes..", sponsor2Interactions, sponsors.get(1));
            // tests interactions match
            checkInteraction(1, "meeting", "Successful meeting.", "13/05/2024", true, sponsors.get(1), sponsors.get(1).getInteractions().get(0));
            checkInteraction(2, "email", "Success", "14/04/2024", false, sponsors.get(1), sponsors.get(1).getInteractions().get(1));
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    private void checkInteraction(int id, String type, String notes, String date, boolean isImportant,
            Sponsor sponsor, Interaction interaction) {
        assertEquals(id, interaction.getId());
        assertEquals(type, interaction.getType());
        assertEquals(notes, interaction.getNotes());
        assertEquals(date, interaction.getDate());
        assertEquals(isImportant, interaction.isImportant());
        assertEquals(sponsor, interaction.getSponsor());
    }

}
