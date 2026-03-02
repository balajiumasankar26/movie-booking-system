import java.util.ArrayList;
import java.util.List;

class Customer extends User {
    private final List<Booking> bookingHistory;

    public Customer(int id, String name, String password) {
        super(id, name, password, Role.CUSTOMER);
        this.bookingHistory = new ArrayList<>();
    }

    public void addBooking(Booking booking) {
        bookingHistory.add(booking);
    }

    public List<Booking> getBookingHistory() {
        return bookingHistory;
    }
}
