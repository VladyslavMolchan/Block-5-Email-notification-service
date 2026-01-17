package email_notifications.email_notifications.service;


import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.Instant;


@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final EmailMessageRepository repository;

    @Value("${spring.mail.username}")
    private String from;

    public void sendEmail(EmailMessage email) {

        int attempts = email.getAttempts() == 0 ? 1 : email.getAttempts() + 1;
        email.setAttempts(attempts);
        email.setLastAttemptTime(Instant.now());

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(email.getTo());
            message.setSubject(email.getSubject());
            message.setText(email.getContent());

            mailSender.send(message);

            email.setStatus(EmailStatus.SENT);
            email.setErrorMessage(null);

            repository.save(email);

            log.info("Email sent successfully to {}", email.getTo());

        } catch (MailException ex) {

            email.setStatus(EmailStatus.FAILED);
            email.setErrorMessage(ex.getClass().getSimpleName() + ": " + ex.getMessage());

            repository.save(email);

            log.error("Failed to send email to {}", email.getTo(), ex);
        }
    }
}
