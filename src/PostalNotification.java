import java.time.LocalDate;
import java.util.Date;

public class PostalNotification extends Notification {
    private Address address;

    public PostalNotification(int notificationId, LocalDate createdOn, String content, Address address) {
        super(notificationId, createdOn, content);
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public boolean send() {
        if (address == null) {
            return false;
        }

        System.out.println("Sending POSTAL mail to " + address + ": " + content);
        return true;
    }

    @Override
    public String toString() {
        return "PostalNotification{" +
            "notificationId=" + notificationId +
            ", address=" + address +
            ", content='" + content + '\'' +
            '}';
    }
}
