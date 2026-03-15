import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

public class CustomSchedule {
    private LocalDate customDate;
    private LocalTime departureTime;

    public CustomSchedule(LocalDate customDate, LocalTime departureTime) {
        this.customDate = customDate;
        this.departureTime = departureTime;
    }

    public LocalDate getCustomDate() {
        return customDate;
    }

    public void setCustomDate(LocalDate customDate) {
        this.customDate = customDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    @Override
    public String toString() {
        return "CustomSchedule{customDate=" + customDate + ", departureTime=" + departureTime + "}";
    }
}
