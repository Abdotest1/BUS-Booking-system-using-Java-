/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_oop;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.Integer;
import java.io.Serializable;


public class Vehicle implements Serializable {
    private String id ;
    private String name;
    private String category;
    private int numberOfSeats;
    private HashMap<String, Trip> trips;
    private HashMap<String, Booking> bookings;
    
   
 

    public Vehicle(String id, String name, String category, int nOfSeats) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.numberOfSeats = nOfSeats;
        this.trips = new HashMap<>();
        this.bookings = new HashMap<>();
    }

    public HashMap<String, Booking> getBookings() {
        return bookings;
    }

    public void setBookings(HashMap<String, Booking> bookings) {
        this.bookings = bookings;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public HashMap<String, Trip> getTrips() {
        return trips;
    }
    
    public void displayVehicleDetails(){
      System.out.println("Vehicle ID: " + id);
      System.out.println("Vehicle name: "+ name);
      System.out.println("Vehicle category: "+ category);
      if(!trips.isEmpty()){
          System.out.println("number of trips vehicle did: "+ trips.size());
          for(HashMap.Entry<String, Trip> trip : trips.entrySet()){
              System.out.println(trip.getValue().getId());
          }
      }
      System.out.println("-----------------------------------------------");
    }
    
}
