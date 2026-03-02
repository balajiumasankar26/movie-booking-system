import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

class Booking {
    private final int id;
    private final Customer customer;
    private final Show show;
    private final List<Seat> bookedSeats;
    private final double totalFare;
    private Payment payment;

    public Booking(int id, Customer customer, Show show, List<Seat> bookedSeats) {
        this.id = id;
        this.customer = customer;
        this.show = show;
        this.bookedSeats = bookedSeats;
        this.totalFare = show.getPricePerSeat() * bookedSeats.size();
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public int getId() { return id; }
    public double getTotalFare() { return totalFare; }
    public Show getShow() { return show; }

    public void printBookingSummary() {
        System.out.println("--- Booking Summary ---");
        System.out.println("Booking ID: " + id);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Movie: " + show.getMovie().getTitle());
        System.out.println("Theatre: " + show.getTheatre().getName());
        System.out.println("Show Time: " + show.getStartTime().format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")));
        String seatsStr = bookedSeats.stream().map(Seat::getId).collect(Collectors.joining(", "));
        System.out.println("Seats: " + seatsStr);
        System.out.println("Total Fare: ₹" + totalFare);
        System.out.println("Payment Status: " + (payment != null ? payment.getStatus() : "PENDING"));
        System.out.println("-----------------------");
    }
}
