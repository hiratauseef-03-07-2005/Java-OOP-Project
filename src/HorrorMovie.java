

public class HorrorMovie extends Movie {
    
    private int scareLevel; // 1-10 scale
    
    
    public HorrorMovie() {
        super(); 
        this.scareLevel = 0;
    }
    
   
    public HorrorMovie(int movieId, String title, String genre, int duration, 
                      String language, double rating, int scareLevel) {
        super(movieId, title, genre, duration, language, rating);
        this.scareLevel = scareLevel;
    }
    
 
    public int getScareLevel() {
        return scareLevel;
    }
    
    public void setScareLevel(int scareLevel) {
        this.scareLevel = scareLevel;
    }
    
    @Override
    public String getMovieType() {
        return "Horror Movie";
    }
    
    @Override
    public int getMinimumAge() {
        return 16; 
    }
  
    public String getScareLevelDescription() {
        if (scareLevel <= 3) return "Mild";
        else if (scareLevel <= 6) return "Moderate";
        else return "Intense";
    }
    
   
    @Override
    public String toString() {
        return super.toString() + 
               "\nMovie Type: " + getMovieType() + 
               "\nScare Level: " + scareLevel + "/10 (" + getScareLevelDescription() + ")" +
               "\nMinimum Age: " + getMinimumAge();
    }
}
