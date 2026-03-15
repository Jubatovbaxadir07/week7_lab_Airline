import java.util.List;
import java.util.ArrayList;

public class Airport {

    private String name;
    private String code;
    private Address address;
    private List<Flight> flights;

    public Airport(String name, String code, Address address) {
        this.name = name;
        this.code = code;
        this.address = address;
        this.flights = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Address getAddress() {
        return address;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}
