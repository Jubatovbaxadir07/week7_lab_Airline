import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightInstance {

    private Flight flight;
    private LocalDateTime departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;

    private Pilot[] pilots;
    private List<FlightSeat> seats;
    private List<Crew> crews;
    private List<FlightReservation> reservations;

    public FlightInstance(Flight flight, LocalDateTime departureTime, String gate,
                          FlightStatus status, Aircraft aircraft) {
        this.flight = flight;
        this.departureTime = departureTime;
        this.gate = gate;
        this.status = status;
        this.aircraft = aircraft;

        this.pilots = new Pilot[2];
        this.seats = new ArrayList<>();
        this.crews = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public Flight getFlight() {
        return flight;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public String getGate() {
        return gate;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public Pilot[] getPilots() {
        return pilots;
    }

    public List<FlightSeat> getSeats() {
        return seats;
    }

    public List<Crew> getCrews() {
        return crews;
    }

    public List<FlightReservation> getReservations() {
        return reservations;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setGate(String gate) {
        this.gate = gate;
    }

    public void setStatus(FlightStatus status) {
        this.status = status;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    public void setPilot(int index, Pilot pilot) {
        if (index >= 0 && index < pilots.length) {
            pilots[index] = pilot;
        }
    }

    public void addSeat(FlightSeat seat) {
        seats.add(seat);
    }

    public void addCrew(Crew crew) {
        crews.add(crew);
    }

    public void addReservation(FlightReservation reservation) {
        reservations.add(reservation);
    }

    public void removeReservation(FlightReservation reservation) {
        reservations.remove(reservation);
    }

    public void cancel() {
        this.status = FlightStatus.CANCELLED;
    }

    public void updateStatus(FlightStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "FlightInstance{" +
            "flight=" + flight.getFlightNumber() +
            ", departureTime=" + departureTime +
            ", gate='" + gate + '\'' +
            ", status=" + status +
            ", aircraft=" + aircraft.getName() +
            ", pilots=" + pilots.length +
            ", seats=" + seats.size() +
            ", crews=" + crews.size() +
            ", reservations=" + reservations.size() +
            '}';
    }
}
