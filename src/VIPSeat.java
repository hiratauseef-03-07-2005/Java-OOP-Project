public class VIPSeat extends Seat {
   
    private double basePrice;
    private boolean hasPrivateLounge;  
    private boolean hasFoodService;    
    public VIPSeat() {
        super();  
        this.basePrice = 800.0;  
        this.hasPrivateLounge = true;
        this.hasFoodService = true;
    }
       
    public VIPSeat(int seatId, String seatNumber) {
        super(seatId, seatNumber);  
        this.basePrice = 800.0;
        this.hasPrivateLounge = true;
        this.hasFoodService = true;
    }
    
   
    public VIPSeat(int seatId, String seatNumber, double basePrice, 
                   boolean hasPrivateLounge, boolean hasFoodService) {
        super(seatId, seatNumber);
        this.basePrice = basePrice;
        this.hasPrivateLounge = hasPrivateLounge;
        this.hasFoodService = hasFoodService;
    }
    
  
    public double getBasePrice() {
        return basePrice;
    }
    
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
    
    public boolean hasPrivateLounge() {
        return hasPrivateLounge;
    }
    
    public void setPrivateLounge(boolean hasPrivateLounge) {
        this.hasPrivateLounge = hasPrivateLounge;
    }
    
    public boolean hasFoodService() {
        return hasFoodService;
    }
    
    public void setFoodService(boolean hasFoodService) {
        this.hasFoodService = hasFoodService;
    }
    
    
    @Override
    public String getSeatType() {
        return "VIP Seat";
    }
    
   
    @Override
    public double getPrice() {
     
        double finalPrice = basePrice;
        
        if (hasPrivateLounge) {
            finalPrice += 100;  
        }
        if (hasFoodService) {
            finalPrice += 150;  
        }
        
        return finalPrice;
    }
    
    
    public String getDescription() {
        return "Luxury seating with premium amenities and personalized service";
    }
    
    
    public String getVIPFeatures() {
        String features = "VIP Features: ";
        if (hasPrivateLounge) {
            features += "Private Lounge Access, ";
        }
        if (hasFoodService) {
            features += "Complimentary Food Service, ";
        }
        features += "Priority Booking";
        return features;
    }
    
  
    @Override
    public String toString() {
        return super.toString() + 
               "\nPrivate Lounge: " + (hasPrivateLounge ? "Yes" : "No") +
               "\nFood Service: " + (hasFoodService ? "Yes" : "No") +
               "\nDescription: " + getDescription() +
               "\n" + getVIPFeatures();
    }
}