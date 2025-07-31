package persistence;

import model.Interaction;
import model.Sponsor;
import model.LeadTracker;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class JsonWriterTest extends JsonTest {
    private LeadTracker leadTracker;
    private Sponsor testSponsor;
    private Sponsor testSponsor2;
    private JsonWriter writer;
    private JsonReader reader;
    private Interaction testInteraction;
    private Interaction testInteraction2;

    @Before
    public void runBefore() {
        leadTracker = new LeadTracker("Jimmy's Lead Tracker");
    }

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testWriterEmptyLeadTracker() {
        try {
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyLeadTracker.json");
            writer.open();
            writer.write(leadTracker);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyLeadTracker.json");
            leadTracker = reader.read();
            assertEquals("Jimmy's Lead Tracker", leadTracker.getName());
            assertEquals(0, leadTracker.getNumSponsors());
        } catch (IOException e) {
            fail("Exception should not have been thrown");

        }
    }

    @Test
    public void testWriterGeneralLeadTracker() {
        try {
            setupGeneralTest();
            assertEquals("Jimmy's Lead Tracker", leadTracker.getName());
            List<Sponsor> sponsors = leadTracker.getSponsors();
            assertEquals(2, sponsors.size());

            Sponsor readSponsor = sponsors.get(0);
            Sponsor readSponsor2 = sponsors.get(1);
            List<Interaction> interactions = sponsors.get(0).getInteractions();
            Interaction readInteraction = interactions.get(0);
            Interaction readInteraction2 = interactions.get(1);

            checkSponsor(0, "Jimbo", "Amazon", "Tech consultant",
                    "Consulting", "idk", "N/A", Collections.emptyList(), readSponsor2);
            checkSponsor(2, "Lol", "Amazon", "TA Director",
                    "Technology", "John@google.com", "notes..", interactions, readSponsor);

            checkInteraction(1, "meeting", "Successful meeting.", "13/05/2024", true, readInteraction);
            checkInteraction(2, "email", "Success", "14/04/2024", false, readInteraction2);

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    private void setupGeneralTest() throws FileNotFoundException, IOException {
        testSponsor = new Sponsor(0, "Jimbo", "Amazon", "Tech consultant", "Consulting", "idk", "N/A");
        testSponsor2 = new Sponsor(2, "Lol", "Amazon", "TA Director",
                "Technology", "John@google.com", "notes..");
        leadTracker.addSponsor(testSponsor2);
        leadTracker.addSponsor(testSponsor);

        testInteraction = new Interaction(1, "meeting", "Successful meeting.", "13/05/2024", true);
        testInteraction2 = new Interaction(2, "email", "Success", "14/04/2024", false);
        testSponsor2.addInteraction(testInteraction);
        testSponsor2.addInteraction(testInteraction2);

        writer = new JsonWriter("./data/testWriterGeneralLeadTracker.json");
        writer.open();
        writer.write(leadTracker);
        writer.close();

        reader = new JsonReader("./data/testWriterGeneralLeadTracker.json");
        leadTracker = reader.read();
    }

}
