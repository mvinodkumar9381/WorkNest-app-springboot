package com.WorkNest.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSenderService {

    @Autowired(required = false)
    private JavaMailSender javaMailSender;

    public void sendMail(String to, String subject, String body) {
        if (javaMailSender != null) {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            javaMailSender.send(msg);
        } else {
            // Fallback: simple console log for development
            System.out.println("[MailSenderService] To: " + to + ", Subject: " + subject + ", Body: " + body);
        }
    }
}
