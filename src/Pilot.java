import java.util.List;

public class Pilot extends Person{
    public Pilot(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public List<FlightInstance> getFlights() {
        return null;
    }
}
