package email_notifications.email_notifications.listener;


import email_notifications.email_notifications.dto.EmailMessageDto;
import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;
import email_notifications.email_notifications.repository.EmailMessageRepository;
import email_notifications.email_notifications.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class EmailListener {

    private final EmailMessageRepository repository;
    private final EmailService emailService;

    @RabbitListener(queues = "emailQueue")
    public void receiveEmailMessage(EmailMessageDto dto) {

        EmailMessage email = EmailMessage.builder()
                .to(dto.getTo())
                .subject(dto.getSubject())
                .content(dto.getContent())
                .status(EmailStatus.NEW)
                .attempts(0)
                .build();

        repository.save(email);
        emailService.sendEmail(email);

        log.info("Email message received from queue and processed for {}", email.getTo());
    }
}
