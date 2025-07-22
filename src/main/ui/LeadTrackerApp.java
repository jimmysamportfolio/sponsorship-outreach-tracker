package ui;

import java.util.List;

import model.Interaction;
import model.LeadTracker;
import model.Sponsor;
import exceptions.InvalidInputException;
import persistence.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;


// represents the model for the lead tracker that holds a list of sponsors
public class LeadTrackerApp {
    private Scanner input;
    private LeadTracker leadTracker;
    private int nextSponsorId;
    private int nextInteractionId;
    private JsonWriter writer;
    private static final String DATA_LOCATION = "./data/leadTracker.json"; 
    private JsonReader reader;

    // effects: constructs a LeadTracker and runs application
    public LeadTrackerApp() {
        input = new Scanner(System.in);
        System.out.println("Name of LeadTracker App:");
        String name = input.next();
        leadTracker = new LeadTracker(name);
        writer = new JsonWriter(DATA_LOCATION);
        reader = new JsonReader(DATA_LOCATION);
        runLeadTracker();
    }

    // modifies: this
    // effects: processes user input
    public void runLeadTracker() {
        boolean keepGoing = true;
        String command = null;
        input = new Scanner(System.in);
        
        while (keepGoing) {
            try {
                displayMenu();
                command = input.next();
                command = command.toLowerCase();
                keepGoing = processCommand(command);

            } catch(InvalidInputException e) {
                System.out.println("Invalid Input.");
                displayMenu();
                command = input.next();
                command = command.toLowerCase();
            }
        }
        
        System.out.println("\nGoodbye");

    }

