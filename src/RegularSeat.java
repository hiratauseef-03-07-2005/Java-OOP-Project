

public class RegularSeat extends Seat {
 
    private double basePrice;
    
   
    public RegularSeat() {
        super();  
        this.basePrice = 300.0;  
    }
  
    public RegularSeat(int seatId, String seatNumber) {
        super(seatId, seatNumber);  
        this.basePrice = 300.0;
    }
    
    public RegularSeat(int seatId, String seatNumber, double basePrice) {
        super(seatId, seatNumber);
        this.basePrice = basePrice;
    }
  
    public double getBasePrice() {
        return basePrice;
    }
    
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public String getSeatType() {
        return "Regular Seat";
    }
    
    
    @Override
    public double getPrice() {
        return basePrice;  
    }
    
    public String getDescription() {
        return "Standard seating with basic comfort";
    }
    
   
    @Override
    public String toString() {
        return super.toString() + 
               "\nDescription: " + getDescription();
    }
}