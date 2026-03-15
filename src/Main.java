import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Address tashkentAddress = new Address("13 Airport Street", "Tashkent", "Tashkent", "100167", "Uzbekistan");
        Address dubaiAddress = new Address("Dubai International Airport", "Dubai", "Dubai", "00000", "UAE");
        Address customerAddress = new Address("12 Amir Temur Street", "Tashkent", "Tashkent", "100000", "Uzbekistan");

        Airport tashkentAirport = new Airport("Tashkent International Airport", "TAS", tashkentAddress);
        Airport dubaiAirport = new Airport("Dubai International Airport", "DXB", dubaiAddress);

        Airline airline = new Airline("Uzbekistan Airways", "HY");

        Aircraft aircraft = new Aircraft("Dreamliner One", "Boeing 787", 2020);
        aircraft.addSeat(new Seat("1A", SeatType.REGULAR, SeatClass.BUSINESS));
        aircraft.addSeat(new Seat("1B", SeatType.REGULAR, SeatClass.BUSINESS));
        aircraft.addSeat(new Seat("12A", SeatType.REGULAR, SeatClass.ECONOMY));
        aircraft.addSeat(new Seat("12B", SeatType.EXTRA_LEG_ROOM, SeatClass.ECONOMY_PLUS));

        Flight flight = new Flight("HY101", tashkentAirport, dubaiAirport, 210);
        flight.addWeeklySchedules(new WeeklySchedule(1, LocalTime.of(10, 30)));
        flight.addCustomSchedules(new CustomSchedule(LocalDate.of(2026, 3, 20), LocalTime.of(11, 0)));

        FlightInstance instance = new FlightInstance(
            flight,
            LocalDateTime.of(2026, 3, 20, 11, 0),
            "B12",
            FlightStatus.SCHEDULED,
            aircraft
        );

        flight.addFlightInstance(instance);
        tashkentAirport.addFlight(flight);
        dubaiAirport.addFlight(flight);

        Account customerAccount = new Account(1, "pass123", AccountStatus.ACTIVE);
        Customer customer = new Customer(
            "Riyatulla",
            customerAddress,
            "riyatulla@example.com",
            "+998901234567",
            customerAccount,
            "FF12345"
        );

        Passenger passenger = new Passenger("Riyatulla", "AA1234567", new Date());

        FlightSeat bookedSeat = new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY, 320.0, "25AB" );

        FlightReservation reservation = new FlightReservation("RES-1001", instance);
        reservation.assignSeat(passenger, bookedSeat);
        reservation.confirmReservation();

        Itinerary itinerary = new Itinerary(
            new Airport("QATAR airline", "AD20", new Address("Mahro", "QATAr", "", "231111", "OAE")),
            new Airport("UZB airline", "AD20", new Address("Mahro", "TAshkent", "", "231111", "UZB")),
            LocalDate.of(2026, 3, 20)
        );
        itinerary.makeReservation(reservation);

        Payment payment = new CreditCardTransaction(
            501,
            320.0,
            PaymentStatus.PENDING,
            "8600-1234-5678-9999",
            "Riyatulla"
        );

        boolean paymentSuccess = itinerary.makePayment(payment);

        Notification notification;
        if (paymentSuccess) {
            notification = new EmailNotification(
                100, LocalDate.of(2026, 3, 20),
                "Your reservation " + reservation.getReservationNumber() + " has been confirmed.",
                customer.getEmail()
            );
        } else {
            notification = new SmsNotification(
                101, LocalDate.of(2026, 3, 20),
                "Payment failed for reservation " + reservation.getReservationNumber() + ".",
                customer.getPhone()
            );
        }

        notification.send();

        System.out.println("=== AIRLINE MANAGEMENT SYSTEM DEMO ===");
        System.out.println(airline);
        System.out.println(flight);
        System.out.println(instance);
        System.out.println(customer.getName() + " booked seat " + bookedSeat.getSeatNumber());
        System.out.println("Reservation status: " + reservation.getStatus());
        System.out.println("Payment status: " + payment.getStatus());
        System.out.println("Notification type: " + notification.getClass().getSimpleName());
        System.out.println("Itinerary: " + itinerary);
    }
}
