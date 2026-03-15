import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlightReservation {

    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap;
    private ReservationStatus status;

    private Itinerary itinerary;
    private Payment payment;
    private List<Notification> notifications;

    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.seatMap = new HashMap<>();
        this.status = ReservationStatus.REQUESTED;
        this.notifications = new ArrayList<>();
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public FlightInstance getFlight() {
        return flight;
    }

    public Map<Passenger, FlightSeat> getSeatMap() {
        return seatMap;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public Itinerary getItinerary() {
        return itinerary;
    }

    public Payment getPayment() {
        return payment;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setFlight(FlightInstance flight) {
        this.flight = flight;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public void setItinerary(Itinerary itinerary) {
        this.itinerary = itinerary;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public void assignSeat(Passenger passenger, FlightSeat seat) {
        seatMap.put(passenger, seat);
    }

    public void removePassenger(Passenger passenger) {
        seatMap.remove(passenger);
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    public FlightSeat getSeatForPassenger(Passenger passenger) {
        return seatMap.get(passenger);
    }

    @Override
    public String toString() {
        return "FlightReservation{" +
            "reservationNumber='" + reservationNumber + '\'' +
            ", flight=" + (flight != null ? flight.getFlight().getFlightNumber() : "null") +
            ", status=" + status +
            ", passengers=" + seatMap.size() +
            '}';
    }

    public void confirmReservation() {
        System.out.println("Confirming reservation");
    }
}
