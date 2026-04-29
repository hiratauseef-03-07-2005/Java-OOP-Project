
import java.util.ArrayList;
import java.io.Serializable;

public class Booking implements Comparable<Booking>,  Serializable {
	private static final long serialVersionUID = 1L;
    
    private int bookingId;
    private Customer customer;
    private Show show;
    private ArrayList<Seat> bookedSeats;
    private double totalAmount;
    private String bookingDate;
    
    public Booking() {
        this.bookingId = 0;
        this.customer = null;
        this.show = null;
        this.bookedSeats = new ArrayList<>();
        this.totalAmount = 0.0;
        this.bookingDate = "";
    }
    
 
    public Booking(int bookingId, Customer customer, Show show, String bookingDate) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.bookedSeats = new ArrayList<>();
        this.totalAmount = 0.0;
        this.bookingDate = bookingDate;
    }
    
 
    public int getBookingId() {
        return bookingId;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public Show getShow() {
        return show;
    }
    
    public ArrayList<Seat> getBookedSeats() {
        return bookedSeats;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public String getBookingDate() {
        return bookingDate;
    }
    
  
    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public void setShow(Show show) {
        this.show = show;
    }
    
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
    

    public void addSeat(Seat seat) {
        bookedSeats.add(seat);  //arraylist
        calculateTotal();  
    }

    public void calculateTotal() {
        totalAmount = 0;
        for (Seat seat : bookedSeats) {
            totalAmount += seat.getPrice();
        }
    }
 
    public int getNumberOfSeats() {
        return bookedSeats.size();
    }
 
    @Override
    public int compareTo(Booking other) {
        return Integer.compare(this.bookingId, other.bookingId);
    }
   

    
   
    @Override
    public String toString() {
        return "Booking ID: " + bookingId + 
               "\nCustomer: " + customer.getName() + 
               "\nCustomer ID: " + customer.getCustomerId()+
               "\nMovie: " + show.getMovie().getTitle() + 
               "\nShow Time: " + show.getShowTime() + 
               "\nNumber of Seats: " + getNumberOfSeats() + 
               "\nTotal Amount: Rs. " + totalAmount + 
               "\nBooking Date: " + bookingDate;
    }
    
}
    