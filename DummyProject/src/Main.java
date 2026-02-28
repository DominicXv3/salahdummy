/*
==========================================================
Dummy Project
Author: Dominic Xaviera
Description: Simple Java Project for GitHub Submission
==========================================================
*/

class User {
    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void displayUser() {
        System.out.println("Name  : " + name);
        System.out.println("Email : " + email);
    }
}

class UserService {

    public void registerUser(String name, String email) {
        User user = new User(name, email);
        System.out.println("User successfully registered!");
        user.displayUser();
    }
}

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Dummy Java Project ===");

        UserService service = new UserService();
        service.registerUser("Dominic", "dominic@email.com");

        System.out.println("Program finished successfully.");
    }
}