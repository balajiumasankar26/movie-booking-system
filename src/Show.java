import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

class Show {
    private final int id;
    private final Movie movie;
    private final Theatre theatre;
    private final LocalDateTime startTime;
    private final Map<String, Seat> seats;
    private double pricePerSeat = 250.00;

    public Show(int id, Movie movie, Theatre theatre, LocalDateTime startTime, Screen screen) {
        this.id = id;
        this.movie = movie;
        this.theatre = theatre;
        this.startTime = startTime;
        this.seats = new HashMap<>();
        initializeSeats(screen);
    }

    private void initializeSeats(Screen screen) {
        for (char row = 'A'; row < 'A' + screen.getRows(); row++) {
            for (int col = 1; col <= screen.getCols(); col++) {
                String seatId = "" + row + col;
                seats.put(seatId, new Seat(seatId));
            }
        }
    }

    public void displaySeats() {
        System.out.println("\n--- SCREEN --- ('X' indicates booked)");
        Screen screen = theatre.getScreenForShow(this);
        for (char row = 'A'; row < 'A' + screen.getRows(); row++) {
            for (int col = 1; col <= screen.getCols(); col++) {
                System.out.print(seats.get("" + row + col) + " ");
            }
            System.out.println();
        }
        System.out.println("--------------\n");
    }

    public int getId() { return id; }
    public Movie getMovie() { return movie; }
    public Map<String, Seat> getSeats() { return seats; }
    public LocalDateTime getStartTime() { return startTime; }
    public Theatre getTheatre() { return theatre; }
    public double getPricePerSeat() { return pricePerSeat; }
}
