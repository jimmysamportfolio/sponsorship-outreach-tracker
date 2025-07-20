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

}