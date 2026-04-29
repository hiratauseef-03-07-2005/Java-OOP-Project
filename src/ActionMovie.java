

public class ActionMovie extends Movie {
    
    private String actionType; // e.g., "Superhero", "Spy", "Martial Arts"
    

    public ActionMovie() {
        super(); 
        this.actionType = "";
    }
    
 
    public ActionMovie(int movieId, String title, String genre, int duration, 
                      String language, double rating, String actionType) {
        super(movieId, title, genre, duration, language, rating); 
        this.actionType = actionType;
    }
   
    public String getActionType() {
        return actionType;
    }
    
    public void setActionType(String actionType) {
        this.actionType = actionType;
    }
   
    @Override
    public String getMovieType() {
        return "Action Movie";
    }
    
    @Override
    public int getMinimumAge() {
        return 13; 
    }
    
 
    @Override
    public String toString() {
        return super.toString() + 
               "\nMovie Type: " + getMovieType() + 
               "\nAction Type: " + actionType +
               "\nMinimum Age: " + getMinimumAge();
    }
}