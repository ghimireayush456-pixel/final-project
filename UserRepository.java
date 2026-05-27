// UserRepository.java
// Repository class to handle data persistence for users

public class UserRepository {

    /**
     * Saves a user object to the data store
     * @param user User object to save
     */
    public void saveUser(UserEntity user) {
        // Placeholder for saving user to database
        System.out.println("Saving user: " + user.getName());
        // Implement actual database save logic here
    }
}

class UserEntity {
    private String name;

    public UserEntity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}