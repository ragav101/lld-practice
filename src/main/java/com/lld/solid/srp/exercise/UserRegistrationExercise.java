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
    static class UserValidator {
        public void validateUser(String email, String password) {
            // validation
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Invalid email");
            }
            if (password == null || password.length() < 8) {
                throw new IllegalArgumentException("Password too short");
            }
        }
    }
    // TODO: Extract password hashing into a PasswordEncoder class.
    static class PasswordEncoder {

        public String encodePassword(String password) {
           return Integer.toHexString(password.hashCode());
        }
    }
    // TODO: Extract persistence into a UserRepository class.
    static class UserRepository {

        public void saveUser(String email, String hashed) {
            System.out.println("INSERT INTO users(email, password) VALUES ('" + email + "', '" + hashed + "')");
        }
    }

    // TODO: Extract the welcome message into a WelcomeNotifier class.
    static class WelcomeNotifier {

        public void sendWelcomeEmail(String email) {
            System.out.println("Sending welcome email to " + email);
        }
    }
    // TODO: Make UserService only coordinate those collaborators.
    static class UserService {

        private final UserValidator userValidator = new UserValidator();
        private final PasswordEncoder passwordEncoder = new PasswordEncoder();
        private final UserRepository userRepository = new UserRepository();
        private final WelcomeNotifier welcomeNotifier = new WelcomeNotifier();

        public void register(String email, String password) {

            userValidator.validateUser(email, password);
            String hashed = passwordEncoder.encodePassword(password);
            userRepository.saveUser(email, hashed);
            welcomeNotifier.sendWelcomeEmail(email);
        }
    }

    public static void main(String[] args) {
        new UserService().register("bob@example.com", "secret123");
    }
}
