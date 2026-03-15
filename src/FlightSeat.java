public class FlightSeat extends Seat {
    private double fare;
    private String reservationNumber;

    public FlightSeat(String seatNumber, SeatType type, SeatClass seatClass, double fare, String reservationNumber) {
        super(seatNumber, type, seatClass);
        this.fare = fare;
        this.reservationNumber = reservationNumber;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public void setReservationNumber(String reservationNumber) {
        this.reservationNumber = reservationNumber;
    }

    public String toString()
    {
        return "Flight seat: " +
            "seat Number: " + getSeatNumber() + " type: " + getType() + " seat Class: " +
            getSeatClass() + " fare: " + getFare() + " reservation number: " + getReservationNumber();
    }
}
