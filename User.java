// User.java
// Model class representing a user in the system

public class User {
    private String id;    // Unique identifier for the user
    private String name;  // User's name

    /**
     * Constructor to initialize User object
     * @param id Unique ID for the user
     * @param name Name of the user
     */
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Getter for user ID
     * @return User ID
     */
    public String getId() {
        return id;
    }

    /**
     * Getter for user name
     * @return User name
     */
    public String getName() {
        return name;
    }

    /**
     * Setter for user ID
     * @param id New ID
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Setter for user name
     * @param name New name
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "'}";
    }
}