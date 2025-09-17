
package project_oop;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.Integer;
import java.io.Serializable;

public abstract class User implements Serializable{
    private String username;
    private String password;
    private String id;
    private String name;
    
    private static HashMap<String, Vehicle> vehicles = new HashMap();
    private static HashMap<String, Trip> trips = new HashMap();//mt3rfen hena 34an al receptionist  ykon y3dr y3ml ay haga fehom bs homa static 
    private static HashMap<String, Guest> guests = new HashMap();

    public User(String username, String password, String id, String name) {
        this.username = username;
        this.password = password;
        this.id = id;
        this.name = name;
    }

    public static HashMap<String, Vehicle> getVehicles() {
        return vehicles;
    }

    public static void setVehicles(HashMap<String, Vehicle> vehicles) {
        User.vehicles = vehicles;
    }
 
    public static HashMap<String, Trip> getTrips() {
        return trips;
    }

    public static HashMap<String, Guest> getGuests() {
        return guests;
    }

    public static void setTrips(HashMap<String, Trip> trips) {
        User.trips = trips;
    }

    public static void setGuests(HashMap<String, Guest> guests) {
        User.guests = guests;
    }
    public User getSelf(){
        return this;
    }
    
    // setters and getters username password and id

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
    
    
    
    

    
    
}
