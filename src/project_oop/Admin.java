
package project_oop;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.lang.Integer;
import java.io.*;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Map.Entry;


public class Admin extends User implements Serializable {
    private HashMap<String, Receptionist> receptionists;
    

    public Admin(){
        super("admin", "admin", "11111", "admin");
        receptionists = new HashMap<>();
    }

    public HashMap<String, Receptionist> getReceptionists() {
        return receptionists;
    }
    
    
    // Managing Vehicles
    
    //add
    public void addVehicle(String id, String name, String category, int nOfSeats){
        boolean alreadyExists = false;
        for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
            if(id .equals(vehicle.getKey())){
                alreadyExists = true;
            }
        }
        if(!alreadyExists){
            Vehicle newVehicle = new Vehicle(id, name, category, nOfSeats);
            super.getVehicles().put(newVehicle.getId(), newVehicle);
        }
        else{
            System.out.println("a vehicle with this id already exists .... nothing changed");
        }
    }
    
    //edit methods
    public void editVehicleName(String id, String newName){
        super.getVehicles().get(id).setName(newName);
    }
    public void editVehicleCategory(String id,String newcategory){
        super.getVehicles().get(id).setCategory(newcategory);
    }
    public void editVehicleNOfSeats(String id, int newNOfSeats){
        super.getVehicles().get(id).setNumberOfSeats(newNOfSeats);
    }
    
    //remove
    public void removeVehicle(String id){
       super.getVehicles().remove(id);
    }
    
    //search methods
    public ArrayList<HashMap.Entry<String, Vehicle>> searchVehicleByID(String id){
        ArrayList<HashMap.Entry<String, Vehicle>> searchedVehicles = new ArrayList();
        if(super.getVehicles().containsKey(id)){
            searchedVehicles.add(new AbstractMap.SimpleEntry<String, Vehicle>(super.getVehicles().get(id).getId(), super.getVehicles().get(id)));
        }
        return searchedVehicles;
    }
    public ArrayList<HashMap.Entry<String, Vehicle>> searchVehicleByName(String name){
       ArrayList<HashMap.Entry<String, Vehicle>> searchedVehicles = new ArrayList();
       for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
           if(vehicle.getValue().getName().contains(name)){
               searchedVehicles.add(vehicle);
           }
       }
       return searchedVehicles;
    }
    public ArrayList<HashMap.Entry<String, Vehicle>> searchVehicleByCategory(String category){
       ArrayList<HashMap.Entry<String, Vehicle>> searchedVehicles = new ArrayList();
       for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
           if(vehicle.getValue().getCategory().equals(category)){
               searchedVehicles.add(vehicle);
           }
       }
       return searchedVehicles;
    }
    public ArrayList<HashMap.Entry<String, Vehicle>> searchVehicleByTrips(int minNOfTrips, int maxNOfTrips){
       ArrayList<HashMap.Entry<String, Vehicle>> searchedVehicles = new ArrayList();
       for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
           if((vehicle.getValue().getTrips().size() >= minNOfTrips) && (vehicle.getValue().getTrips().size() <= maxNOfTrips)){
               searchedVehicles.add(vehicle);
           }
       }
       return searchedVehicles;
    }
    public ArrayList<HashMap.Entry<String, Vehicle>> searchVehicleByNOfSeats(int nOfSeats){
        ArrayList<HashMap.Entry<String, Vehicle>> searchedVehicles = new ArrayList();
        for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
            if(vehicle.getValue().getNumberOfSeats() == nOfSeats){
                searchedVehicles.add(vehicle);
            }
        }
        return searchedVehicles;
    }
    
    //Number of Trips Over a Specific Period of Time
    public int nOfTripsOverTime(String id, Date startDate, Date endDate){
        //Handel Exceptions Later
        int tripCounter = 0;
        for(HashMap.Entry<String, Trip> trip : super.getVehicles().get(id).getTrips().entrySet()){
           if(startDate.compareTo(trip.getValue().getStartDate()) <= 0 && endDate.compareTo(trip.getValue().getEndDate()) >=0){
               tripCounter++;
           } 
        }
        System.out.println("number of Trips from " + startDate + " ----> " + endDate + " : " + tripCounter);
        System.out.println("---------------------------------------------");
        return tripCounter;
    }
    
    //Number of Bookings Over a Specific Period of Time
    public int nOfBookingsForVehicleOverTime(String id, Date startDate, Date endDate){
        //Handel Exceptions Later
        int bookingCounter = 0;
        for(HashMap.Entry<String,Trip> trip : super.getVehicles().get(id).getTrips().entrySet()){
            for(HashMap.Entry<String, Booking> booking : trip.getValue().getBookings().entrySet()){
                if((startDate.compareTo(booking.getValue().getBookingDate()) <= 0) && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0)){
                    bookingCounter++;
                }   
            }
        }
        System.out.println("number of bookings from "+ startDate+" ----> "+endDate + " : " +bookingCounter);
        System.out.println("---------------------------------------------");
        return bookingCounter;
    }
    
    //Most Booked Over a Specific Period of Time
    public String mostBookedVehicleOverTime(Date startDate,Date endDate){
        //Handel Exceptions Later
        String maxBookedVehicleID = "-1";
        int currentMaxBookings=0;
       for(HashMap.Entry<String,Vehicle> vehicle: super.getVehicles().entrySet()){
           int bookingCounter = 0;
           for(HashMap.Entry<String,Trip> trip : vehicle.getValue().getTrips().entrySet()){
              for(HashMap.Entry<String, Booking> booking : trip.getValue().getBookings().entrySet()){
                  if((startDate.compareTo(booking.getValue().getBookingDate()) <= 0) && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0)){
                    bookingCounter++;
                  }
                }
           }
           if(bookingCounter > currentMaxBookings){
               currentMaxBookings = bookingCounter;
               maxBookedVehicleID = vehicle.getKey();
           }
       } 
       String output = new String("the most booked vehicle ID from: " + startDate + " ----> " + endDate + " Is : " + maxBookedVehicleID + "\n" + "the max number of booking from : " + startDate + " ----> " + endDate + " Is : " + currentMaxBookings);
       return output;
    }
    
    //Most Revenue Generating Over a Specific Period of Time
    public String mostRevenueGeneratingVehicleOverTime(Date startDate,Date endDate ){
        //Handel Exceptions Later
        double maxRevenueGenerated = 0;
        String maxRevenueGeneratingVehicleID = "-1";
        for(HashMap.Entry<String, Vehicle> vehicle : super.getVehicles().entrySet()){
            int revenueGenerated = 0;
            for(HashMap.Entry<String, Trip> trip : vehicle.getValue().getTrips().entrySet()){
                for(HashMap.Entry<String, Booking> booking : trip.getValue().getBookings().entrySet()){
                    if((startDate.compareTo(booking.getValue().getBookingDate()) <= 0) && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0)){
                        revenueGenerated += booking.getValue().getPaymentAmount();
                    }
                }
            }
            if(revenueGenerated > maxRevenueGenerated){
                maxRevenueGenerated = revenueGenerated;
                maxRevenueGeneratingVehicleID = vehicle.getKey();
            }
        }
        String output = new String("the most revenue vehicle ID from: " + startDate + " ----> " + endDate + " is : " + maxRevenueGeneratingVehicleID + "\n" + "the max revenue generated from : " + startDate + " ----> " + endDate + " is : "  + maxRevenueGenerated);
        return output;
    }
    
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    //Manage Trips
    //add
    public void addTrip(String id, double price, String startPoint, String endPoint, String vehicleID, Date startDate, Date endDate, boolean mealAvailable){
        boolean alreadyExists = false;
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if(id.equals(trip.getKey())){
                alreadyExists = true;
            }
        }
        if(!alreadyExists){
            Trip newTrip = new Trip(id, price, startPoint, endPoint, super.getVehicles().get(vehicleID), startDate, endDate, mealAvailable);
            super.getTrips().put(newTrip.getId(), newTrip);
            super.getVehicles().get(vehicleID).getTrips().put(id, newTrip);
        }
        else{
            System.out.println("a trip with this id already exists .... nothing changed");
        }
    }
    
    //edit methodsz
    public void editTripsStartPoint(String id,String newStartPoint){
        super.getTrips().get(id).setStartPoint(newStartPoint);
    }
    public void editTripsEndPoint(String id,String newEndPoint){
        super.getTrips().get(id).setEndPoint(newEndPoint);
    }
    public void editTripPrice(String id,double newPrice){
        super.getTrips().get(id).setPrice(newPrice);
    }
    public void editTripVehicle(String id, String vehicleID){
        super.getVehicles().get(super.getTrips().get(id).getVehicle().getId()).getTrips().remove(super.getTrips().get(id).getId());
        super.getTrips().get(id).setVehicle(super.getVehicles().get(vehicleID));
        super.getVehicles().get(vehicleID).getTrips().put(super.getTrips().get(id).getId(), super.getTrips().get(id));
    }
    public void editTripMealAvailability(String id, boolean newMealChoice){
        super.getTrips().get(id).setMealAvailable(newMealChoice);
    }  
    public void editTripStartDate(String id,Date newStartDate){
        super.getTrips().get(id).setStartDate(newStartDate);
    }
    public void editTripEndDate(String id,Date newEndDate){
        super.getTrips().get(id).setEndDate(newEndDate);
    }
    
    //remove
    public void removeTrip(String id){
        super.getVehicles().get(super.getTrips().get(id).getVehicle().getId()).getTrips().remove(id);
        super.getTrips().remove(id);
    }
    
    //search methods
    public ArrayList<Map.Entry<String, Trip>> searchTripByID(String id){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        if(super.getTrips().containsKey(id)){
            searchedTrips.add(new AbstractMap.SimpleEntry<String, Trip>(super.getTrips().get(id).getId(), super.getTrips().get(id)));
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByStartpoint(String startPoint){
      ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
      for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
          if(trip.getValue().getStartPoint().contains(startPoint)){
              searchedTrips.add(trip);
           }
        }
      return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByEndPoint(String endPoint){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
          if(trip.getValue().getEndPoint().contains(endPoint)){
              searchedTrips.add(trip);
           }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> SearchTripByPrice(double minPrice, double maxPrice){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if((trip.getValue().getPrice() >= minPrice) && (trip.getValue().getPrice() <= maxPrice)){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByVehicle(String vehicleID){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if(trip.getValue().getVehicle().getId().equals(vehicleID)){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByMealAvailability(boolean availabilitySearchChoice){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if(trip.getValue().isMealAvailable() == availabilitySearchChoice){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByDate(Date startDate, Date endDate){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if((startDate.compareTo(trip.getValue().getStartDate()) <= 0) && (endDate.compareTo(trip.getValue().getEndDate()) >= 0)){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByNumberOfSeatsRemaining(int min, int max){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if(((trip.getValue().getVehicle().getNumberOfSeats() - trip.getValue().getBookings().size()) >= min) && ((trip.getValue().getVehicle().getNumberOfSeats() - trip.getValue().getBookings().size()) <= max)){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    public ArrayList<Map.Entry<String, Trip>> searchTripByNumberOfBookings(int min, int max){
        ArrayList<Map.Entry<String, Trip>> searchedTrips = new ArrayList();
        for(HashMap.Entry<String, Trip> trip : super.getTrips().entrySet()){
            if(trip.getValue().getBookings().size() >= min && trip.getValue().getBookings().size() <= max){
                searchedTrips.add(trip);
            }
        }
        return searchedTrips;
    }
    
    //number of bookings of a trip over a specific period of time
    public void nOfBookingForTripOverTime(String id, Date startDate, Date endDate){
        int bookingCounter = 0;
        for(HashMap.Entry<String, Booking> booking : super.getTrips().get(id).getBookings().entrySet()){
            if((startDate.compareTo(booking.getValue().getBookingDate())) <= 0 && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0)){
                    bookingCounter++;
                }
            }
        System.out.println("number of bookings from "+ startDate+" ----> "+endDate + " : " +bookingCounter);
        System.out.println("---------------------------------------------");
    }
    
    //number of bookings over a specific period of time
    public String mostBookedTripOverTime(Date startDate, Date endDate ){
        String maxBookedTripID = "-1";
        int currentMaxBookings = 0;
        for(HashMap.Entry<String,Trip> trip : super.getTrips().entrySet()){
            int bookingCounter=0;
            for(HashMap.Entry<String,Booking> booking : trip.getValue().getBookings().entrySet()){
                 if((startDate.compareTo(booking.getValue().getBookingDate())) <= 0 && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0))   {
                    bookingCounter++;
                }
            }
            if(bookingCounter > currentMaxBookings){
                currentMaxBookings = bookingCounter;
                maxBookedTripID = trip.getKey();
            }
        }
        String output = new String("the most booked trip ID from: " + startDate + " ----> " + endDate + " : " + maxBookedTripID + "\n" + "the max number of trips booked from : " + startDate + " ----> " + endDate + " : " + currentMaxBookings);
        return output;
    }
    
    //most revenue generating trip over a specific period of time
    public String mostRevenueGeneratingTripOverTime(Date startDate,Date endDate){
        double maxRevenueGenerated = 0;
        String maxRevenueGeneratingTripID = "-1";
        for(HashMap.Entry<String,Trip>trip : super.getTrips().entrySet()){
         int revenueGenerated = 0;
             for(HashMap.Entry<String,Booking>booking : trip.getValue().getBookings().entrySet()){
                 if((startDate.compareTo(booking.getValue().getBookingDate()) <= 0) && (endDate.compareTo(booking.getValue().getBookingDate()) >= 0)){
                        revenueGenerated += booking.getValue().getPaymentAmount();
                    }
                }
             if(revenueGenerated > maxRevenueGenerated){
                maxRevenueGenerated = revenueGenerated;
                maxRevenueGeneratingTripID = trip.getKey();
            }
        }
        String output = new String("the most revenue trip ID from: " + startDate + " ----> " + endDate + " : " + maxRevenueGeneratingTripID + "\n" + "the max revenue generated from : " + startDate + " ----> " + endDate + " : " + maxRevenueGenerated);
        return output;
    }
    
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    
    //Managing Users
    //Add Users
    public void addGuest(String id, String username, String password, String name){
        boolean alreadyExists = false;
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(id.equals(guest.getKey())){
                alreadyExists = true;
            }
        }
        if(!alreadyExists){
            Guest newGuest = new Guest(id, username, password, name);
            super.getGuests().put(newGuest.getId(), newGuest);
        }
        else{
            System.out.println("a guest with this id already exists .... nothing changed");
        }
    }
    public void addReceptionist(String id, String username, String password, String name){
        boolean alreadyExists = false;
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            if(id.equals(receptionist.getKey())){
                alreadyExists = true;
            }
        }
        if(!alreadyExists){
            Receptionist newReceptionist = new Receptionist(id, username, password, name);
            receptionists.put(newReceptionist.getId(), newReceptionist);
        }
        else{
            System.out.println("a receptionist with this id already exists .... nothing changed");
        }
    }
    
    //Edit attributes
    //guest
    public void editGuestUsername(String id, String newUsername){
        super.getGuests().get(id).setUsername(newUsername);
    }
    public void editGuestPassword(String id, String newPassword){
        super.getGuests().get(id).setPassword(newPassword);
    }
    public void editGuestName(String id, String newName){
        super.getGuests().get(id).setName(newName);
    }
    //Receptionist
    public void editReceptionistUsername(String id, String newUsername){
        receptionists.get(id).setUsername(newUsername);
    }
    public void editReceptionistPassword(String id, String newPassword){
        receptionists.get(id).setPassword(newPassword);
    }
    public void editReceptionistsName(String id, String newName){
        receptionists.get(id).setName(newName);
    }
    
    //Remove Users
    public void removeGuest(String id){
        super.getGuests().remove(id);
    }
    public void removeReceptionist(String id){
        receptionists.remove(id);
    }
    
    //Search Methods
    //Guest
    public ArrayList<Map.Entry<String , Guest>> searchGuestByID(String id){
          ArrayList<Map.Entry<String , Guest>> searchedGuests = new ArrayList();
         if(super.getGuests().containsKey(id)){
            searchedGuests.add(new AbstractMap.SimpleEntry<String, Guest>(super.getGuests().get(id).getId(), super.getGuests().get(id)));
        }
        return searchedGuests;
    }
    public ArrayList<Map.Entry<String , Guest>> searchGuestByUsername(String username){
        ArrayList<Map.Entry<String , Guest>> searchedGuests = new ArrayList();
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getUsername().contains(username)){
                searchedGuests.add(guest);
            }
        }
        return searchedGuests;
    }
    public ArrayList<Map.Entry<String , Guest>> searchGuestByPassword(String password){
        ArrayList<Map.Entry<String , Guest>> searchedGuests = new ArrayList();
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getPassword().contains(password)){
                searchedGuests.add(guest);
            }
        }
        return searchedGuests;
    }
    public ArrayList<Map.Entry<String , Guest>> searchGuestByName(String name){
        ArrayList<Map.Entry<String , Guest>> searchedGuests = new ArrayList();
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getName().contains(name)){
                searchedGuests.add(guest);
            }
        }
        return searchedGuests;
    }
    public ArrayList<Map.Entry<String, Guest>> searchGuestByNumberOfBookings(int min, int max){
        ArrayList<Map.Entry<String, Guest>> searchedGuests = new ArrayList();
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getBookings().size() >= min && guest.getValue().getBookings().size() <= max){
                searchedGuests.add(guest);
            }
        }
        return searchedGuests;
    }
    public ArrayList<Map.Entry<String, Guest>> searchGuestByRevenueGenerated(double min, double max){
        ArrayList<Map.Entry<String, Guest>> searchedGuests = new ArrayList();
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getRevenueGenerated() >= min && guest.getValue().getRevenueGenerated() <= max){
                searchedGuests.add(guest);
            }
        }
        return searchedGuests;
    }
    
    //Receptionist
 
    public ArrayList<Map.Entry<String , Receptionist>> searchReceptionistByID(String id){
        ArrayList<Map.Entry<String , Receptionist>> searchReceptionists = new ArrayList();
         if(receptionists.containsKey(id)){
            searchReceptionists.add(new AbstractMap.SimpleEntry<String, Receptionist>(receptionists.get(id).getId(), receptionists.get(id)));
        }
        receptionists.get(id).displayInfo();
        return searchReceptionists;
    }
    public ArrayList<Map.Entry<String , Receptionist>> searchReceptionistByUsername(String username){
        ArrayList<HashMap.Entry<String, Receptionist>> searchedReceptionist = new ArrayList();
       for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
           if(receptionist.getValue().getUsername().contains(username)){
               searchedReceptionist.add(receptionist);
           }
       }
       return searchedReceptionist;
    }
    public ArrayList<Map.Entry<String , Receptionist>> searchReceptionistByPassword(String password){
       ArrayList<HashMap.Entry<String, Receptionist>> searchedReceptionist = new ArrayList();
       for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
           if(receptionist.getValue().getPassword().contains(password)){
               searchedReceptionist.add(receptionist);
           }
       }
       return searchedReceptionist;
    }
    public ArrayList<Map.Entry<String , Receptionist>> searchReceptionistByName(String name){
        ArrayList<HashMap.Entry<String, Receptionist>> searchedReceptionist = new ArrayList();
       for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
           if(receptionist.getValue().getName().contains(name)){
               searchedReceptionist.add(receptionist);
           }
       }
       return searchedReceptionist;
    }
    public ArrayList<Map.Entry<String, Receptionist>> searchReceptionistByNumberOfBookings(int min, int max){
        ArrayList<Map.Entry<String, Receptionist>> searchedreceptionists = new ArrayList();
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            if(receptionist.getValue().getBookings().size() >= min && receptionist.getValue().getBookings().size() <= max){
                searchedreceptionists.add(receptionist);
            }
        }
        return searchedreceptionists;
    }
    public ArrayList<Map.Entry<String, Receptionist>> searchReceptionistByRevenueGenerated(double min, double max){
        ArrayList<Map.Entry<String, Receptionist>> searchedReceptionist = new ArrayList();
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            if(receptionist.getValue().getRevenueGenerated() >= min && receptionist.getValue().getRevenueGenerated() <= max){
                searchedReceptionist.add(receptionist);
            }
        }
        return searchedReceptionist;
    }
    
    //receptionist methods    
    //receptionist with the max number of bookings and their info
    public String receptionistWithMaxBookings(){
        int currentMaxBookings = 0;
        String currentMaxBookingsReceptionistID = "-1";
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            if(receptionist.getValue().getBookings().size() > currentMaxBookings){
                currentMaxBookings = receptionist.getValue().getBookings().size();
                currentMaxBookingsReceptionistID = receptionist.getKey();
            }
        }
        if(currentMaxBookingsReceptionistID.length() == 5){
            return receptionists.get(currentMaxBookingsReceptionistID).displayInfo();
        }
        else{
            return new String("No Receptionist Has Made Any Bookings !");
        }
    }
    //Receptionist With Max Revenue
    public String receptionistWithMaxRevenue(){
        double currentMaxRevenue = 0;
        String currentMaxRevenueReceptionistID = "-1";
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            if(receptionist.getValue().getRevenueGenerated() > currentMaxRevenue){
                currentMaxRevenue = receptionist.getValue().getRevenueGenerated();
                currentMaxRevenueReceptionistID = receptionist.getKey();
            }
        }
        if(currentMaxRevenueReceptionistID.length() == 5){
            return receptionists.get(currentMaxRevenueReceptionistID).displayInfo();
        }
        else{
            return new String("No Receptionist Has Mad Any Revenue !");
        }
    }
    
    //guest methods
    //guest with the max number of bookings and their info
    public String GuestWithMaxBookings(){
        int currentMaxBookings = 0;
        String currentMaxBookingsGuestID = "-1";
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getBookings().size() > currentMaxBookings){
                currentMaxBookings = guest.getValue().getBookings().size();
                currentMaxBookingsGuestID = guest.getKey();
            }
        }
        if(currentMaxBookingsGuestID.length() == 5){
            return super.getGuests().get(currentMaxBookingsGuestID).displayInfo();
        }
        else{
            return new String("No Guest Has Made Any Bookings !");
        }
    }
    
    //guest with the maximum revenue and their info
    public String  GuestWithMaxRevenue(){
        double cuurentMaxRevenue = 0;
        String cuurentMaxRevenueGuestID = "-1";
        for(HashMap.Entry<String, Guest> guest : super.getGuests().entrySet()){
            if(guest.getValue().getRevenueGenerated() > cuurentMaxRevenue){
                cuurentMaxRevenue = guest.getValue().getRevenueGenerated();
                cuurentMaxRevenueGuestID = guest.getKey();
            }
        }
        if(cuurentMaxRevenueGuestID.length() == 5){
            return super.getGuests().get(cuurentMaxRevenueGuestID).displayInfo();
        }
        else{
            return new String("No Guest Has Generated Any Revenue !");
        }
    }
    
    //view any booking's details
    public void viewBookingDetails(){
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            for(HashMap.Entry<String, Booking> booking : receptionist.getValue().getBookings().entrySet()){
                booking.getValue().viewBookingDetails();
            }
        }
    }
    
    //avarage/total revenue overall
    public void getAvarageRevenue(){
        double totalRevenue = 0;
        int totalNumberOfBookings = 0;
        for(HashMap.Entry<String, Receptionist> receptionist : receptionists.entrySet()){
            for(HashMap.Entry<String, Booking> booking : receptionist.getValue().getBookings().entrySet()){
                totalRevenue += booking.getValue().getPaymentAmount();
                totalNumberOfBookings++;
            }
        }
        double avarageRevenue = totalRevenue / totalNumberOfBookings;
        // print the shit here ya boody!!!!!!!
        System.out.println("the total revenue equals: " + totalRevenue );
        System.out.println("the total number of booking equals: " + totalNumberOfBookings );
        System.out.println("----------------------------------");
    }
    
    //Save Method
    public void save(){
        try{
            File adminFile = new File("adminFile.txt");
            adminFile.delete();
            ObjectOutputStream adminOOS = new ObjectOutputStream(new FileOutputStream("adminFile.txt"));
            adminOOS.writeObject(this);
            adminOOS.close();
            File tripsFile = new File("tripsFile.txt");
            File guestsFile = new File("guestsFile.txt");
            File vehiclesFile = new File("vehiclesFile.txt");
            tripsFile.delete();
            guestsFile.delete();
            vehiclesFile.delete();
            ObjectOutputStream tripsOOS = new ObjectOutputStream(new FileOutputStream("tripsFile.txt"));
            ObjectOutputStream guestsOOS = new ObjectOutputStream(new FileOutputStream("guestsFile.txt"));
            ObjectOutputStream vehiclesOOS = new ObjectOutputStream(new FileOutputStream("vehiclesFile.txt"));
            tripsOOS.writeObject(super.getTrips());
            guestsOOS.writeObject(super.getGuests());
            vehiclesOOS.writeObject(super.getVehicles());
            tripsOOS.close();
            guestsOOS.close();
            vehiclesOOS.close();
            System.out.println("Saved Successfully");
        }
        catch(Exception e){
            System.out.println("dah hena");
            e.printStackTrace();
        }
    }
}