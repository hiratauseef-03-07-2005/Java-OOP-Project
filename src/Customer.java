
import java.util.ArrayList;
import java.io.Serializable;

public class Customer implements Serializable {
	private static final long serialVersionUID = 1L;
   
    private int customerId;
    private String name;
    private String email;
    private String phone;
    private ArrayList<Integer> bookingHistory;
    
   
    public Customer() {
        this.customerId = 0;
        this.name = "";
        this.email = "";
        this.phone = "";
        this.bookingHistory = new ArrayList<>();
    }
    
   
    public Customer(int customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.bookingHistory = new ArrayList<>();
    }
    
    
    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public ArrayList<Integer> getBookingHistory() { return bookingHistory; }
    
    // no setter for booking history
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    
    // Add booking, booking id from class book
    public void addBooking(int bookingId) {
        bookingHistory.add(bookingId);
    }
    
    // toString, human readable manner
    @Override
    public String toString() {
        return "Customer: " + name + " | Email: " + email + " | Phone: " + phone + "|Booking History" + bookingHistory;
    }
}