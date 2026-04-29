import java.awt.EventQueue;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.time.LocalDate;



public class CinemaBookingGUI {

    private JFrame frame;
    // Text fields for input
    private JTextField movieTitleField, movieGenreField, movieDurationField, movieLangField, movieRatingField;
    private JTextField showDateField, showTimeField, showSeatsField;
    private JTextField customerNameField, customerEmailField, customerPhoneField;
    private JTextField bookingSeatsField;

    // Dropdown menus
    private JComboBox<String> movieComboBox, showComboBox, customerComboBox, seatTypeComboBox, movieTypeComboBox;
    
    // --- Database Object ---
    private DatabaseObject database;
    
    // Convenient references to the database lists
    private ArrayList<Movie> movies;
    private ArrayList<Show> shows;
    private ArrayList<Customer> customers;
    private ArrayList<Booking> bookings;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CinemaBookingGUI window = new CinemaBookingGUI();
                window.frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CinemaBookingGUI() {
   
        this.database = Database.load(); 
        

        this.movies = database.movies;
        this.shows = database.shows;
        this.customers = database.customers;
        this.bookings = database.bookings;
        
        initialize();
        loadInitialDataToComboBoxes(); 
    }
   
    private void loadInitialDataToComboBoxes() {
       
        movieComboBox.removeAllItems();
        customerComboBox.removeAllItems();
        showComboBox.removeAllItems();

        // Populate Movie ComboBox
        for (Movie movie : movies) {
            movieComboBox.addItem(movie.getTitle());
        }
        
        // Populate Customer ComboBox
        for (Customer customer : customers) {
            customerComboBox.addItem(customer.getName());
        }
        
        // Populate Show ComboBox (using full description)
        for (Show show : shows) {
             showComboBox.addItem(show.getMovie().getTitle() + " | " + show.getShowDate() + " | " + show.getShowTime());
        }
    }


