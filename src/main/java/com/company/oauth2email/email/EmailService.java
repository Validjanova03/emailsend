package com.company.oauth2email.email;

public interface EmailService {
    void sendLoginNotification(String toEmail, String userName);
}
