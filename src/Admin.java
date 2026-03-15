public class Admin extends Person{
    public Admin(String name, Address address, String email, String phone, Account account) {
        super(name, address, email, phone, account);
    }
    public boolean addAircraft (Aircraft aircraft) {
        return true;
    }
    public boolean addFlight (Flight flight) {
        return true;
    }
    public boolean blockUser (Account account) {
        account.setStatus(AccountStatus.BLOCKED);
        return true;
    }

}
