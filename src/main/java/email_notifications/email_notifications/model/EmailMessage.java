package email_notifications.email_notifications.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;


import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "email_messages")
public class EmailMessage {

    @Id
    private String id;

    private String subject;
    private String content;
    private String to;

    private EmailStatus status;

    private String errorMessage;
    private int attempts;


    @Field(type = FieldType.Date, format = DateFormat.epoch_millis)
    private Instant lastAttemptTime;
}
