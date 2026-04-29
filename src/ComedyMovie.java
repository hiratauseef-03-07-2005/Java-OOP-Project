

public class ComedyMovie extends Movie {
  
    private String comedyStyle; // e.g., "Slapstick", "Romantic Comedy", "Dark Comedy"
    
   
    public ComedyMovie() {
        super(); 
        this.comedyStyle = "";
    }
    
   
    public ComedyMovie(int movieId, String title, String genre, int duration, 
                      String language, double rating, String comedyStyle) {
        super(movieId, title, genre, duration, language, rating);
        this.comedyStyle = comedyStyle;
    }
    
    
    public String getComedyStyle() {
        return comedyStyle;
    }
    
    public void setComedyStyle(String comedyStyle) {
        this.comedyStyle = comedyStyle;
    }
    
    
    @Override
    public String getMovieType() {
        return "Comedy Movie";
    }
    
    @Override
    public int getMinimumAge() {
        return 7; 
    }
    
    
    @Override
    public String toString() {
        return super.toString() + 
               "\nMovie Type: " + getMovieType() + 
               "\nComedy Style: " + comedyStyle +
               "\nMinimum Age: " + getMinimumAge();
    }
}