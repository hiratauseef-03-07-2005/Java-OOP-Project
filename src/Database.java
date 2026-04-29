
import java.io.*;

public class Database {

    private static final String FILE_NAME = "database.dat";

    // Save ALL data
    public static void save(DatabaseObject data) {
        try {
            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            ObjectOutputStream out = new ObjectOutputStream(fos);
            out.writeObject(data);
            out.close();
            fos.close();
            System.out.println("✓ All data saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Load ALL data
    public static DatabaseObject load() {
        try {
            FileInputStream fis = new FileInputStream(FILE_NAME);
            ObjectInputStream in = new ObjectInputStream(fis);
            DatabaseObject data = (DatabaseObject) in.readObject();
            in.close();
            fis.close();
            System.out.println("✓ Data loaded successfully!");
            System.out.println("   - Movies: " + data.movies.size());
            System.out.println("   - Customers: " + data.customers.size());
            System.out.println("   - Shows: " + data.shows.size());
            System.out.println("   - Bookings: " + data.bookings.size());
            return data;
        } catch (FileNotFoundException e) {
            System.out.println("No previous data found. Starting fresh.");
            return new DatabaseObject();
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
            return new DatabaseObject();
        }
    }
}