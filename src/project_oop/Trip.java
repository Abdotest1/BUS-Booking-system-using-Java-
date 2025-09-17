
package project_oop;
import java.util.List;
import java.util.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.Integer;
import java.io.Serializable;

class Trip implements Serializable {
    private String id;
    private String startPoint;
    private String endPoint;
    private HashMap<String,Booking> bookings;
    private double price;
    private Vehicle vehicle;
    private HashMap<Integer, Boolean> seats; // True = Empty Seat , False = Bookes Seat.
    private boolean mealAvailable;
    private double revenueGenerated;
    private Date startDate;
    private Date endDate;

    public Trip(String id, double price, String startPoint, String endPoint, Vehicle vehicle,Date startDate,Date endDate, boolean mealAvailable) {
        this.id = id;
        this.bookings = new HashMap<>();
        this.price = price;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.mealAvailable = mealAvailable;
        
        vehicle.getTrips().put(id, this);
        
        this.revenueGenerated = 0;
        this.seats = new HashMap();
        for(int i = 1; i <= vehicle.getNumberOfSeats(); i++){
            seats.put(i, true); //initialize all seats as empty
        }
    }

    public boolean isMealAvailable() {
        return mealAvailable;
    }

    public void setMealAvailable(boolean mealAvailable) {
        this.mealAvailable = mealAvailable;
    }

    public HashMap<Integer, Boolean> getSeats() {
        return seats;
    }

    public void setSeats(HashMap<Integer, Boolean> seats) {
        this.seats = seats;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public double getRevenueGenerated() {
        for(HashMap.Entry<String, Booking> booking : bookings.entrySet()){
            revenueGenerated += booking.getValue().getPaymentAmount();
        }
        return revenueGenerated;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public void setStartPoint(String startPoint) {
        this.startPoint = startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public HashMap<String, Booking> getBookings() {
        return bookings;
    }

    public void setBooking(HashMap<String, Booking> bookings) {
        this.bookings = bookings;
    }
    
    public boolean isFullyBooked(){
        boolean isFull = true;
        for(HashMap.Entry<Integer, Boolean> seat : seats.entrySet()){
            if(seat.getValue()){
                isFull = false;
            }
        }
        return isFull;
    }
    
    public int getNumberOfSeatsRemaining(){
        if(isFullyBooked()){
           return 0; 
        }
        else{
            int counter = 0;
            for(HashMap.Entry<Integer, Boolean> seat : seats.entrySet()){
                if(seat.getValue()){
                    counter++;
                }
            }
            return counter;
        }
    }
    
    public void displayTripDetails(){
        System.out.println("Trip ID: " + id);
        System.out.println("Trip starting point: " + startPoint + " ----> " +"Trip ending point: " + endPoint);
        System.out.println("Trip price: " + price);
        System.out.println("Trip vehicle ID: " + vehicle.getId());
        System.out.println("Trip booking limit" + vehicle.getNumberOfSeats());
        System.out.println("Trip revenue: " + revenueGenerated);
        System.out.println("Trip starting Date: " + startDate + " ----> " +"Trip ending Date: " + endDate);
        if(mealAvailable){
            System.out.println("Meal Available: Yes");
        }
        else{
            System.out.println("Meal Available: No");
        }
        for(HashMap.Entry<Integer, Boolean> seat : seats.entrySet()){
            if(seat.getValue()){
                System.out.println("Seat Number " + seat.getKey() + ": is Empty" );
            }
            else{
                System.out.println("Seat Number " + seat.getKey() + ": is Occupied" );
            }
        }
        System.out.println("------------------------------------------------------------");
        
    }
    
}
