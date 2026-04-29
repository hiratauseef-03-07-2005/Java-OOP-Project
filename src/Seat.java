
import java.io.Serializable;

public abstract class Seat implements Serializable {
	private static final long serialVersionUID = 1L;
   
    private int seatId;
    private String seatNumber;  
    private boolean isBooked;   // true = booked, false = available
    
    public Seat() {
        this.seatId = 0;
        this.seatNumber = "";
        this.isBooked = false;  // Initially available
    }
    
    public Seat(int seatId, String seatNumber) {
        this.seatId = seatId;
        this.seatNumber = seatNumber;
        this.isBooked = false;  
    }
    
    
    public int getSeatId() {
        return seatId;
    }
    
    public String getSeatNumber() {
        return seatNumber;
    }
    
    public boolean isBooked() {
        return isBooked;
    }
    
    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }
    
    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }
    
    public void setBooked(boolean booked) {
        this.isBooked = booked;
    }
    
    public void bookSeat() {
        this.isBooked = true;
        System.out.println("Seat " + seatNumber + " has been booked!");
    }
    
    public void cancelBooking() {
        this.isBooked = false;
        System.out.println("Seat " + seatNumber + " booking cancelled!");
    }
    
    public String getAvailabilityStatus() {
        if (isBooked) {
            return "Booked";
        } else {
            return "Available";
        }
    }
  
    public abstract String getSeatType();
    
    public abstract double getPrice();
    
   
    @Override
    public String toString() {
        return "Seat Number: " + seatNumber + 
               "\nStatus: " + getAvailabilityStatus() +
               "\nSeat Type: " + getSeatType() +
               "\nPrice: Rs. " + getPrice();
    }
    
   
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Seat seat = (Seat) obj;
        return seatId == seat.seatId;
    }
}