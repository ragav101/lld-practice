package com.lld.solid.isp.example;

/**
 * ✅ GOOD: small role-based interfaces. Each class implements only what it supports.
 */
public class Good {

    interface EmailSender { void sendEmail(String to, String msg); }
    interface SmsSender   { void sendSms(String phone, String msg); }
    interface PushSender  { void sendPush(String deviceId, String msg); }

    static class TwilioSmsSender implements SmsSender {
        public void sendSms(String phone, String msg) {
            System.out.println("SMS to " + phone + ": " + msg);
        }
    }

    static class SesEmailSender implements EmailSender {
        public void sendEmail(String to, String msg) {
            System.out.println("Email to " + to + ": " + msg);
        }
    }

    // A client depends only on the role it needs
    static class OtpService {
        private final SmsSender smsSender;
        OtpService(SmsSender smsSender) { this.smsSender = smsSender; }

        void sendOtp(String phone) { smsSender.sendSms(phone, "Your OTP is 4321"); }
    }

    public static void main(String[] args) {
        new OtpService(new TwilioSmsSender()).sendOtp("+91-9999999999");
        new SesEmailSender().sendEmail("alice@example.com", "Welcome!");
    }
}
