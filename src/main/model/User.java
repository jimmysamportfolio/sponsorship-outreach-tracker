package model;

// represents a user of the sponsorship lead tracker
// TODO: add permissions
public class User {
    private int id;
    private String name;
    private String position;

    // effects: constructs a user with given initial values
    public User(int id, String name, String position) {
        this.id = id;
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getPosition() {
        return position;
    }


}
