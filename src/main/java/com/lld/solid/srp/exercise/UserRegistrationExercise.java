package com.lld.solid.srp.exercise;

/**
 * EXERCISE: User registration (SRP)
 *
 * Problem:
 * The UserService below validates input, hashes the password, saves the user
 * and sends a welcome email, all in one method. Product now wants SMS welcome
 * messages and the DBA wants to switch from MySQL to Postgres. Every one of
 * those changes forces an edit to the same class.
 *
 * Goal: refactor so that each class has exactly one reason to change.
 */
public class UserRegistrationExercise {

    // TODO: Extract validation into a UserValidator class.
    // TODO: Extract password hashing into a PasswordEncoder class.
    // TODO: Extract persistence into a UserRepository class.
    // TODO: Extract the welcome message into a WelcomeNotifier class.
    // TODO: Make UserService only coordinate those collaborators.
    static class UserService {

        void register(String email, String password) {
            // validation
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (password == null || password.length() < 8) {
                throw new IllegalArgumentException("Password too short");
            }

            // hashing
            String hashed = Integer.toHexString(password.hashCode());

            // persistence
            System.out.println("INSERT INTO users(email, password) VALUES ('" + email + "', '" + hashed + "')");

            // notification
            System.out.println("Sending welcome email to " + email);
        }
    }

    public static void main(String[] args) {
        new UserService().register("bob@example.com", "secret123");
    }
}
