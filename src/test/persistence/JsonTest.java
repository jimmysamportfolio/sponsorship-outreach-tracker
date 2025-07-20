package persistence;

import model.Sponsor;
import model.Interaction;
import model.LeadTracker;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// modeled after UBC CPSC 210 JsonSerializationDemo
public class JsonTest {
    protected void checkSponsor(int id, String name, String company, String position, String industry,
                                 String notes, String contact, List<Interaction> interactions, Sponsor sponsor) {
        assertEquals(id, sponsor.getId());
        assertEquals(name, sponsor.getName());
        assertEquals(company, sponsor.getCompany());
        assertEquals(position, sponsor.getPosition());
        assertEquals(industry, sponsor.getIndustry());
        assertEquals(notes, sponsor.getNotes());
        assertEquals(contact, sponsor.getContact());
        assertEquals(interactions, sponsor.getInteractions());
    }

    protected void checkInteraction(int id, String type, String notes, String date, boolean isImportant,
            Interaction interaction) {
        assertEquals(id, interaction.getId());
        assertEquals(type, interaction.getType());
        assertEquals(notes, interaction.getNotes());
        assertEquals(date, interaction.getDate());
        assertEquals(isImportant, interaction.isImportant());

    }
}