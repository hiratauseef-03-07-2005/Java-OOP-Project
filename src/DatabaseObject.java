import java.io.Serializable;
import java.util.ArrayList;

public class DatabaseObject implements Serializable {
	private static final long serialVersionUID = 1L;
    
    public ArrayList<Customer> customers = new ArrayList<>();
    public ArrayList<Booking> bookings = new ArrayList<>();
    public ArrayList<Movie> movies = new ArrayList<>();
    public ArrayList<Show> shows = new ArrayList<>();
    public ArrayList<Seat> seats = new ArrayList<>();
}