    private void initialize() {
        frame = new JFrame("Cinema Booking System");
        frame.setBounds(100, 100, 850, 650);
        
        // --- Add WindowListener for saving data on close ---
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                Database.save(database); // Save all data before closing
                JOptionPane.showMessageDialog(frame, "Data saved and application exiting.");
                frame.dispose();
                System.exit(0);
            }
        });
        
        frame.getContentPane().setLayout(null); 

        int y = 10; // Starting Y position

        // =====================================================================
        // ----- Movie Section -----
        // =====================================================================
        JLabel lblMovie = new JLabel("--- Add/Delete Movie ---");
        lblMovie.setBounds(20, y, 200, 20);
        frame.getContentPane().add(lblMovie);
        y += 30;

        // Title
        JLabel lblTitle = new JLabel("Title:"); lblTitle.setBounds(20, y, 90, 26); frame.getContentPane().add(lblTitle);
        movieTitleField = new JTextField(); movieTitleField.setBounds(120, y, 120, 26); frame.getContentPane().add(movieTitleField);
        y += 30;
        
        // Genre
        JLabel lblGenre = new JLabel("Genre:"); lblGenre.setBounds(20, y, 90, 26); frame.getContentPane().add(lblGenre);
        movieGenreField = new JTextField(); movieGenreField.setBounds(120, y, 120, 26); frame.getContentPane().add(movieGenreField);
        y += 30;

        // Duration
        JLabel lblDuration = new JLabel("Duration (min):"); lblDuration.setBounds(20, y, 90, 26); frame.getContentPane().add(lblDuration);
        movieDurationField = new JTextField(); movieDurationField.setBounds(120, y, 120, 26); frame.getContentPane().add(movieDurationField);
        y += 30;
        
        // Language
        JLabel lblLang = new JLabel("Language:"); lblLang.setBounds(20, y, 90, 26); frame.getContentPane().add(lblLang);
        movieLangField = new JTextField(); movieLangField.setBounds(120, y, 120, 26); frame.getContentPane().add(movieLangField);
        y += 30;
        
        // Rating
        JLabel lblRating = new JLabel("Rating (0-10):"); lblRating.setBounds(20, y, 90, 26); frame.getContentPane().add(lblRating);
        movieRatingField = new JTextField(); movieRatingField.setBounds(120, y, 120, 26); frame.getContentPane().add(movieRatingField);
        y += 30;
        
        // Movie Type (for subclass creation)
        JLabel lblMovieType = new JLabel("Type:"); lblMovieType.setBounds(20, y, 90, 26); frame.getContentPane().add(lblMovieType);
        movieTypeComboBox = new JComboBox<>(new String[]{"Action", "Comedy", "Horror"}); 
        movieTypeComboBox.setBounds(120, y, 120, 26); frame.getContentPane().add(movieTypeComboBox);
        y += 35;


        JButton btnAddMovie = new JButton("Add Movie");
        btnAddMovie.setBounds(120, y, 120, 26);
        frame.getContentPane().add(btnAddMovie);
        
        // --- NEW: DELETE MOVIE BUTTON ---
        JButton btnDeleteMovie = new JButton("Delete Movie");
        btnDeleteMovie.setBounds(250, y, 120, 26); // Placed next to Add Movie
        frame.getContentPane().add(btnDeleteMovie);
        // --- END NEW ---

        // Movie ComboBox for selection
        movieComboBox = new JComboBox<>();
        movieComboBox.setBounds(260, 40, 200, 26); frame.getContentPane().add(movieComboBox);
        JLabel lblSelectMovie = new JLabel("Select Movie:");
        lblSelectMovie.setBounds(260, 10, 200, 20); frame.getContentPane().add(lblSelectMovie);


        // Add Movie Action Listener (handles subclasses now)
        btnAddMovie.addActionListener(e -> {
            try {
                String title = movieTitleField.getText();
                String genre = movieGenreField.getText();
                int duration = Integer.parseInt(movieDurationField.getText());
                String lang = movieLangField.getText();
                double rating = Double.parseDouble(movieRatingField.getText());
                String type = movieTypeComboBox.getSelectedItem().toString();
                
                Movie movie = null;
                int newId = movies.size() + 1;

                // --- Polymorphism in action: create the correct subclass ---
                if (type.equals("Action")) {
                    String actionType = JOptionPane.showInputDialog(frame, "Enter Action Type (e.g., Spy):");
                    movie = new ActionMovie(newId, title, genre, duration, lang, rating, actionType);
                } else if (type.equals("Comedy")) {
                    String comedyStyle = JOptionPane.showInputDialog(frame, "Enter Comedy Style (e.g., Slapstick):");
                    movie = new ComedyMovie(newId, title, genre, duration, lang, rating, comedyStyle);
                } else if (type.equals("Horror")) {
                    String scareLevelStr = JOptionPane.showInputDialog(frame, "Enter Scare Level (1-10):");
                    int scareLevel = Integer.parseInt(scareLevelStr);
                    movie = new HorrorMovie(newId, title, genre, duration, lang, rating, scareLevel);
                }

                if (movie != null) {
                    movies.add(movie); // Added to the database list
                    movieComboBox.addItem(title);
                    JOptionPane.showMessageDialog(frame, "Movie added: " + movie.getTitle());
                    // Clear fields
                    movieTitleField.setText(""); movieGenreField.setText(""); movieDurationField.setText("");
                    movieLangField.setText(""); movieRatingField.setText("");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter valid numbers for Duration, Rating, and type-specific fields.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "An error occurred: " + ex.getMessage());
            }
        });
        
        // --- NEW: DELETE MOVIE Action Listener ---
        btnDeleteMovie.addActionListener(e -> {
            int selectedIndex = movieComboBox.getSelectedIndex();
        
            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a movie to delete.");
                return;
            }

            String movieTitle = movieComboBox.getSelectedItem().toString();
            int confirm = JOptionPane.showConfirmDialog(frame, 
                "Are you sure you want to delete the movie: " + movieTitle + "?\n(Associated shows will still exist.)", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                movies.remove(selectedIndex);
                movieComboBox.removeItemAt(selectedIndex);

                JOptionPane.showMessageDialog(frame, "Movie '" + movieTitle + "' deleted successfully.");
            }
        });
        // --- END NEW ---


        // =====================================================================
        // ----- Show Section (starts below Movie section) -----
        // =====================================================================
        y = 350; // Reset Y position for the next section

        JLabel lblShow = new JLabel("--- Add/Delete Show ---");
        lblShow.setBounds(20, y, 150, 20); frame.getContentPane().add(lblShow);
        y += 30;

        // Date
        JLabel lblShowDate = new JLabel("Date (YYYY-MM-DD):"); lblShowDate.setBounds(20, y, 100, 26); frame.getContentPane().add(lblShowDate);
        showDateField = new JTextField(LocalDate.now().toString()); showDateField.setBounds(120, y, 120, 26); frame.getContentPane().add(showDateField);
        y += 30;
        
        // Time
        JLabel lblShowTime = new JLabel("Time (HH:MM):"); lblShowTime.setBounds(20, y, 100, 26); frame.getContentPane().add(lblShowTime);
        showTimeField = new JTextField("19:00"); showTimeField.setBounds(120, y, 120, 26); frame.getContentPane().add(showTimeField);
        y += 30;
        
        // Total Seats
        JLabel lblTotalSeats = new JLabel("Total Seats:"); lblTotalSeats.setBounds(20, y, 100, 26); frame.getContentPane().add(lblTotalSeats);
        showSeatsField = new JTextField("100"); showSeatsField.setBounds(120, y, 120, 26); frame.getContentPane().add(showSeatsField);
        y += 35;

        JButton btnAddShow = new JButton("Add Show");
        btnAddShow.setBounds(120, y, 120, 26);
        frame.getContentPane().add(btnAddShow);
        
        // Show ComboBox for selection
        showComboBox = new JComboBox<>();
        showComboBox.setBounds(260, 380, 300, 26); frame.getContentPane().add(showComboBox);
        JLabel lblSelectShow = new JLabel("Select Show:");
        lblSelectShow.setBounds(260, 350, 200, 20); frame.getContentPane().add(lblSelectShow);
        
        // --- NEW: DELETE SHOW BUTTON ---
        JButton btnDeleteShow = new JButton("Delete Show");
        btnDeleteShow.setBounds(260, 415, 120, 26); // Placed near Show ComboBox
        frame.getContentPane().add(btnDeleteShow);
        // --- END NEW ---


        btnAddShow.addActionListener(e -> {
            int selectedIndex = movieComboBox.getSelectedIndex();
            
            // 1. Check if a Movie is selected
            if(selectedIndex == -1) { 
                JOptionPane.showMessageDialog(frame,"ERROR: Select a movie first from the 'Select Movie' dropdown!"); 
                return; 
            }
            
            try {
                // 2. Retrieve data and validate input
                Movie movie = movies.get(selectedIndex);
                String date = showDateField.getText().trim();
                String time = showTimeField.getText().trim();
                int seats = Integer.parseInt(showSeatsField.getText().trim());

                if (date.isEmpty() || time.isEmpty() || seats <= 0) {
                    JOptionPane.showMessageDialog(frame, "ERROR: Please fill in valid Date, Time, and Seats (must be > 0).");
                    return;
                }
                
                // 3. Create and add Show
                Show show = new Show(shows.size()+1, movie, time, date, seats);
                shows.add(show); // Added to the database list
                
                // 4. Update the dropdown menu
                String showDisplay = movie.getTitle() + " | " + date + " | " + time;
                showComboBox.addItem(showDisplay);
                
                JOptionPane.showMessageDialog(frame,"Show added successfully: " + showDisplay);
                
                // Optional: Clear fields
                showDateField.setText(LocalDate.now().toString());
                showTimeField.setText("19:00");
                showSeatsField.setText("100");
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "ERROR: Please enter a valid whole number for Total Seats.");
            } catch (IndexOutOfBoundsException ex) {
                JOptionPane.showMessageDialog(frame, "ERROR: Movie list is out of sync. Please restart the application.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "An unexpected error occurred while adding the show: " + ex.getMessage());
            }
        });
        
        // --- NEW: DELETE SHOW Action Listener ---
        btnDeleteShow.addActionListener(e -> {
            int selectedIndex = showComboBox.getSelectedIndex();

            if (selectedIndex == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a show to delete.");
                return;
            }

            String showDetails = showComboBox.getSelectedItem().toString();
            int confirm = JOptionPane.showConfirmDialog(frame, 
                "Are you sure you want to delete the show: " + showDetails + "?", 
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                shows.remove(selectedIndex);
                showComboBox.removeItemAt(selectedIndex);

                JOptionPane.showMessageDialog(frame, "Show deleted successfully.");
            }
        });
        // --- END NEW ---


        // =====================================================================
        // ----- Customer Section (aligned to the right of the Movie/Show section) -----
        // =====================================================================
     // =====================================================================
     // ----- Customer Section (aligned to the right of the Movie/Show section) -----
     // =====================================================================
             y = 10; // Reset Y position

             JLabel lblCustomer = new JLabel("--- Add/Delete/View Customer ---"); // Updated label
             lblCustomer.setBounds(580, y, 200, 20); // Adjusted width
             frame.getContentPane().add(lblCustomer);
             y += 30;

             // Name
             JLabel lblCustName = new JLabel("Name:"); lblCustName.setBounds(550, y, 90, 26); frame.getContentPane().add(lblCustName);
             customerNameField = new JTextField(); customerNameField.setBounds(650, y, 120, 26); frame.getContentPane().add(customerNameField);
             y += 30;
             
             // Email
             JLabel lblCustEmail = new JLabel("Email:"); lblCustEmail.setBounds(550, y, 90, 26); frame.getContentPane().add(lblCustEmail);
             customerEmailField = new JTextField(); customerEmailField.setBounds(650, y, 120, 26); frame.getContentPane().add(customerEmailField);
             y += 30;
             
             // Phone
             JLabel lblCustPhone = new JLabel("Phone:"); lblCustPhone.setBounds(550, y, 90, 26); frame.getContentPane().add(lblCustPhone);
             customerPhoneField = new JTextField(); customerPhoneField.setBounds(650, y, 120, 26); frame.getContentPane().add(customerPhoneField);
             y += 35;

             JButton btnAddCustomer = new JButton("Add Customer");
             btnAddCustomer.setBounds(650, y, 120, 26);
             frame.getContentPane().add(btnAddCustomer);
             
             // --- EXISTING: DELETE CUSTOMER BUTTON ---
             JButton btnDeleteCustomer = new JButton("Delete Customer");
             btnDeleteCustomer.setBounds(550, y, 120, 26); // Placed next to Add Customer
             frame.getContentPane().add(btnDeleteCustomer);
             // --- END EXISTING ---
             
             y += 35; // Advance y after buttons

             // Customer ComboBox for selection
             customerComboBox = new JComboBox<>();
             customerComboBox.setBounds(550, 220, 220, 26); frame.getContentPane().add(customerComboBox);
             JLabel lblSelectCustomer = new JLabel("Select Customer:");
             lblSelectCustomer.setBounds(550, 190, 200, 20); frame.getContentPane().add(lblSelectCustomer);
             
             // --- NEW BUTTON: View History ---
             JButton btnViewHistory = new JButton("View History");
             btnViewHistory.setBounds(780, 220, 100, 26); // Placed right next to the customerComboBox
             frame.getContentPane().add(btnViewHistory);
             // --- END NEW ---

             btnAddCustomer.addActionListener(e -> {
                 String name = customerNameField.getText();
                 String email = customerEmailField.getText();
                 String phone = customerPhoneField.getText();
                 
                 Customer c = new Customer(customers.size()+1, name, email, phone);
                 customers.add(c); // Added to the database list
                 customerComboBox.addItem(name);
                 JOptionPane.showMessageDialog(frame,"Customer added!");
                 // Clear fields
                 customerNameField.setText(""); customerEmailField.setText(""); customerPhoneField.setText("");
             });
             
             // --- EXISTING: DELETE CUSTOMER Action Listener ---
             btnDeleteCustomer.addActionListener(e -> {
                 int selectedIndex = customerComboBox.getSelectedIndex();
             
                 if (selectedIndex == -1) {
                     JOptionPane.showMessageDialog(frame, "Please select a customer to delete.");
                     return;
                 }

                 String customerName = customerComboBox.getSelectedItem().toString();
                 int confirm = JOptionPane.showConfirmDialog(frame, 
                     "Are you sure you want to delete the customer: " + customerName + "?\n(Existing bookings will still reference this customer.)", 
                     "Confirm Deletion", JOptionPane.YES_NO_OPTION);

                 if (confirm == JOptionPane.YES_OPTION) {
                     customers.remove(selectedIndex);
                     customerComboBox.removeItemAt(selectedIndex);

                     JOptionPane.showMessageDialog(frame, "Customer '" + customerName + "' deleted successfully.");
                 }
             });
             // --- END EXISTING ---
             
             // --- NEW: VIEW HISTORY Action Listener (This is where the logic goes) ---
             btnViewHistory.addActionListener(e -> {
                 int selectedIndex = customerComboBox.getSelectedIndex();

                 if (selectedIndex == -1) {
                     JOptionPane.showMessageDialog(frame, "Please select a customer to view their history.");
                     return;
                 }

                 // 1. Get the selected Customer Object
                 Customer selectedCustomer = customers.get(selectedIndex);
                 
                 // 2. Start building the report with Customer Details
                 StringBuilder report = new StringBuilder();
                 report.append("====================================\n");
                 report.append("Customer ID: ").append(selectedCustomer.getCustomerId()).append("\n");
                 report.append("Name: ").append(selectedCustomer.getName()).append("\n");
                 report.append("Email: ").append(selectedCustomer.getEmail()).append("\n");
                 report.append("====================================\n\n");
                 report.append("--- Booking History ---\n");

                 ArrayList<Integer> historyIds = selectedCustomer.getBookingHistory(); // Get the list of IDs
                 
                 if (historyIds.isEmpty()) {
                     report.append("Customer has no recorded bookings.\n");
                 } else {
                     // 3. Iterate and Look Up the full Booking objects
                     for (int bookingId : historyIds) {
                         
                         Booking booking = null;
                         
                         // Search the global 'bookings' list for the full object matching the ID
                         for (Booking b : bookings) {
                             if (b.getBookingId() == bookingId) {
                                 booking = b;
                                 break; // Found it, stop searching
                             }
                         }

                         // 4. Format and Append
                         if (booking != null) {
                             // Use the Booking.toString() method to get formatted details
                             report.append(booking.toString()).append("\n"); 
                             report.append("------------------------------------\n");
                         } else {
                             report.append("Error: Booking ID ").append(bookingId).append(" (Record Missing)\n");
                         }
                     }
                 }

                 // Display the final report in a scrollable dialog box
                 JTextArea ta = new JTextArea(report.toString());
                 ta.setCaretPosition(0); 
                 JOptionPane.showMessageDialog(frame, 
                     new JScrollPane(ta, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED), 
                     "Booking History for " + selectedCustomer.getName(), 
                     JOptionPane.PLAIN_MESSAGE);
             });
             // --- END NEW ---


        // =====================================================================
        // ----- Booking Section (below Customer section) -----
        // =====================================================================
        y = 280; // New Y position for Booking section

        JLabel lblBooking = new JLabel("--- Book/Cancel Seats ---");
        lblBooking.setBounds(580, y, 150, 20); frame.getContentPane().add(lblBooking);
        y += 30;
        
        // Seats Count
        JLabel lblSeatCount = new JLabel("# of Seats:"); lblSeatCount.setBounds(550, y, 90, 26); frame.getContentPane().add(lblSeatCount);
        bookingSeatsField = new JTextField("1"); bookingSeatsField.setBounds(650, y, 120, 26); frame.getContentPane().add(bookingSeatsField);
        y += 30;

        // Seat Type
        JLabel lblSeatType = new JLabel("Seat Type:"); lblSeatType.setBounds(550, y, 90, 26); frame.getContentPane().add(lblSeatType);
        seatTypeComboBox = new JComboBox<>(new String[]{"Regular Seat","Premium Seat","VIP Seat"});
        seatTypeComboBox.setBounds(650, y, 120, 26); frame.getContentPane().add(seatTypeComboBox);
        y += 35;

        JButton btnBookSeat = new JButton("Book Seat");
        btnBookSeat.setBounds(550, y, 110, 26);
        frame.getContentPane().add(btnBookSeat);
        
        JButton btnShowBookings = new JButton("Show Bookings");
        btnShowBookings.setBounds(670, y, 120, 26);
        frame.getContentPane().add(btnShowBookings);
        
        // --- NEW: CANCEL BOOKING BUTTON ---
        JButton btnCancelBooking = new JButton("Cancel Booking");
        btnCancelBooking.setBounds(550, y + 35, 240, 26); // Placed below the other two buttons
        frame.getContentPane().add(btnCancelBooking);
        // --- END NEW ---

        btnBookSeat.addActionListener(e -> {
            int showIndex = showComboBox.getSelectedIndex();
            int custIndex = customerComboBox.getSelectedIndex();
            
            if(showIndex==-1 || custIndex==-1){ JOptionPane.showMessageDialog(frame,"Select a Show and a Customer!"); return;}
            
            try {
                Show show = shows.get(showIndex);
                Customer customer = customers.get(custIndex);
                int seatCount = Integer.parseInt(bookingSeatsField.getText());

                if(show.hasAvailableSeats() && seatCount <= show.getAvailableSeats()){
                    ArrayList<Seat> bookedSeats = new ArrayList<>();
                    
                    // The GUI currently books seats by count, not by specific seat number (A1, B2 etc.)
                    // It creates a new unique Seat object for each one being booked.
                    for(int i=0;i<seatCount;i++){
                        String type = seatTypeComboBox.getSelectedItem().toString();
                        Seat seat=null;
                        // For simplicity and alignment with your size() + 1 logic, we continue using it
                        int seatId = bookings.size() * 100 + i + 1; 
                        String seatNum = type.substring(0,1) + (seatId); 
                        
                        // --- Polymorphism in action: create the correct subclass ---
                        if(type.equals("Regular Seat")) seat = new RegularSeat(seatId, seatNum); 
                        else if(type.equals("Premium Seat")) seat = new PremiumSeat(seatId, seatNum); 
                        else if(type.equals("VIP Seat")) seat = new VIPSeat(seatId, seatNum); 
                        
                        bookedSeats.add(seat);
                    }
                    
                    Booking b = new Booking(bookings.size()+1, customer, show, LocalDate.now().toString());
                    for(Seat s: bookedSeats) b.addSeat(s); 
                    bookings.add(b); 
                    customer.addBooking(b.getBookingId()); 
                    
                    // Update show seat count
                    show.bookSeats(seatCount); 
                    
                    JOptionPane.showMessageDialog(frame,"Booking done! Total: Rs "+b.getTotalAmount());
                    bookingSeatsField.setText("1");
                }else{
                    JOptionPane.showMessageDialog(frame,"Not enough seats available! Available: " + show.getAvailableSeats());
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number for Seats.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error booking seat: " + ex.getMessage());
            }
        });

        btnShowBookings.addActionListener(e -> {
            if(bookings.isEmpty()){
                JOptionPane.showMessageDialog(frame, "No bookings found!");
                return;
            }
            StringBuilder sb = new StringBuilder("--- All Bookings ---\n\n");
            for(Booking b: bookings){
                // Note: Ensure your Booking.toString() includes the Booking ID for cancellation
            	sb.append(b.toString()).append("\n----------------\n");
            }
            JTextArea ta = new JTextArea(sb.toString());
            ta.setCaretPosition(0); 
            JOptionPane.showMessageDialog(frame, new JScrollPane(ta, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED), "All Bookings", JOptionPane.PLAIN_MESSAGE);
        });
        
        // --- NEW: CANCEL BOOKING Action Listener ---
     // --- NEW: CANCEL BOOKING Action Listener (CORRECTED) ---
        btnCancelBooking.addActionListener(e -> {
            if (bookings.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No bookings available to cancel.");
                return;
            }

            String idStr = JOptionPane.showInputDialog(frame, "Enter the Booking ID to cancel (Check 'Show Bookings' for IDs):");
            if (idStr == null || idStr.trim().isEmpty()) return;

            try {
                int bookingIdToDelete = Integer.parseInt(idStr.trim());
                Booking bookingToDelete = null;

                // Find the booking by ID
                for (Booking b : bookings) {
                    if (b.getBookingId() == bookingIdToDelete) {
                        bookingToDelete = b;
                        break;
                    }
                }

                if (bookingToDelete != null) {
                    // 1. Remove from the underlying data list
                    bookings.remove(bookingToDelete);
                    
                    // 2. Crucial: Add the seats back to the Show
                    // FIX: Changed getSeats() to getBookedSeats() to match your Booking.java class
                    int seatsToReturn = bookingToDelete.getBookedSeats().size(); 
                    bookingToDelete.getShow().returnSeats(seatsToReturn); 
                    
                    JOptionPane.showMessageDialog(frame, "Booking ID " + bookingIdToDelete + " cancelled and " + seatsToReturn + " seats returned to the show.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Error: Booking ID " + bookingIdToDelete + " not found.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Error: Please enter a valid whole number for the Booking ID.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "An unexpected error occurred during cancellation: " + ex.getMessage());
            }
        });
        // --- END NEW ---
        
        // Final save button for convenience (though windowClosing is the main mechanism)
        JButton btnSaveExit = new JButton("Save & Exit");
        btnSaveExit.setBounds(550, 500, 240, 40);
        frame.getContentPane().add(btnSaveExit);
        btnSaveExit.addActionListener(e -> {
            frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
        });
    }
}