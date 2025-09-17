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



class Guest extends User implements Serializable {
private HashMap<String, Booking> bookings;
private double revenueGenerated;

    public Guest(String id, String username, String password, String name) {
        super(username, password, id, name);
        
        this.bookings = new HashMap<>();
        revenueGenerated = 0.0;
    }


    public void setBookings(HashMap<String, Booking> bookings) {
        this.bookings = bookings;
    }

    public HashMap<String, Booking> getBookings() {
        return bookings;
    }

    
    
    
    
    public void rateTrip(String bookingID, int rateing){
       bookings.get(bookingID).setRate(rateing);
    }
    
    public double getRevenueGenerated(){
        for(HashMap.Entry<String, Booking> booking : bookings.entrySet()){
            revenueGenerated += booking.getValue().getPaymentAmount();
        }
        return revenueGenerated;
    } 
    
    public String displayInfo(){
        return new String("Guest ID: " + getId() + "\n" + "Guest name: " + getName() + "\n" + "Guest username: " + getUsername() + "\n" + "number of bookings: " +  bookings.size());
    }
}
    


