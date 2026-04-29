

public class PremiumSeat extends Seat {
    
    private double basePrice;
    private boolean hasRecliner;  
    
    public PremiumSeat() {
        super();  
        this.basePrice = 500.0;  
        this.hasRecliner = true;
    }
   
    public PremiumSeat(int seatId, String seatNumber) {
        super(seatId, seatNumber);  // Call parent constructor
        this.basePrice = 500.0;
        this.hasRecliner = true;
    }
    
    public PremiumSeat(int seatId, String seatNumber, double basePrice, boolean hasRecliner) {
        super(seatId, seatNumber);
        this.basePrice = basePrice;
        this.hasRecliner = hasRecliner;
    }
    
  
    public double getBasePrice() {
        return basePrice;
    }
    
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
    
    public boolean hasRecliner() {
        return hasRecliner;
    }
    
    public void setRecliner(boolean hasRecliner) {
        this.hasRecliner = hasRecliner;
    }
    
   
    @Override
    public String getSeatType() {
        return "Premium Seat";
    }
    
    @Override
    public double getPrice() {
        return basePrice;
    }
    
    
    public String getDescription() {
        String desc = "Comfortable seating with extra legroom";
        if (hasRecliner) {
            desc += " and recliner feature";
        }
        return desc;
    }
    
    
    @Override
    public String toString() {
        return super.toString() + 
               "\nRecliner: " + (hasRecliner ? "Yes" : "No") +
               "\nDescription: " + getDescription();
    }
}
