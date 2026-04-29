
import java.io.Serializable;


public abstract class Movie implements Serializable {
	private static final long serialVersionUID = 1L;

    private int movieId;
    private String title;
    private String genre;
    private int duration; // in minutes
    private String language;
    private double rating;
    
    
    public Movie() {
        this.movieId = 0;
        this.title = "";
        this.genre = "";
        this.duration = 0;
        this.language = "";
        this.rating = 0.0;
    }
  
    public Movie(int movieId, String title, String genre, int duration, String language, double rating) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.language = language;
        this.rating = rating;
    }
 
    public int getMovieId(){
        return movieId;
    }
    
    public String getTitle(){
        return title;
    }
    
    public String getGenre(){
        return genre;
    }
    
    public int getDuration(){
        return duration;
    }
    
    public String getLanguage(){
        return language;
    }
    
    public double getRating(){
        return rating;
    }
    

    public void setMovieId(int movieId){
        this.movieId = movieId;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setGenre(String genre){
        this.genre = genre;
    }
    
    public void setDuration(int duration){
        this.duration = duration;
    }
    
    public void setLanguage(String language){
        this.language = language;
    }
    
    public void setRating(double rating){
        this.rating = rating;
    }
    
    
    public abstract String getMovieType();
    
   
    public abstract int getMinimumAge();
    

    public String getFormattedDuration() {
        int hours = duration / 60;
        int mins = duration % 60;
        return hours + "h " + mins + "m";
    }
 
    public String getTitleUpperCase() {
        return title.toUpperCase();
    }

    @Override
    public String toString() {
        return "Movie ID: " + movieId + 
               "\nTitle: " + title + 
               "\nGenre: " + genre + 
               "\nDuration: " + getFormattedDuration() + 
               "\nLanguage: " + language + 
               "\nRating: " + rating + "/10";
    }
   
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Movie movie = (Movie) obj;
        return movieId == movie.movieId;
    }
}