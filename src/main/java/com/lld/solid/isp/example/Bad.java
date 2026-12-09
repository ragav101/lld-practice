package com.lld.solid.isp.example;

/**
 * ❌ BAD: one fat interface. TwilioSmsSender only sends SMS,
 * but it is forced to implement email and push too.
 */
public class Bad {

    interface NotificationSender {
        void sendEmail(String to, String msg);
        void sendSms(String phone, String msg);
        void sendPush(String deviceId, String msg);
    }

    static class TwilioSmsSender implements NotificationSender {
        public void sendSms(String phone, String msg) {
            System.out.println("SMS to " + phone + ": " + msg);
        }
        public void sendEmail(String to, String msg) {
            throw new UnsupportedOperationException("Not an email provider");    // forced
        }
        public void sendPush(String deviceId, String msg) {
            throw new UnsupportedOperationException("Not a push provider");      // forced
        }
    }

    public static void main(String[] args) {
        NotificationSender sender = new TwilioSmsSender();
        sender.sendSms("+91-9999999999", "Your OTP is 4321");
        // sender.sendEmail(...) compiles fine but blows up at runtime
    }
}
