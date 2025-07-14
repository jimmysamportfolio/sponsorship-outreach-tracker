package model;

// Represents an action item/deliverable with the associated interaction that created it: 
public class Deliverable {
    private String description;
    private String dueDate;
    private String dateCreated;
    private Interaction associatedInteraction;
    private boolean isComplete;

    // requires: description must be < 500 chars AND dates must be in form DD/MM/YYYY 
    // effects: constructs a deliverable with initial field values and automatically not complete
    public Deliverable() {
        
    }

    // modifies: this
    // effects: toggles complete field
    public toggleIsComplete() {
        
    }

    public String getDescription() {

    }

    public String getDueDate() {

    }

    public String getDateCreate() {

    }

    public Interaction getAssociatedInteraction() {

    }

    public boolean isComplete() {

    }

}