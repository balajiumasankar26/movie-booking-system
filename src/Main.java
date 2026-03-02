import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final MultiplexSystem system = MultiplexSystem.getInstance();
    private static User loggedInUser = null;
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("🎬 Welcome to the Movie Ticket Booking System! 🎬");

        while (true) {
            if (loggedInUser == null) {
                showLoginMenu();
            } else if (loggedInUser.getRole() == Role.CUSTOMER) {
                showCustomerMenu();
            } else if (loggedInUser.getRole() == Role.ADMIN) {
                showAdminMenu();
            }
        }
    }

    private static void showLoginMenu() {
        System.out.println("\n1. Login\n2. Create Customer Account\n3. Exit");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        if (choice == 1) {
            handleLogin();
        } else if (choice == 2) {
            handleCreateCustomer();
        } else {
            System.out.println("Thank you for using the system. Goodbye!");
            System.exit(0);
        }
    }

    private static void handleLogin() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        loggedInUser = system.authenticateUser(name, password);
        if (loggedInUser != null) {
            System.out.println("Login successful! Welcome " + loggedInUser.getName());
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    private static void handleCreateCustomer() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter a password: ");
        String password = scanner.nextLine();
        Customer newCustomer = new Customer(system.getUsers().size() + 1, name, password);
        system.addUser(newCustomer);
        System.out.println("Account created successfully! Please login.");
    }

    private static void showCustomerMenu() {
        System.out.println("\n--- Customer Menu [" + loggedInUser.getName() + "] ---");
        System.out.println("1. Search Movies & Book Ticket");
        System.out.println("2. View My Bookings");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1: handleMovieSearchAndBooking(); break;
            case 2: handleViewMyBookings(); break;
            case 3: loggedInUser = null; break;
            default: System.out.println("Invalid option.");
        }
    }

    private static void handleMovieSearchAndBooking() {
        System.out.print("Search for a movie by title, genre, or language: ");
        String query = scanner.nextLine();
        List<Movie> movies = system.searchMovies(query);

        if (movies.isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        System.out.println("Found movies:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i));
        }
        System.out.print("Select a movie (number): ");
        int movieChoice = Integer.parseInt(scanner.nextLine()) - 1;
        Movie selectedMovie = movies.get(movieChoice);

        List<Show> shows = system.getShowsForMovie(selectedMovie);
        if (shows.isEmpty()) {
            System.out.println("No shows available for this movie.");
            return;
        }

        System.out.println("Available shows:");
        for (int i = 0; i < shows.size(); i++) {
            Show show = shows.get(i);
            System.out.printf("%d. %s at %s - %s\n", (i+1), show.getMovie().getTitle(), show.getTheatre().getName(), show.getStartTime().format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm")));
        }
        System.out.print("Select a show (number): ");
        int showChoice = Integer.parseInt(scanner.nextLine()) - 1;
        Show selectedShow = shows.get(showChoice);

        selectedShow.displaySeats();
        System.out.print("Enter seats to book (e.g., A1,A2,B3): ");
        String[] seatIds = scanner.nextLine().split(",");

        List<Seat> seatsToBook = new ArrayList<>();
        // This loop remains as it is standard iteration
        for (String id : seatIds) {
            Seat seat = selectedShow.getSeats().get(id.trim().toUpperCase());
            if (seat != null && !seat.isBooked()) {
                seatsToBook.add(seat);
            } else {
                System.out.println("Seat " + id + " is invalid or already booked. Aborting.");
                return;
            }
        }

        Booking booking = system.createBooking((Customer) loggedInUser, selectedShow, seatsToBook);
        if (booking != null) {
            System.out.println("Booking successful!");
            booking.printBookingSummary();
        } else {
            System.out.println("Booking failed.");
        }
    }

    private static void handleViewMyBookings() {
        Customer customer = (Customer) loggedInUser;
        if (customer.getBookingHistory().isEmpty()) {
            System.out.println("You have no past bookings.");
        } else {
            // Changed from method reference to for-each loop
            for (Booking booking : customer.getBookingHistory()) {
                booking.printBookingSummary();
            }
        }
    }

    private static void showAdminMenu() {
        System.out.println("\n--- Admin Menu [" + loggedInUser.getName() + "] ---");
        System.out.println("1. View All Bookings");
        System.out.println("2. View Revenue Reports");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1: handleViewAllBookings(); break;
            case 2: handleRevenueReports(); break;
            case 3: loggedInUser = null; break;
            default: System.out.println("Invalid option.");
        }
    }

    private static void handleViewAllBookings() {
        System.out.println("\n--- All System Bookings ---");
        List<Booking> bookings = system.getBookings(); // Get the List
        if(bookings.isEmpty()) {
            System.out.println("No bookings in the system yet.");
            return;
        }
        // Iterate over the List, not Map values
        for (Booking booking : bookings) {
            booking.printBookingSummary();
        }
    }

    private static void handleRevenueReports() {
        System.out.println("\n--- Revenue Report ---");
        List<Booking> bookings = system.getBookings();

        // Calculate total revenue using a for-each loop
        double totalRevenue = 0;
        for (Booking booking : bookings) {
            totalRevenue += booking.getTotalFare();
        }
        System.out.printf("Total System Revenue: ₹%.2f\n", totalRevenue);

        // Calculate revenue per movie using for-each loops and a Map
        System.out.println("\nRevenue per Movie:");
        Map<Movie, Double> revenuePerMovie = new HashMap<>();
        for (Booking booking : bookings) {
            Movie movie = booking.getShow().getMovie();
            double currentRevenue = revenuePerMovie.getOrDefault(movie, 0.0);
            revenuePerMovie.put(movie, currentRevenue + booking.getTotalFare());
        }

        // Print the aggregated results
        for (Map.Entry<Movie, Double> entry : revenuePerMovie.entrySet()) {
            System.out.printf("- %s: ₹%.2f\n", entry.getKey().getTitle(), entry.getValue());
        }
    }
}