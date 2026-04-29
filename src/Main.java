import java.util.Scanner;
import java.util.Collections;

public class Main {
    
   
    static DatabaseObject database;
    
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        // Load all data at startup
        System.out.println("========== MOVIE BOOKING SYSTEM ==========");
        database = Database.load();
        
       
        boolean running = true;
        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Movie Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Show Management");
            System.out.println("4. Booking Management");
            System.out.println("5. View Statistics");
            System.out.println("6. Demo Features (Sort/Compare)");
            System.out.println("7. Save & Exit");
            System.out.print("Enter choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer
            
            switch (choice) {
                case 1:
                    movieMenu();
                    break;
                case 2:
                    customerMenu();
                    break;
                case 3:
                    showMenu();
                    break;
                case 4:
                    bookingMenu();
                    break;
                case 5:
                    viewStatistics();
                    break;
                case 6:
                    demoFeatures();
                    break;
                case 7:
                    saveAndExit();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    
    // ========== MOVIE MENU ==========
    static void movieMenu() {
        System.out.println("\n--- Movie Management ---");
        System.out.println("1. Add Movie");
        System.out.println("2. View All Movies");
        System.out.println("3. Search Movie by Title");
        System.out.println("4. Delete Movie");
        System.out.print("Choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: addMovie(); break;
            case 2: viewAllMovies(); break;
            case 3: searchMovie(); break;
            case 4: deleteMovie(); break;
        }
    }
    
    static void addMovie() {
        System.out.println("\n--- Add Movie ---");
        System.out.println("Select Movie Type:");
        System.out.println("1. Action Movie");
        System.out.println("2. Comedy Movie");
        System.out.println("3. Horror Movie");
        System.out.print("Choice: ");
        int type = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter Movie ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        
        for (Movie m : database.movies) {
            if (m.getMovieId() == id) {
                System.out.println("❌ Error: Movie ID already exists!");
                return;
            }
        }
        
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine();
        
        System.out.print("Enter Duration (minutes): ");
        int duration = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter Language: ");
        String language = scanner.nextLine();
        
        System.out.print("Enter Rating (0-10): ");
        double rating = scanner.nextDouble();
        scanner.nextLine();
        
        Movie movie = null;
        
        if (type == 1) {
            System.out.print("Enter Action Type (e.g., Superhero, Spy): ");
            String actionType = scanner.nextLine();
            movie = new ActionMovie(id, title, genre, duration, language, rating, actionType);
        } else if (type == 2) {
            System.out.print("Enter Comedy Style (e.g., Slapstick, Dark Comedy): ");
            String comedyStyle = scanner.nextLine();
            movie = new ComedyMovie(id, title, genre, duration, language, rating, comedyStyle);
        } else if (type == 3) {
            System.out.print("Enter Scare Level (1-10): ");
            int scareLevel = scanner.nextInt();
            movie = new HorrorMovie(id, title, genre, duration, language, rating, scareLevel);
        }
        
        if (movie != null) {
            database.movies.add(movie);
            System.out.println("✓ Movie added successfully!");
        }
    }
    
    static void viewAllMovies() {
        System.out.println("\n--- All Movies ---");
        if (database.movies.isEmpty()) {
            System.out.println("No movies found!");
            return;
        }
        
        for (Movie movie : database.movies) {
            System.out.println("\n" + movie);
            System.out.println("---");
        }
    }
    
    static void searchMovie() {
        System.out.print("Enter movie title to search: ");
        String searchTitle = scanner.nextLine();
        
        boolean found = false;
        System.out.println("\n--- Search Results ---");
        for (Movie movie : database.movies) {
            if (movie.getTitle().toLowerCase().contains(searchTitle.toLowerCase())) {
                System.out.println(movie);
                System.out.println("---");
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No movies found with that title!");
        }
    }
    
    static void deleteMovie() {
        System.out.print("Enter Movie ID to delete: ");
        int id = scanner.nextInt();
        
        boolean removed = database.movies.removeIf(movie -> movie.getMovieId() == id);
        
        if (removed) {
            System.out.println("✓ Movie deleted successfully!");
        } else {
            System.out.println("Movie not found!");
        }
    }
    
    // ========== CUSTOMER MENU ==========
    static void customerMenu() {
        System.out.println("\n--- Customer Management ---");
        System.out.println("1. Add Customer");
        System.out.println("2. View All Customers");
        System.out.println("3. Delete Customer");
        System.out.print("Choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: addCustomer(); break;
            case 2: viewAllCustomers(); break;
            case 3: deleteCustomer(); break;
        }
    }
    
    static void addCustomer() {
        System.out.println("\n--- Add Customer ---");
        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        // Check if ID already exists
        for (Customer c : database.customers) {
            if (c.getCustomerId() == id) {
                System.out.println("❌ Error: Customer ID already exists!");
                return;
            }
        }
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        Customer customer = new Customer(id, name, email, phone);
        database.customers.add(customer);
        System.out.println("✓ Customer added successfully!");
    }
    
    static void viewAllCustomers() {
        System.out.println("\n--- All Customers ---");
        if (database.customers.isEmpty()) {
            System.out.println("No customers found!");
            return;
        }
        
        for (Customer customer : database.customers) {
            System.out.println(customer);
        }
    }
    
    static void deleteCustomer() {
        System.out.print("Enter Customer ID to delete: ");
        int id = scanner.nextInt();
        
        boolean removed = database.customers.removeIf(customer -> customer.getCustomerId() == id);
        
        if (removed) {
            System.out.println("✓ Customer deleted successfully!");
        } else {
            System.out.println("Customer not found!");
        }
    }
    
    // ========== SHOW MENU ==========
    static void showMenu() {
        System.out.println("\n--- Show Management ---");
        System.out.println("1. Add Show");
        System.out.println("2. View All Shows");
        System.out.println("3. Delete Show");
        System.out.print("Choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: addShow(); break;
            case 2: viewAllShows(); break;
            case 3: deleteShow(); break;
        }
    }
    
    static void addShow() {
        System.out.println("\n--- Add Show ---");
        
        if (database.movies.isEmpty()) {
            System.out.println("Please add movies first!");
            return;
        }
       
        System.out.println("Available Movies:");
        for (int i = 0; i < database.movies.size(); i++) {
            System.out.println((i + 1) + ". " + database.movies.get(i).getTitle());
        }
        
        System.out.print("Select movie number: ");
        int movieIndex = scanner.nextInt() - 1;//calculated according to arraylist index which start from zero
        scanner.nextLine();
        
        if (movieIndex < 0 || movieIndex >= database.movies.size()) {
            System.out.println("Invalid selection!");
            return;
        }
        
        Movie selectedMovie = database.movies.get(movieIndex);
        
        System.out.print("Enter Show ID: ");
        int showId = scanner.nextInt();
        scanner.nextLine();
        
        // Check if ID already exists
        for (Show s : database.shows) {
            if (s.getShowId() == showId) {
                System.out.println("❌ Error: Show ID already exists!");
                return;
            }
        }
        
        System.out.print("Enter Show Time (e.g., 3:00 PM): ");
        String showTime = scanner.nextLine();
        
        System.out.print("Enter Show Date (e.g., 15-12-2024): ");
        String showDate = scanner.nextLine();
        
        System.out.print("Enter Available Seats: ");
        int availableSeats = scanner.nextInt();
        
        Show show = new Show(showId, selectedMovie, showTime, showDate, availableSeats);
        database.shows.add(show);
        System.out.println("✓ Show added successfully!");
    }
    
    static void viewAllShows() {
        System.out.println("\n--- All Shows ---");
        if (database.shows.isEmpty()) {
            System.out.println("No shows found!");
            return;
        }
        
        for (Show show : database.shows) {
            System.out.println("\n" + show);
            System.out.println("---");
        }
    }
    
    static void deleteShow() {
        System.out.print("Enter Show ID to delete: ");
        int id = scanner.nextInt();
        
        boolean removed = database.shows.removeIf(show -> show.getShowId() == id);
        
        if (removed) {
            System.out.println("✓ Show deleted successfully!");
        } else {
            System.out.println("Show not found!");
        }
    }
    
    // ========== BOOKING MENU ==========
    static void bookingMenu() {
        System.out.println("\n--- Booking Management ---");
        System.out.println("1. Create Booking");
        System.out.println("2. View All Bookings");
        System.out.println("3. Cancel Booking");
        System.out.print("Choice: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1: createBooking(); break;
            case 2: viewAllBookings(); break;
            case 3: cancelBooking(); break;
        }
    }
    
    static void createBooking() {
        System.out.println("\n--- Create Booking ---");
        
        if (database.customers.isEmpty()) {
            System.out.println("Please add customers first!");
            return;
        }
        
        if (database.shows.isEmpty()) {
            System.out.println("Please add shows first!");
            return;
        }
        
        // Select customer
        System.out.println("Select Customer:");
        for (int i = 0; i < database.customers.size(); i++) {
            System.out.println((i + 1) + ". " + database.customers.get(i).getName());
        }
        System.out.print("Choice: ");
        int custIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (custIndex < 0 || custIndex >= database.customers.size()) {
            System.out.println("Invalid selection!");
            return;
        }
        
        Customer selectedCustomer = database.customers.get(custIndex);
        
        // Select show
        System.out.println("\nSelect Show:");
        for (int i = 0; i < database.shows.size(); i++) {
            Show show = database.shows.get(i);
            System.out.println((i + 1) + ". " + show.getMovie().getTitle() + 
                             " at " + show.getShowTime() + " on " + show.getShowDate());
        }
        System.out.print("Choice: ");
        int showIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        
        if (showIndex < 0 || showIndex >= database.shows.size()) {
            System.out.println("Invalid selection!");
            return;
        }
        
        Show selectedShow = database.shows.get(showIndex);
        
        System.out.print("\nEnter Booking ID: ");
        int bookingId = scanner.nextInt();
        scanner.nextLine();
        
        // Check if ID already exists
        for (Booking b : database.bookings) {
            if (b.getBookingId() == bookingId) {
                System.out.println("❌ Error: Booking ID already exists!");
                return;
            }
        }
        
        System.out.print("Enter Booking Date: ");
        String bookingDate = scanner.nextLine();
        
        Booking booking = new Booking(bookingId, selectedCustomer, selectedShow, bookingDate);
        
        // Add seats
        System.out.print("\nHow many seats to book? ");
        int numSeats = scanner.nextInt();
        scanner.nextLine();
        
        if (numSeats > selectedShow.getAvailableSeats()) {
            System.out.println("Not enough seats available!");
            return;
        }
        
        for (int i = 0; i < numSeats; i++) {
            System.out.println("\n--- Seat " + (i + 1) + " ---");
            System.out.println("1. Regular Seat (Rs. 300)");
            System.out.println("2. Premium Seat (Rs. 500)");
            System.out.println("3. VIP Seat (Rs. 800+)");
            System.out.print("Choose seat type: ");
            int seatType = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter seat number (e.g., A1): ");
            String seatNum = scanner.nextLine();
            
            Seat seat = null;
            if (seatType == 1) {
                seat = new RegularSeat(i + 1, seatNum);
            } else if (seatType == 2) {
                seat = new PremiumSeat(i + 1, seatNum);
            } else if (seatType == 3) {
                seat = new VIPSeat(i + 1, seatNum);
            }
            
            if (seat != null) {
                booking.addSeat(seat);
                database.seats.add(seat);
            }
        }
        
        // Update show seats
        selectedShow.bookSeats(numSeats);
        
        database.bookings.add(booking);
        selectedCustomer.addBooking(bookingId);
        
        System.out.println("\n✓ Booking created successfully!");
        System.out.println("Total Amount: Rs. " + booking.getTotalAmount());
    }
    
    static void viewAllBookings() {
        System.out.println("\n--- All Bookings ---");
        if (database.bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }
        
        for (Booking booking : database.bookings) {
            System.out.println("\n" + booking);
            System.out.println("---");
        }
    }
    
    static void cancelBooking() {
        System.out.print("Enter Booking ID to cancel: ");
        int id = scanner.nextInt();
        
        boolean removed = database.bookings.removeIf(booking -> booking.getBookingId() == id);
        
        if (removed) {
            System.out.println("✓ Booking cancelled successfully!");
        } else {
            System.out.println("Booking not found!");
        }
    }
    
 // ========== VIEW STATISTICS ==========
    static void viewStatistics() {
        System.out.println("\n========== SYSTEM STATISTICS ==========");
        System.out.println("Total Movies: " + database.movies.size());
        System.out.println("Total Customers: " + database.customers.size());
        System.out.println("Total Shows: " + database.shows.size());
        System.out.println("Total Bookings: " + database.bookings.size());
        
        
        int totalSeatsBooked = 0;
        // Iterate through every individual booking object
        for (Booking booking : database.bookings) {
            // Add the number of seats stored *inside* that specific booking object
            totalSeatsBooked += booking.getNumberOfSeats(); 
        }
        System.out.println("Total Seats Booked: " + totalSeatsBooked);
        
        
        double totalRevenue = 0;
        for (Booking booking : database.bookings) {
            totalRevenue += booking.getTotalAmount();
        }
        System.out.println("Total Revenue: Rs. " + totalRevenue);
        System.out.println("======================================");
    }
    
    // ========== DEMO FEATURES ==========
    static void demoFeatures() {
        System.out.println("\n--- Demo: Comparable, Comparator---");
        
        // 1. Comparable demo (Booking)
        if (!database.bookings.isEmpty()) {
            System.out.println("\n1. Sorting Bookings by ID (Comparable):");
            Collections.sort(database.bookings);
            System.out.println("✓ Bookings sorted by ID!");
            for (Booking b : database.bookings) {
                System.out.println("Booking ID: " + b.getBookingId() + 
                                 " | Customer: " + b.getCustomer().getName());
            }
        } else {
            System.out.println("\n1. No bookings to sort!");
        }
        
        // 2. Comparator demo (Movie)
        if (!database.movies.isEmpty()) {
            System.out.println("\n2. Sorting Movies by Title (Comparator):");
            Collections.sort(database.movies, new MovieTitleComparator());
            System.out.println("✓ Movies sorted by title!");
            for (Movie m : database.movies) {
                System.out.println("Title: " + m.getTitle());
            }
        } else {
            System.out.println("\n2. No movies to sort!");
        }
        

        
        // 4. String methods demo
        if (!database.movies.isEmpty()) {
            System.out.println("\n4. String Methods Demo:");
            Movie movie = database.movies.get(0);
            System.out.println("Original Title: " + movie.getTitle());
            System.out.println("Uppercase Title: " + movie.getTitleUpperCase());
            System.out.println("Title Length: " + movie.getTitle().length());
            System.out.println("Contains 'a': " + movie.getTitle().toLowerCase().contains("a"));
        }
    }
    
    // ========== SAVE AND EXIT ==========
    static void saveAndExit() {
        System.out.println("\n========== SAVING DATA ==========");
        Database.save(database);
        System.out.println("Thank you for using Movie Booking System!");
        System.out.println("Goodbye!");
    }
}