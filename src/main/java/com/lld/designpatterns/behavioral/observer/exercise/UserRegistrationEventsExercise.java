package com.lld.designpatterns.behavioral.observer.exercise;

/**
 * EXERCISE: Side effects of user registration (Observer)
 *
 * Problem:
 * After a user signs up, UserService directly calls the welcome email,
 * a referral bonus, a CRM sync and an analytics tracker. Marketing now wants
 * a Slack alert for enterprise sign-ups, and the CRM team wants its sync turned
 * off in some environments. Each request means editing UserService.
 *
 * Goal: UserService should only publish a UserRegisteredEvent. Each side effect
 * becomes an independent listener that can be added or removed without touching UserService.
 */
public class UserRegistrationEventsExercise {

    static class WelcomeEmailService { void send(String email) { System.out.println("  Welcome email -> " + email); } }
    static class ReferralService { void credit(String referrer) { System.out.println("  Referral bonus -> " + referrer); } }
    static class CrmService { void sync(String email) { System.out.println("  CRM synced " + email); } }
    static class AnalyticsService { void track(String email) { System.out.println("  Analytics: signup " + email); } }

    // TODO: Create a UserRegisteredEvent record (userId, email, referrerId, plan).
    // TODO: Create a UserRegisteredListener interface.
    // TODO: Turn each side effect into a listener class.
    // TODO: Give UserService a subscribe() method and publish the event instead of calling services directly.
    // TODO: Add an EnterpriseSlackAlertListener (only reacts when plan == "ENTERPRISE") without touching UserService.
    // BONUS TODO: How would this look with Spring's ApplicationEventPublisher and @EventListener?
    static class UserService {
        private final WelcomeEmailService emailService = new WelcomeEmailService();
        private final ReferralService referralService = new ReferralService();
        private final CrmService crmService = new CrmService();
        private final AnalyticsService analyticsService = new AnalyticsService();

        void register(String email, String referrerId, String plan) {
            System.out.println("User " + email + " saved (plan=" + plan + ")");
            emailService.send(email);
            if (referrerId != null) {
                referralService.credit(referrerId);
            }
            crmService.sync(email);
            analyticsService.track(email);
        }
    }

    public static void main(String[] args) {
        new UserService().register("dave@example.com", "USR-7", "ENTERPRISE");
    }
}
