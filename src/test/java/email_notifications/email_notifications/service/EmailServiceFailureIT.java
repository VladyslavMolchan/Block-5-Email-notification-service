package email_notifications.email_notifications.service;

import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@SpringBootTest
class EmailServiceFailureIT {

    @Autowired
    private EmailService emailService;

    @Autowired
    private EmailMessageRepository repository;

    @MockBean
    private JavaMailSender mailSender;

    @Test
    void shouldMarkEmailAsFailedWhenSmtpFails() {

        doThrow(new MailAuthenticationException("Auth failed"))
                .when(mailSender)
                .send(any(SimpleMailMessage.class));

        EmailMessage email = EmailMessage.builder()
                .to("fail@gmail.com")
                .subject("Fail")
                .content("Fail content")
                .status(EmailStatus.NEW)
                .attempts(0)
                .build();

        email = repository.save(email);

        emailService.sendEmail(email);

        EmailMessage saved = repository.findById(email.getId()).orElseThrow();

        assertEquals(EmailStatus.FAILED, saved.getStatus());
        assertEquals(1, saved.getAttempts());
        assertTrue(saved.getErrorMessage().contains("Auth failed"));
    }
}

