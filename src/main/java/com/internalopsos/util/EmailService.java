package com.internalopsos.util;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendEmail(String to, String subject, String body) {
        // TODO: integrate JavaMailSender
        System.out.println("Email to: " + to + " | Subject: " + subject);
    }
}
