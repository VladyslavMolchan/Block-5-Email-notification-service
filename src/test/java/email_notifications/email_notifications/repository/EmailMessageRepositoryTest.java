package email_notifications.email_notifications.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.elasticsearch.DataElasticsearchTest;
import email_notifications.email_notifications.model.EmailMessage;
import email_notifications.email_notifications.model.EmailStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

@DataElasticsearchTest
class EmailMessageRepositoryTest {

    @Autowired
    private EmailMessageRepository repository;

    @BeforeEach
    void setUp() {

        repository.deleteAll();
    }

    @Test
    void shouldSaveAndFindByStatus() {
        EmailMessage email = EmailMessage.builder()
                .to("repo@test.com")
                .subject("Repo test")
                .content("content")
                .status(EmailStatus.FAILED)
                .attempts(1)
                .build();

        repository.save(email);

        List<EmailMessage> failed = repository.findByStatus(EmailStatus.FAILED);

        System.out.println("Found emails: " + failed.size());
        assertEquals(1, failed.size());
    }
}
