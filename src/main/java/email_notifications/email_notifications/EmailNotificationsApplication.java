package email_notifications.email_notifications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EmailNotificationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmailNotificationsApplication.class, args);
    }

}
