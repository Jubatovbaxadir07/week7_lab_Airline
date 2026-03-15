import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Itinerary {
    private Airport startingAirport;
    private Airport finalAirport;
    private LocalDate creationDate;

    private List<FlightReservation> reservations;

    public Itinerary(Airport startingAirport, Airport finalAirport, LocalDate creationDate) {
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = creationDate;
        this.reservations = new ArrayList<>();
    }

    public Airport getStartingAirport() {
        return startingAirport;
    }

    public Airport getFinalAirport() {
        return finalAirport;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public List<FlightReservation> getReservations() {
        return reservations;
    }

    public void setStartingAirport(Airport startingAirport) {
        this.startingAirport = startingAirport;
    }

    public void setFinalAirport(Airport finalAirport) {
        this.finalAirport = finalAirport;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public void removeReservation(FlightReservation reservation) {
        reservations.remove(reservation);
    }

    public boolean makeReservation(FlightReservation reservation) {
        reservations.add(reservation);
        return true;
    }

    public boolean makePayment(Payment payment) {
        if (payment == null) {
            return false;
        }
        return payment.makeTransaction();
    }

    @Override
    public String toString() {
        return "Itinerary{" +
            ", startingAirport=" + startingAirport +
            ", finalAirport=" + finalAirport +
            ", creationDate=" + creationDate +
            ", reservations=" + reservations.size() +
            '}';
    }
}
