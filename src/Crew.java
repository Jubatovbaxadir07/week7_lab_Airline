import java.util.List;

public class Crew extends Person{
    public Crew(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public List<FlightInstance> getFlights() {
        return null;
    }
}
