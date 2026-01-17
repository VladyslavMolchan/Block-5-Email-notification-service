package email_notifications.email_notifications.service;

import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest
class FailedEmailRetryJobIT {

    @Autowired
    private FailedEmailRetryJob retryJob;

    @Autowired
    private EmailMessageRepository repository;

    @MockBean
    private JavaMailSender mailSender;

    @Test
    void retryJobShouldAttemptToResendFailedEmails() {

        doThrow(new MailSendException("SMTP down"))
                .when(mailSender)
                .send(any(SimpleMailMessage.class));

        EmailMessage email = EmailMessage.builder()
                .to("retry@gmail.com")
                .subject("Retry")
                .content("Retry")
                .status(EmailStatus.FAILED)
                .attempts(1)
                .build();

        repository.save(email);

        retryJob.retryFailedEmails();

        EmailMessage saved = repository.findById(email.getId()).orElseThrow();

        assertEquals(EmailStatus.FAILED, saved.getStatus());
        assertEquals(2, saved.getAttempts());
        assertNotNull(saved.getLastAttemptTime());
    }
}
