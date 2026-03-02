import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
class MultiplexSystem {
    private static MultiplexSystem instance;
    private final List<User> users;
    private final List<Movie> movies;
    private final List<Theatre> theatres;
    private final List<Booking> bookings;
    private int userIdCounter = 0;
    private int movieIdCounter = 0;
    private int theatreIdCounter = 0;
    private int showIdCounter = 0;
    private int bookingIdCounter = 0;
    private MultiplexSystem() {
        users = new ArrayList<>();
        movies = new ArrayList<>();
        theatres = new ArrayList<>();
        bookings = new ArrayList<>();
        initializeWithDummyData();
    }
    public static synchronized MultiplexSystem getInstance() {
        if (instance == null) {
            instance = new MultiplexSystem();
        }
        return instance;
    }
    private void initializeWithDummyData() {
        addUser(new Admin(++userIdCounter, "admin", "admin123"));
        addUser(new Customer(++userIdCounter, "Alice", "pass"));
        addUser(new Customer(++userIdCounter, "Bob", "pass"));

        addMovie(new Movie(++movieIdCounter, "Inception", 148, "Sci-Fi", "English"));
        addMovie(new Movie(++movieIdCounter, "Jawan", 169, "Action", "Hindi"));

        Theatre pvr = new Theatre(++theatreIdCounter, "PVR Forum Mall", "Koramangala");
        pvr.addScreen(new Screen(1, 8, 12));
        addTheatre(pvr);

        Optional<Movie> inception = findMovieById(1);
        Optional<Movie> jawan = findMovieById(2);

        if (inception.isPresent() && jawan.isPresent()) {
            addShow(new Show(++showIdCounter, inception.get(), pvr, LocalDateTime.now().plusHours(2), pvr.getScreenForShow(null)));
            addShow(new Show(++showIdCounter, jawan.get(), pvr, LocalDateTime.now().plusHours(3), pvr.getScreenForShow(null)));
        }
    }
    public Optional<Movie> findMovieById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return Optional.of(movie);
            }
        }
        return Optional.empty();
    }
    public void addUser(User user) {
        users.add(user);
    }
    public User authenticateUser(String name, String password) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    public void addMovie(Movie movie) {
        movies.add(movie);
    }
    public List<Movie> searchMovies(String query) {
        List<Movie> foundMovies = new ArrayList<>();
        String lowerCaseQuery = query.toLowerCase();
        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase().contains(lowerCaseQuery) ||
                    movie.getGenre().toLowerCase().contains(lowerCaseQuery) ||
                    movie.getLanguage().toLowerCase().contains(lowerCaseQuery)) {
                foundMovies.add(movie);
            }
        }
        return foundMovies;
    }

    public void addTheatre(Theatre theatre) {
        theatres.add(theatre);
    }

    public void addShow(Show show) {
        show.getTheatre().addShow(show);
    }

    // --- Show search using nested for-each loops ---
    public List<Show> getShowsForMovie(Movie movie) {
        List<Show> movieShows = new ArrayList<>();
        for (Theatre theatre : theatres) {
            for (Show show : theatre.getShows()) {
                if (show.getMovie().equals(movie)) {
                    movieShows.add(show);
                }
            }
        }
        return movieShows;
    }


    public Booking createBooking(Customer customer, Show show, List<Seat> seats) {
        if (seats.isEmpty()) return null;
        Booking booking = new Booking(++bookingIdCounter, customer, show, seats);

        Payment payment = new Payment(booking.getId(), booking.getTotalFare());
        payment.processPayment();
        booking.setPayment(payment);

        for (Seat seat : seats) {
            seat.book();
        }

        bookings.add(booking);
        customer.addBooking(booking);

        return booking;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}