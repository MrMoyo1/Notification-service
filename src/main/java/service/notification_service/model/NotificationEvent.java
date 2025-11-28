package service.notification_service.model;
import java.io.Serializable;
import java.time.LocalDateTime;


public class NotificationEvent implements Serializable {
      
    private String id;
    private String message;
    private String recipient;
    private String type;
    private LocalDateTime timestamp;

    // Constructeurs
    public NotificationEvent() {
    }

    public NotificationEvent(String id, String message, String recipient, String type) {
        this.id = id;
        this.message = message;
        this.recipient = recipient;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "NotificationEvent{" +
                "id='" + id + '\'' +
                ", message='" + message + '\'' +
                ", recipient='" + recipient + '\'' +
                ", type='" + type + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
