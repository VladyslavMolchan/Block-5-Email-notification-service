package email_notifications.email_notifications.service;

import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class FailedEmailRetryJob {

    private final EmailMessageRepository repository;
    private final EmailService emailService;

    @Scheduled(fixedDelay = 5 * 60 * 1000)
    public void retryFailedEmails() {

        List<EmailMessage> failedEmails =
                repository.findByStatus(EmailStatus.FAILED);

        if (failedEmails.isEmpty()) {
            log.debug("Retry job: no failed emails found");
            return;
        }

        log.info("Retry job started. Found {} failed emails", failedEmails.size());

        for (EmailMessage email : failedEmails) {
            emailService.sendEmail(email);
        }
    }
}
