package model;

// Represents an action item/deliverable with the associated interaction that created it: 
public class Deliverable implements Comparable<Deliverable> {
    private int id;
    private String description;
    private String dueDate;
    private Double dueDateAsDouble;
    private String dateCreated;
    private Interaction associatedInteraction;
    private boolean isComplete;

    // requires: description must be < 500 chars AND dates must be in form
    // DD/MM/YYYY
    // effects: constructs a deliverable with initial field values and automatically
    // not complete
    // dueDateAsDouble is represented in the form YYYY.MMDD
    public Deliverable(int id, String description, String dueDate, String dateCreated,
            Interaction associatedInteraction) {
        this.id = id;
        this.description = description;
        this.dueDate = dueDate;
        this.dateCreated = dateCreated;
        this.associatedInteraction = associatedInteraction;
        isComplete = false;

        Double year = Double.parseDouble(dueDate.substring(6, 10));
        Double month = Double.parseDouble(dueDate.substring(3, 5)) * 0.01;
        Double day = Double.parseDouble(dueDate.substring(0, 2)) * 0.0001;
        Double dueDateAsDouble = year + month + day;
        this.dueDateAsDouble = dueDateAsDouble;

    }

    // modifies: this
    // effects: toggles complete field
    public void toggleIsComplete() {
        isComplete = !isComplete;
    }

    public String getDescription() {
        return description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public Double getDueDateAsDouble() {
        return dueDateAsDouble;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public Interaction getAssociatedInteraction() {
        return associatedInteraction;
    }

    public boolean isComplete() {
        return isComplete;
    }

    public int getId() {
        return id;
    }

    // commented out since unsure if allowed to employ this 
    // effects: overrides default compareTo feature, so that the java sort feature sorts by dueDateAsDouble
    // @Override
    // public int compareTo(Deliverable second) {
    //    return dueDateAsDouble.compareTo(second.dueDateAsDouble);
    //}
}