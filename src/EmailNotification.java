import java.time.LocalDate;
import java.util.Date;

public class EmailNotification extends Notification {
    private String email;

    public EmailNotification(int notificationId, LocalDate createdOn, String content, String email) {
        super(notificationId, createdOn, content);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean send() {
        if (email == null || email.isEmpty()) {
            return false;
        }

        System.out.println("Sending EMAIL to " + email + ": " + content);
        return true;
    }

    @Override
    public String toString() {
        return "EmailNotification{" +
            "notificationId=" + notificationId +
            ", emailAddress='" + email + '\'' +
            ", content='" + content + '\'' +
            '}';
    }
}
