

import java.io.Serializable;


public class Show implements Serializable {
	private static final long serialVersionUID = 1L;
    // Private fields
    private int showId;
    private Movie movie;  // Polymorphism - can be ActionMovie, ComedyMovie, etc.
    private String showTime;  
    private String showDate;  
    private int availableSeats;

    public Show() {
        this.showId = 0;
        this.movie = null;
        this.showTime = "";
        this.showDate = "";
        this.availableSeats = 100; 
    }
    

    public Show(int showId, Movie movie, String showTime, String showDate, int availableSeats) {
        this.showId = showId;
        this.movie = movie;
        this.showTime = showTime;
        this.showDate = showDate;
        this.availableSeats = availableSeats;
    }
    
  
    public int getShowId() {
        return showId;
    }
    
    public Movie getMovie() {
        return movie;
    }
    
    public String getShowTime() {
        return showTime;
    }
    
    public String getShowDate() {
        return showDate;
    }
    
    public int getAvailableSeats() {
        return availableSeats;
    }
    
    
    public void setShowId(int showId) {
        this.showId = showId;
    }
    
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    
    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }
    
    public void setShowDate(String showDate) {
        this.showDate = showDate;
    }
    
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    
    
    public boolean bookSeats(int numberOfSeats) {
        if (numberOfSeats <= availableSeats) {
            availableSeats -= numberOfSeats;
            return true;
        }
        return false;
    }
    
  
    public void returnSeats(int count) {
        this.availableSeats += count;
    }
   
    public boolean hasAvailableSeats() {
        return availableSeats > 0;
    }
    
    // toString
    @Override
    public String toString() {
        return "Show ID: " + showId + 
               "\nMovie: " + movie.getTitle() + 
               "\nDate: " + showDate + 
               "\nTime: " + showTime + 
               "\nAvailable Seats: " + availableSeats;
    }
}