    // effects: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from below options:");
        System.out.println("\ta -> Add sponsor:");
        System.out.println("\ti -> Add interaction");
        System.out.println("\tv -> View sponsors: ");
        System.out.println("\tq -> Quit Application:");
        System.out.println("\ts -> Save Lead Tracker to File");
        System.out.println("\tl -> Load Lead Tracker From File");
    }
    
    // modifies: this
    // effects: processes user commands
    private boolean processCommand(String command) throws InvalidInputException {
        if (command.equals("a")) {
            addSponsor();
            return true;
        } else if (command.equals("i")) {
            addInteraction();
            return true;
        } else if (command.equals("v")) {
            viewSponsorInformation();
            return true;
        } else if (command.equals("q")) {
            return false;
        } else if (command.equals("s")) {
            try {
                writer.open();
                writer.write(leadTracker);
                writer.close();
                return true;
            } catch (FileNotFoundException e) {
                System.out.println("Could Not Find File Path");
                return true;
            }

        } else if (command.equals("l")) {
            try {
                leadTracker = reader.read();
                return true;
            } catch (IOException e) {
                System.out.println("An Error Occured While Reading From File");
                return true;
            }

        } else {
            throw new InvalidInputException("User entered an invalid key.");
        }
    }

    // modifies: this
    // effects: process user inputs to add a sponsor
    private void addSponsor() {
        int id = nextSponsorId;
        nextSponsorId++;

        System.out.println("Sponsor name: ");
        String name = input.next();

        System.out.println("Company: ");
        String company = input.next();

        System.out.println("Industry: ");
        String industry = input.next();

        System.out.println("Position: ");
        String position = input.next();

        System.out.println("Notes: ");
        String notes = input.next();

        System.out.println("Contact: ");
        String contact = input.next();

        Sponsor sponsor = new Sponsor(id, name, company, industry, position, notes, contact);
        leadTracker.addSponsor(sponsor);
    }

    // modifies: sponsor
    // effects: views and allows user to modify the interactions of a given sponsor
    private void editInteractionForSponsor(Sponsor sponsor) {
        List<Interaction> interactions = sponsor.getInteractions();
        if (interactions.isEmpty()) {
            System.out.println("This sponsor has no interactions.");
            return;
        }
    
        System.out.println(sponsor.getName() + " Interactions:");
        for (Interaction i : interactions) {
            System.out.println("Id: " + i.getId() + " | Type: " + i.getType() + " | Notes: " + i.getNotes());
        }
    
        while (true) {
            System.out.print("Enter the Id of the interaction you would like to edit (or type q to quit): ");
            String idInput = input.next();
    
            if (idInput.equalsIgnoreCase("q")) {
                return;
            }
    
            try {
                int id = Integer.parseInt(idInput);
                Interaction interactionToEdit = null;
                for (Interaction i : interactions) {
                    if (i.getId() == id) {
                        interactionToEdit = i;
                        break;
                    }
                }
    
                if (interactionToEdit == null) {
                    System.out.println("Interaction with Id " + id + " not found.");
                } else {
                    input.nextLine(); 
                    System.out.println("Current notes: " + interactionToEdit.getNotes());
                    System.out.print("Enter new notes: ");
                    String newNotes = input.nextLine();
                    interactionToEdit.setNotes(newNotes);
                    System.out.println("Notes updated successfully.");
                    return;
                }
    
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid interaction id.");
            }
        }
    }

    // modifies: this
    // effects: adds interactions to the sponsor, does nothing if it can't find the sponsor in the list of leads
    private void addInteraction() {
        int id = nextInteractionId++;
        
        System.out.println("Interaction type: ");
        String type = input.next();
    
        System.out.println("Notes: ");
        String notes = input.next();
    
        System.out.println("Date: ");
        String date = input.next();
    
        boolean importance = false;
        while (true) {
            System.out.println("Is this important?: Y/N");
            String answer = input.next().toLowerCase();
            if (answer.equals("y")) {
                importance = true;
                break;
            } else if (answer.equals("n")) {
                importance = false;
                break;
            } else {
                System.out.println("Please enter Y or N.");
            }
        }
    
        Sponsor sponsor = null;
        while (sponsor == null) {
            System.out.println("Sponsor name:");
            String sponsorName = input.next();
            sponsor = getSponsorFromName(sponsorName);
            if (sponsor == null) {
                System.out.println("Sponsor not found. Try again.");
            }
        }
    
        Interaction interaction = new Interaction(id, type, notes, date, importance);
        sponsor.addInteraction(interaction);
        System.out.println("Interaction added successfully.");
    }

    // requires: 
    // effects: views all sponsors in the list of potential leads // reprompts invalid inputs
    private void viewSponsorInformation() {
        if (leadTracker.getSponsors().isEmpty()) {
            System.out.println("No sponsors available.");
            return;
        }

        System.out.println("--------- Sponsor List ---------");
        for (int i = 0; i < leadTracker.getSponsors().size(); i++) {
            Sponsor lead = leadTracker.getSponsors().get(i);
            System.out.println(i + ". " + lead.getName());
        }

        while (true) {
            System.out.println("--------- View individual sponsor by typing ID (or type q to quit): ---------");
            String inputString = input.next();

            if (inputString.equalsIgnoreCase("q")) {
                return;
            }

            try {
                int id = Integer.parseInt(inputString);
                if (id < 0 || id >= leadTracker.getSponsors().size()) {
                    System.out.println("Invalid sponsor ID.");
                } else {
                    Sponsor sponsor = leadTracker.getSponsors().get(id);
                    displaySponsorInformation(sponsor);

                    System.out.println("Do you want to edit one of this sponsor's interactions? (Y/N)");
                    String editResponse = input.next().toLowerCase();
                    if (editResponse.equals("y")) {
                        editInteractionForSponsor(sponsor);
                    }
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // effects: displays information about a sponsor
    private void displaySponsorInformation(Sponsor sponsor) {
        System.out.println(
                "Sponsor id: " + sponsor.getId() + "\n"
                + "Name: " + sponsor.getName() + "\n"
                + "Company: " + sponsor.getCompany() + "\n"
                + "Position: " + sponsor.getPosition() + "\n"
                + "Industry: " + sponsor.getIndustry() + "\n"
                + "Contact: " + sponsor.getContact() + "\n"
                + "Notes: " + sponsor.getNotes() + "\n"
                + "Interactions: " + sponsor.getInteractions() + " \n");
    }

    public List<Sponsor> getLeads() {
        return leadTracker.getSponsors();
    }

    // effects: returns sponsor of type sponsor in leads that has name that matches sponsorName
    private Sponsor getSponsorFromName(String sponsorName) {
        for (Sponsor s : leadTracker.getSponsors()) {
            if (s.getName().equalsIgnoreCase(sponsorName)) {
                return s;
            } 
        }
        return null; 
    }

}
