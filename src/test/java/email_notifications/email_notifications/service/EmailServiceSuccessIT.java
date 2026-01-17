package email_notifications.email_notifications.service;

import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmailServiceSuccessIT {

    @Autowired
    private EmailService emailService;

    @Autowired
    private EmailMessageRepository repository;

    @MockBean
    private JavaMailSender mailSender;

    @Test
    void shouldSendEmailSuccessfully() {

        EmailMessage email = EmailMessage.builder()
                .to("test@gmail.com")
                .subject("Test subject")
                .content("Test content")
                .status(EmailStatus.NEW)
                .attempts(0)
                .build();

        email = repository.save(email);

        emailService.sendEmail(email);

        EmailMessage saved = repository.findById(email.getId()).orElseThrow();

        assertEquals(EmailStatus.SENT, saved.getStatus());
        assertNull(saved.getErrorMessage());
        assertTrue(saved.getAttempts() >= 1);
        assertNotNull(saved.getLastAttemptTime());
    }
}
