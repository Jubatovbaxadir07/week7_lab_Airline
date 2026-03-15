import java.util.ArrayList;
import java.util.List;

public class Flight {
    private String flightNumber;
    private Airport departure;
    private Airport arrival;
    private int durationinMinutes;

    private List<WeeklySchedule> weeklySchedules;
    private List<CustomSchedule> customSchedules;
    private List<FlightInstance> flightInstances;

    public Flight(String flightNumber, Airport departure, Airport arrival, int durationinMinutes) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.durationinMinutes = durationinMinutes;
        this.weeklySchedules = new ArrayList<>();
        this.customSchedules = new ArrayList<>();
        this.flightInstances = new ArrayList<>();
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public Airport getDeparture() {
        return departure;
    }

    public Airport getArrival() {
        return arrival;
    }

    public int getDurationMinutes() {
        return durationinMinutes;
    }

    public List<WeeklySchedule> getWeeklySchedules() {
        return weeklySchedules;
    }

    public List<CustomSchedule> getCustomSchedules() {
        return customSchedules;
    }

    public List<FlightInstance> getFlightInstances() {
        return flightInstances;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public void setDeparture(Airport departure) {
        this.departure = departure;
    }

    public void setArrival(Airport arrival) {
        this.arrival = arrival;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationinMinutes = durationMinutes;
    }

    public void addWeeklySchedules(WeeklySchedule schedule) {
        this.weeklySchedules.add(schedule);
    }

    public void addCustomSchedules(CustomSchedule schedule) {
        this.customSchedules.add(schedule);
    }

    public void addFlightInstance(FlightInstance instance) {
        flightInstances.add(instance);
    }

    public void removeFlightInstance(FlightInstance instance) {
        flightInstances.remove(instance);
    }

    @Override
    public String toString() {
        return "Flight{flightNumber='" + flightNumber + "', departure=" + departure +
            ", arrival=" + arrival + ", durationInMinutes=" + durationinMinutes + "}";
    }
}
