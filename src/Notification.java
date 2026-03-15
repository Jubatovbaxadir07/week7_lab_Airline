import java.time.LocalDate;
import java.util.Date;

public abstract class Notification {
    protected int notificationId;
    protected LocalDate createdOn;
    protected String content;

    public Notification(int notificationId, LocalDate createdOn, String content) {
        this.notificationId = notificationId;
        this.createdOn = createdOn;
        this.content = content;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public abstract boolean send();

    @Override
    public String toString() {
        return "Notification{" +
            "notificationId=" + notificationId +
            ", creationDate=" + createdOn +
            ", content='" + content + '\'' +
            '}';
    }
}
