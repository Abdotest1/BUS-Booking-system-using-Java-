
package project_oop;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.lang.Integer;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Map;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;


public class Receptionist extends User implements Serializable {
    private HashMap<String, Booking> bookings;
    private double revenueGenerated;

    public Receptionist(String id, String username, String password, String name) {
        super(username, password, id, name);
        
        this.bookings = new HashMap<>();
        this.revenueGenerated = 0.0;
    }


    public void setBookings(HashMap<String, Booking> bookings) {
        this.bookings = bookings;
    }

    public HashMap<String, Booking> getBookings() {
        return bookings;
    }
    
    
    public void calculatePayment(String guestID, String bookingID){
        double paymentAmount =  super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getPrice() + (super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getPrice() * 0.14);
        super.getGuests().get(guestID).getBookings().get(bookingID).setPaymentAmount(paymentAmount);
    }
    
    public void addBookingForGuest(String guestID, String bookingID, String tripID, Date bookingDate, int seatNumber, boolean mealChoice){
        if(!super.getTrips().get(tripID).isFullyBooked()){
            Booking newBooking = new Booking(bookingID, super.getGuests().get(guestID), this, super.getTrips().get(tripID), bookingDate, seatNumber, mealChoice);
            bookings.put(newBooking.getId(), newBooking);
            calculatePayment(guestID, bookingID);
            super.getGuests().get(guestID).getRevenueGenerated();
            super.getTrips().get(tripID).getVehicle().getBookings().put(bookingID, newBooking);
            super.getVehicles().get(super.getTrips().get(tripID).getVehicle().getId()).getTrips().get(tripID).getBookings().put(bookingID, newBooking);
        }
        else{
            System.out.println("trip is already fully booked ! .... nothing changed");
        }
    }
    
    public void setPrefrenceSeatNumberForGuest(String guestID, String bookingID, int newSeatNumber){
        if(super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getSeats().containsKey(newSeatNumber) && super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getSeats().get(newSeatNumber)){
           super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getSeats().put(super.getGuests().get(guestID).getBookings().get(bookingID).getSeatNumber(), true);
           super.getGuests().get(guestID).getBookings().get(bookingID).setSeatNumber(newSeatNumber);
           super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().getSeats().put(super.getGuests().get(guestID).getBookings().get(bookingID).getSeatNumber(), false);
        }
        else{
            Alert invalidseatNumberAlert = new Alert(AlertType.ERROR, "Seat Number Entered Is Already Booked Or Doesn't Exist On This Trip");
            invalidseatNumberAlert.setTitle("Invalid Seat Number");
            invalidseatNumberAlert.setHeaderText("Invalid New Seat Number !");
            invalidseatNumberAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
            invalidseatNumberAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
            invalidseatNumberAlert.showAndWait();
        }
    }
    public void setPrefrenceMealChoice(String guestID, String bookingID, boolean newMealChoice){
        if(super.getGuests().get(guestID).getBookings().get(bookingID).getTrip().isMealAvailable()){
            super.getGuests().get(guestID).getBookings().get(bookingID).setMealChoice(newMealChoice);
        }
        else{
            Alert mealsArentAvailableAlert = new Alert(AlertType.ERROR, "Meals Aren't Available For This Trip");
            mealsArentAvailableAlert.setTitle("Can't Change Meal Choice");
            mealsArentAvailableAlert.setHeaderText("Can't Change Meal Choice !");
            mealsArentAvailableAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
            mealsArentAvailableAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
            mealsArentAvailableAlert.showAndWait();
            super.getGuests().get(guestID).getBookings().get(bookingID).setMealChoice(false);
        }
    }
    
    public void cancelBooking(String guestID, String bookingID){
        super.getGuests().get(guestID).getBookings().remove(bookingID);
        super.getGuests().get(guestID).getRevenueGenerated();
        bookings.remove(bookingID);
        getRevenueGenerated();
    }

    public double getRevenueGenerated() {
        revenueGenerated = 0;
        for(HashMap.Entry<String, Booking> booking : bookings.entrySet()){
            revenueGenerated += booking.getValue().getPaymentAmount();
        }
        return revenueGenerated;
    }
    
    
    public String displayInfo(){
        String output = new String("Receptionist ID : " + getId() + "\n" + "Receptionist name : " + getName() + "\n" + "Receptionist username : " + getUsername() + "\n" + "number of bookings : " +  bookings.size() + "\n" + "Revenue Generated : " + getRevenueGenerated());
        return output;
    }
}
