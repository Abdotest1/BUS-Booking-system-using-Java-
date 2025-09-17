
package project_oop;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.Serializable;



public class Booking implements Serializable {
    private String id;
    private Guest guest;
    private Trip trip;
    private Date bookingDate;
    private double paymentAmount;
    private int rate;
    private int seatNumber;
    private boolean mealChoice;
    private Receptionist resecptionist;
    
    public Booking(String id, Guest guest, Receptionist receptionist, Trip trip,Date bookingDate, int seatNumber, boolean mealChoice) {
        this.id = id;
        this.guest = guest;
        this.trip = trip;
        this.bookingDate = bookingDate;
        this.paymentAmount = -1;
        this.seatNumber = seatNumber;
        this.mealChoice = mealChoice;
        this.resecptionist = resecptionist;
                
        rate = -1;
        this.trip.getBookings().put(id, this);
        this.trip.getRevenueGenerated();
        this.trip.getSeats().put(seatNumber, false);
        this.guest.getBookings().put(this.id, this);
        this.trip.getVehicle().getTrips().put(this.trip.getId(), this.trip);
        this.trip.getVehicle().getTrips().get(this.trip.getId()).getBookings().put(id, this);
    }

    public Receptionist getResecptionist() {
        return resecptionist;
    }

    public void setResecptionist(Receptionist resecptionist) {
        this.resecptionist = resecptionist;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isMealChoice() {
        return mealChoice;
    }

    public void setMealChoice(boolean mealChoice) {
        this.mealChoice = mealChoice;
    }

    public String getId() {
        return id;
    }

    public Guest getGuest() {
        return guest;
    }

    public Trip getTrip() {
        return trip;
    }

    public double getPaymentAmount() {
        paymentAmount = trip.getPrice() + ((isMealChoice()) ? 100 : 0);
        return paymentAmount;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }
    
    public void viewBookingDetails(){
        System.out.println("Booking ID: " + id);
        System.out.println("Trip ID: "+ trip.getId());
        System.out.println("Booking Date: "+ bookingDate);
        System.out.println("Payment Amount: "+ paymentAmount);
        System.out.println("Rating: "+ rate);
        System.out.println("Seat Number: "+ seatNumber);
        if(mealChoice){
        System.out.println("Meal Choice: Yes");
        }
        else{
        System.out.println("Meal Choice: No");
        }
        System.out.println("----------------------------------------");
    }
}
