package project_oop;
import javafx.scene.image.Image;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.lang.Integer;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.text.*;
import java.util.Scanner;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.util.Optional;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.collections.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import java.util.*;
import javafx.beans.binding.Bindings;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.util.Callback;
import javafx.util.Pair;
import java.time.*;
import java.util.stream.Collectors;
import javafx.beans.*;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.scene.layout.Region;
import javafx.stage.WindowEvent;

    

public class Project_oop extends Application{
    public static boolean isNumeric(String strNum) {
        if (strNum == null) {
            return false;
        }
        try {
            int x = Integer.parseInt(strNum);
        } catch (NumberFormatException nfe) {
            return false;
    }
    return true;
}
    public static boolean isNumericDouble(String strNum) {
        if (strNum == null) {
            return false;
        }
        try {
            double x = Double.parseDouble(strNum);
        } catch (NumberFormatException nfe) {
            return false;
    }
    return true;
}
    
    //admin management buttons menues
    //manage Vehicles
    public void manageVehiclesMenue(Stage primaryStage, Admin admin){
         
         //4kl al from
         //border 
         BorderPane managingVehicleBorder = new BorderPane();
         managingVehicleBorder.setStyle("-fx-background-color: #333333;");
         //left grid
         GridPane managingVehicleGrid = new GridPane();
         managingVehicleGrid.setPadding(new Insets(25, 25, 25, 25));
         managingVehicleGrid.setAlignment(Pos.TOP_LEFT);
         managingVehicleGrid.setVgap(10);
         managingVehicleGrid.setHgap(10);
         managingVehicleGrid.setStyle("-fx-background-color: #333333;");
         
         //top grid
         GridPane managingVehicleGridSearch =  new GridPane();
         managingVehicleGridSearch.setVgap(100 );
         managingVehicleGridSearch.setHgap(100);
         managingVehicleGridSearch.setPadding(new Insets(5, 5, 5, 5));
         managingVehicleGridSearch.setAlignment(Pos.TOP_CENTER);

         
        //labels
         
         Label adminNameLabel = new Label("Name: "+admin.getName());
         Label adminIDLabel = new Label("ID: "+admin.getId());
         adminNameLabel.setStyle("-fx-text-fill: #FFFFFF;");
         adminIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
         
         //left grid Buttons
         Button mostBookedVehicleOverTimeButton = new Button("Most Booked Vehicle / Time");
         Button mostRevenueGeneratingVehicleOverTimeButton = new Button("Most Revenue Generating Vehicle / Time");
         Button backButton = new Button("<- Back");
         backButton.setScaleX(1.35);
         backButton.setScaleY(1.1);
         
         mostBookedVehicleOverTimeButton.setOnAction(eh -> {
                    Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForMostBookedVehicleOverTime = new Dialog<>();
                    dialogForMostBookedVehicleOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForMostBookedVehicleOverTime.setTitle("Most Booked Vehicle Over Time");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForMostBookedVehicleOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForMostBookedVehicleOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                    dialogForMostBookedVehicleOverTime.getDialogPane().setContent(gridPane);
                    dialogForMostBookedVehicleOverTime.showAndWait();
                            Date startDate = new Date();
                            startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                            Date endDate = new Date();
                            endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                        
                            Alert MostBookedVehicleAlert = new Alert(AlertType.INFORMATION, "the Most Booked Vehicle Details Are : \n " + admin.mostBookedVehicleOverTime(startDate, endDate));
                            MostBookedVehicleAlert.setHeaderText("Result :");
                            MostBookedVehicleAlert.setTitle("Most Booked Vehicle Over Time");
                            MostBookedVehicleAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                            MostBookedVehicleAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                            MostBookedVehicleAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                            MostBookedVehicleAlert.showAndWait();
                });
         mostRevenueGeneratingVehicleOverTimeButton.setOnAction(eh -> {
             Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForMostRevenueGeneratingVehicleOverTime = new Dialog<>();
                    dialogForMostRevenueGeneratingVehicleOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForMostRevenueGeneratingVehicleOverTime.setTitle("Most Revenue Generating Vehicle Over Time");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForMostRevenueGeneratingVehicleOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                    
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForMostRevenueGeneratingVehicleOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                    dialogForMostRevenueGeneratingVehicleOverTime.getDialogPane().setContent(gridPane);
                    dialogForMostRevenueGeneratingVehicleOverTime.showAndWait();
                    
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    Alert MostRevenueVehicleAlert = new Alert(AlertType.INFORMATION, "the Most Revenue Generating Vehicle Details Are : \n " + admin.mostRevenueGeneratingVehicleOverTime(startDate, endDate));
                    MostRevenueVehicleAlert.setHeaderText("Result :");
                    MostRevenueVehicleAlert.setTitle("Most Booked Vehicle Over Time");
                    MostRevenueVehicleAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                    MostRevenueVehicleAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    MostRevenueVehicleAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    MostRevenueVehicleAlert.showAndWait();
         });
         backButton.setOnAction(eh -> {
             adminForm(primaryStage, admin);
         });
         
        //tabel 
        
        ObservableList<Map.Entry<String, Vehicle>> items = FXCollections.observableArrayList(admin.getVehicles().entrySet());
        TableView<HashMap.Entry<String, Vehicle>> vehicleTableView = new TableView(items);
        vehicleTableView.setEditable(true);
        
        TableColumn<Map.Entry<String, Vehicle>, String> vehicleIdColumn = new TableColumn<>("Key");
        vehicleIdColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String> vehicle) {
                return new SimpleStringProperty(vehicle.getValue().getKey());
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, String> vehicleNameColumn = new TableColumn<>("Name");
        vehicleNameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String> vehicle) {
                return new SimpleStringProperty(vehicle.getValue().getValue().getName());
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, String> vehicleCategoryColumn = new TableColumn<>("Category");
        vehicleCategoryColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, String> vehicle) {
                return new SimpleStringProperty(vehicle.getValue().getValue().getCategory());
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, Integer> vehicleNumberOfSeatsColumn = new TableColumn<>("Number Of Seats");
        vehicleNumberOfSeatsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer>, ObservableValue<Integer>>(){
            @Override
            public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer> vehicle) {
                return new ReadOnlyObjectWrapper<Integer>(vehicle.getValue().getValue().getNumberOfSeats());
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, Integer> vehicleNumberOfTripsColumn = new TableColumn<>("Number Of Trips");
        vehicleNumberOfTripsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer>, ObservableValue<Integer>>(){
            @Override
            public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer> vehicle) {
                return new ReadOnlyObjectWrapper<Integer>(vehicle.getValue().getValue().getTrips().size());
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, Integer> vehicleNumberOfBookingsColumn = new TableColumn<>("Number Of Bookings");
        vehicleNumberOfBookingsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer>, ObservableValue<Integer>>(){
            @Override
            public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Integer> vehicle) {
                int bookingCounter = 0;
                for(HashMap.Entry<String, Trip> trip : admin.getTrips().entrySet()){
                    if(vehicle.getValue().getValue().getTrips().containsKey(trip.getKey())){
                        bookingCounter += trip.getValue().getBookings().size();
                    }
                }
                return new ReadOnlyObjectWrapper<Integer>(bookingCounter);
            }
        });
        
        TableColumn<Map.Entry<String, Vehicle>, Double> vehicleRevenueGeneratedColumn = new TableColumn<>("Revenue Generated");
        vehicleRevenueGeneratedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Double>, ObservableValue<Double>>(){
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Vehicle>, Double> vehicle) {
                double revenueGenerated = 0;
                for(HashMap.Entry<String, Trip> trip : vehicle.getValue().getValue().getTrips().entrySet()){
                    revenueGenerated += trip.getValue().getRevenueGenerated();
                }
                return new ReadOnlyObjectWrapper<Double>(revenueGenerated);
            }
        });
        
        vehicleTableView.getColumns().addAll(vehicleIdColumn, vehicleNameColumn, vehicleCategoryColumn, vehicleNumberOfSeatsColumn, vehicleNumberOfTripsColumn, vehicleNumberOfBookingsColumn, vehicleRevenueGeneratedColumn);
        
        vehicleTableView.setScaleX(1);
        vehicleTableView.setScaleY(1);
        vehicleTableView.setScaleZ(1);
        
        vehicleTableView.setPlaceholder(new Label("No Vehicles To Show."));
        
        //Tbale context menu Code
        vehicleTableView.setRowFactory(new Callback<TableView<HashMap.Entry<String, Vehicle>>, TableRow<HashMap.Entry<String, Vehicle>>>(){
            @Override
            public TableRow<HashMap.Entry<String, Vehicle>> call(TableView<HashMap.Entry<String, Vehicle>> tableView){
                TableRow<HashMap.Entry<String, Vehicle>> row = new TableRow<>();
                
                ContextMenu rowMenu = new ContextMenu();
                //Menu Items 
                MenuItem editItemName = new MenuItem("Edit Name");
                MenuItem editItemCategory = new MenuItem("Edit Category");
                MenuItem editItemNumOfSeats = new MenuItem("Edit Number Of Seats");
                MenuItem removeItem = new MenuItem("Remove");
                MenuItem nOfTripsOverTime = new MenuItem("Number Of Trips Over A Specific Period Of Time");
                MenuItem nOfBookingsOverTime = new MenuItem("Number Of Bookings Over A Specific Period Of Time");
                
                //handle the events for these buttons here
                editItemName.setOnAction(eh -> {
                    TextInputDialog changeVehicleNameDialogBox = new TextInputDialog("Please Enter The New Vehicle Name : ");
                    changeVehicleNameDialogBox.setHeaderText("Change Vehicle Name");
                    changeVehicleNameDialogBox.setTitle("Change Vehicle Name");
                    changeVehicleNameDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeVehicleNameDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    changeVehicleNameDialogBox.showAndWait();
                    if(changeVehicleNameDialogBox.getEditor().getText() != null && !changeVehicleNameDialogBox.getEditor().getText().isEmpty() && !changeVehicleNameDialogBox.getEditor().getText().isBlank() && !changeVehicleNameDialogBox.getEditor().getText().toString().equals("Please Enter The New Vehicle Name : ")){
                        admin.editVehicleName(row.getItem().getKey(), changeVehicleNameDialogBox.getEditor().getText().toString());
                        admin.save();
                        vehicleTableView.refresh();
                    }
                });
                editItemCategory.setOnAction(eh -> {
                    ArrayList<String> categoeies = new ArrayList();
                    categoeies.add("Bus");
                    categoeies.add("Mini Bus");
                    categoeies.add("Super Jet");
                    categoeies.add("Private Car");
                    ChoiceDialog  changeVehicleCategoryDialogBox = new ChoiceDialog();
                    changeVehicleCategoryDialogBox.getItems().addAll(categoeies);
                    changeVehicleCategoryDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeVehicleCategoryDialogBox.showAndWait();
                    if(changeVehicleCategoryDialogBox.getSelectedItem() != null){
                        admin.editVehicleCategory(row.getItem().getKey(), changeVehicleCategoryDialogBox.getSelectedItem().toString());
                        admin.save();
                        vehicleTableView.refresh();
                    }
                });
                editItemNumOfSeats.setOnAction(eh -> {
                    TextInputDialog changeVehicleNumOfSeatsDialogBox = new TextInputDialog("Please Enter The New Vehicle Number Of Seats : ");
                    changeVehicleNumOfSeatsDialogBox.setHeaderText("Change Vehicle Number Of Seats");
                    changeVehicleNumOfSeatsDialogBox.setTitle("Change Vehicle Number Of Seats");
                    changeVehicleNumOfSeatsDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeVehicleNumOfSeatsDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    changeVehicleNumOfSeatsDialogBox.showAndWait();
                    if(changeVehicleNumOfSeatsDialogBox.getEditor().getText() != null && isNumeric(changeVehicleNumOfSeatsDialogBox.getEditor().getText().toString())){
                        admin.editVehicleNOfSeats(row.getItem().getKey(), Integer.parseInt(changeVehicleNumOfSeatsDialogBox.getEditor().getText().toString()));
                        admin.save();
                        vehicleTableView.refresh();
                    }
                });
                removeItem.setOnAction(eh -> {
                    if(row.getItem().getValue().getTrips().size() == 0){
                        admin.removeVehicle(row.getItem().getKey());
                        admin.save();
                        vehicleTableView.setItems(FXCollections.observableArrayList(admin.getVehicles().entrySet()));
                    }
                    else{
                        Alert removeVehicleAlert = new Alert(AlertType.ERROR, "Please Make Sure That The Vehicle Isn't Currently Used For Any Trips");
                        removeVehicleAlert.setTitle("Please Make Sure That The Vehicle Isn't Currently Used For Any Trips");
                        removeVehicleAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                        removeVehicleAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        removeVehicleAlert.showAndWait();
                    }
                });
                nOfTripsOverTime.setOnAction(eh -> {
                    Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForNumOfTripsOverTime = new Dialog<>();
                    dialogForNumOfTripsOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                    dialogForNumOfTripsOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForNumOfTripsOverTime.setTitle("Numer Of Trips Over A Specific Period Of Time");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForNumOfTripsOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForNumOfTripsOverTime.getDialogPane().setContent(gridPane);
                    dialogForNumOfTripsOverTime.showAndWait();
                    
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    Alert numOfTripsAlert = new Alert(AlertType.INFORMATION, ("The Number of Trips for This Vehicle of ID (" + row.getItem().getKey() + ") From (" + startDate.toString() + ") To (" + endDate.toString() + ") Is : " + Integer.toString(admin.nOfTripsOverTime(row.getItem().getKey(), startDate, endDate))));
                    numOfTripsAlert.setHeaderText("Result :");
                    numOfTripsAlert.setTitle("Number Of Trips Over Time");
                    numOfTripsAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    numOfTripsAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    numOfTripsAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                    numOfTripsAlert.showAndWait();
                });
                nOfBookingsOverTime.setOnAction(eh -> {
                    Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForNumOfBookingsOverTime = new Dialog<>();
                    dialogForNumOfBookingsOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForNumOfBookingsOverTime.setTitle("Numer Of Bookings Over A Specific Period Of Time");
                    dialogForNumOfBookingsOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForNumOfBookingsOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForNumOfBookingsOverTime.getDialogPane().setContent(gridPane);
                    dialogForNumOfBookingsOverTime.showAndWait();
                    
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    Alert numOfBookingsAlert = new Alert(AlertType.INFORMATION, ("The Number of Bookings for This Vehicle of ID (" + row.getItem().getKey() + ") From (" + startDate.toString() + ") To (" + endDate.toString() + ") Is : " + Integer.toString(admin.nOfBookingsForVehicleOverTime(row.getItem().getKey(), startDate, endDate))));
                    numOfBookingsAlert.setHeaderText("Result :");
                    numOfBookingsAlert.setTitle("Number Of Bookings Over Time");
                    numOfBookingsAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                    numOfBookingsAlert.showAndWait();
                });
                
                rowMenu.getItems().addAll(editItemName, editItemCategory, editItemNumOfSeats, removeItem, nOfTripsOverTime, nOfBookingsOverTime);
                
                row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                return row;
            }
        });
        
        
        
        //search stuff
        Button showOriginalListButton = new Button("Original List");
        Button searchButton = new Button("Search"); 
        Button addVehicleButton = new Button("Add Vehicle");
        searchButton.setPrefWidth(100);
        showOriginalListButton.setPrefWidth(100);
        
        ArrayList<String> vehicleSearchFields = new ArrayList();
        vehicleSearchFields.add("ID");
        vehicleSearchFields.add("Name");
        vehicleSearchFields.add("Category");
        vehicleSearchFields.add("Number Of Seats");
        vehicleSearchFields.add("Number Of Trips");
        ComboBox searchCB = new ComboBox(FXCollections.observableArrayList(vehicleSearchFields));
        searchCB.setPromptText("Search By...");
        
        //search Button
        searchButton.setOnAction(er->{
            if(searchCB.getValue() != null){
                switch(searchCB.getValue().toString()){
                    case "ID" :
                        TextInputDialog idSearchDialogBox = new TextInputDialog("Please Enter A Vehicle ID : ");
                        idSearchDialogBox.setHeaderText("Search By ID");
                        idSearchDialogBox.setTitle("Search By ID");
                        idSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        idSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> idResult = idSearchDialogBox.showAndWait();
                        if(idResult.isPresent()){
                            if(!idSearchDialogBox.getEditor().getText().isBlank() && idSearchDialogBox.getEditor().getText().length() == 5 && isNumeric(idSearchDialogBox.getEditor().getText())){
                                vehicleTableView.setItems(FXCollections.observableArrayList(admin.searchVehicleByID(idSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert idAlert = new Alert(AlertType.WARNING, "Invalid ID To Search For");
                                idAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                idAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                idAlert.showAndWait();
                            }
                        }
                        break;

                    case "Name" :
                        TextInputDialog nameSearchDialogBox = new TextInputDialog("Please Enter A Vehicle Name : ");
                        nameSearchDialogBox.setHeaderText("Search By Name");
                        nameSearchDialogBox.setTitle("Search By Name");
                        nameSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        nameSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> nameResult = nameSearchDialogBox.showAndWait();
                        if(nameResult.isPresent()){
                            if(!nameSearchDialogBox.getEditor().getText().isBlank() && !nameSearchDialogBox.getEditor().getText().toString().equals("Please Enter A Vehicle Name : ") && !isNumeric(nameSearchDialogBox.getEditor().getText())){
                                vehicleTableView.setItems(FXCollections.observableArrayList(admin.searchVehicleByName(nameSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert nameAlert = new Alert(AlertType.WARNING, "Invalid Name To Search For");
                                nameAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                nameAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                nameAlert.showAndWait();
                            }
                        }
                        break;

                    case "Category" :
                        ArrayList<String> categoeies = new ArrayList();
                        categoeies.add("Bus");
                        categoeies.add("Mini Bus");
                        categoeies.add("Super Jet");
                        categoeies.add("Private Car");
                        ChoiceDialog<String> categorySearchDialogBox = new ChoiceDialog();
                        categorySearchDialogBox.getItems().addAll(categoeies);
                        categorySearchDialogBox.setHeaderText("Search By Category");
                        categorySearchDialogBox.setTitle("Search By Category");
                        categorySearchDialogBox.setContentText("Please Choose A Vehicle Category");
                        categorySearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        categorySearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> categoryResult = categorySearchDialogBox.showAndWait();
                        if(categoryResult.isPresent()){
                            if(categorySearchDialogBox.getSelectedItem() != null){
                                vehicleTableView.setItems(FXCollections.observableArrayList(admin.searchVehicleByCategory(categorySearchDialogBox.getSelectedItem().toString())));
                            }
                            else{
                                Alert CategoryAlert = new Alert(AlertType.WARNING, "Please Choose Category To SearchFor");
                                CategoryAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                CategoryAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                CategoryAlert.showAndWait();
                            }
                        }
                        break;
                    case "Number Of Seats" :
                        TextInputDialog numberOfSeatsSearchDialogBox = new TextInputDialog("Please Enter A Vehicle's Number Of Seats : ");
                        numberOfSeatsSearchDialogBox.setHeaderText("Search By Number Of Seats");
                        numberOfSeatsSearchDialogBox.setTitle("Search By Number Of Seats");
                        numberOfSeatsSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        numberOfSeatsSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> nOfSeatsResult = numberOfSeatsSearchDialogBox.showAndWait();
                        if(nOfSeatsResult.isPresent()){
                            if(isNumeric(numberOfSeatsSearchDialogBox.getEditor().getText().toString())){
                                vehicleTableView.setItems(FXCollections.observableArrayList(admin.searchVehicleByNOfSeats(Integer.parseInt(numberOfSeatsSearchDialogBox.getEditor().getText().toString()))));
                            }
                            else{
                                Alert nOfSeatsAlert = new Alert(AlertType.WARNING, "Please Enter A Vaild Number Of Seats");
                                nOfSeatsAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                nOfSeatsAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                nOfSeatsAlert.showAndWait();
                            }
                        }
                        break;
                    case "Number Of Trips" :
                        Dialog<Pair<Integer, Integer>> dialogForNumberOfTrips = new Dialog<>();
                        dialogForNumberOfTrips.setHeaderText("Search By Number Of Trips");
                        dialogForNumberOfTrips.setTitle("Search By Number Of Trips");
                        
                        GridPane gridPane = new GridPane();
                        gridPane.setHgap(10);
                        gridPane.setVgap(10);
                        gridPane.setPadding(new Insets(20, 150, 10, 10));

                        TextField from = new TextField();
                        from.setPromptText("From");
                        TextField to = new TextField();
                        to.setPromptText("To");
                        
                        dialogForNumberOfTrips.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                        Label fromLabel = new Label("From :");
                        fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel = new Label("To :");
                        toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                        gridPane.add(fromLabel, 0, 0);
                        gridPane.add(from, 1, 0);
                        gridPane.add(toLabel, 2, 0);
                        gridPane.add(to, 3, 0);
                        
                        
                        dialogForNumberOfTrips.getDialogPane().setContent(gridPane);
                        dialogForNumberOfTrips.getDialogPane().setStyle("-fx-background-color: #333333;");
                        dialogForNumberOfTrips.showAndWait();
                        
                        if(isNumeric(from.getText().toString()) && isNumeric(to.getText().toString())){
                            vehicleTableView.setItems(FXCollections.observableArrayList(admin.searchVehicleByTrips(Integer.parseInt(from.getText().toString()), Integer.parseInt(to.getText().toString()))));
                        }
                        else{
                            Alert nOfTripsAlert = new Alert(AlertType.WARNING, "Please Enter  valid Rnge Of Trips");
                            nOfTripsAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                            nOfTripsAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                            nOfTripsAlert.showAndWait();
                            }
                        break;
                }
            }
            else{
                //alert hena please select field to search by
                Alert selectField = new Alert(AlertType.WARNING);
                selectField.getDialogPane().setStyle("-fx-background-color: #333333;");
                selectField.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                selectField.setContentText("Please Select Field To Search By.");
                selectField.showAndWait();
            }
            });
        
        //original list Button
        showOriginalListButton.setOnAction(eh -> {
            vehicleTableView.setItems(FXCollections.observableArrayList(admin.getVehicles().entrySet()));
        });
        
        //add Button
        addVehicleButton.setOnAction(e->{
            //4kl al so8yar al hytl3 lama ados 3ala al button 34an a3ml add
            BorderPane addVehicleBorder = new BorderPane(); 
            GridPane addVehicleGrid = new GridPane();
            addVehicleGrid.setAlignment(Pos.CENTER);
            addVehicleGrid.setVgap(10);
            addVehicleGrid.setHgap(10);
            addVehicleGrid.setStyle("-fx-background-color: #333333;");
            addVehicleBorder.setStyle("-fx-background-color: #333333;");
              
            Scene addVehicleScene = new Scene(addVehicleBorder,500,400);
            Stage addButtonStage = new Stage();
            addButtonStage.setScene(addVehicleScene);
            addButtonStage.setTitle("add Vehicle Page");
            
            //labels
             Label vehicleNameLabel = new Label("Vehicle Name");
             Label vehicleIDLabel = new Label("Vehicle ID");
             Label vehicleCategoryLabel = new Label("Vehicle Category");
             Label vehicleNOfSeatsLabel = new Label("Number Of Seats");
             vehicleNameLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             vehicleIDLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             vehicleCategoryLabel .setStyle("-fx-text-fill: #FFFFFF;");
             vehicleNOfSeatsLabel.setStyle("-fx-text-fill: #FFFFFF;");
            
            //textfiled
            TextField vehicleNameText = new TextField();
            TextField vehicleIDText = new TextField();
            
            // category combobox selections
            ArrayList<String> categoeies = new ArrayList();
            categoeies.add("Bus");
            categoeies.add("Mini Bus");
            categoeies.add("Super Jet");
            categoeies.add("Private Car");
            ComboBox vehicleCategoryCB = new ComboBox(FXCollections.observableArrayList(categoeies));
            TextField vehicleNOfSeatsText = new TextField();
            
            //buttons
            Button addButton = new Button("Add Vehicle");
            Button eraseAddButton = new Button("Erase All");
            Button canceAddlButton = new Button ("Cancel");
            //hadel
            canceAddlButton.setOnAction(er->{
                addButtonStage.close();
            });
            
            eraseAddButton.setOnAction(er->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setHeaderText(null);
            alert.setContentText("Sure!?");
            alert.getDialogPane().setStyle("-fx-background-color: #333333;");
            alert.getButtonTypes().setAll(ButtonType.YES,ButtonType.NO);
            Optional <ButtonType> r = alert.showAndWait();
            if(  r.get() == ButtonType.YES){
                vehicleNameText.clear();
                vehicleIDText.clear();
                vehicleCategoryCB.setValue(null);
                vehicleNOfSeatsText.clear();
            }else{
                alert.close();
            } 
        });
            
            addButton.setOnAction(er->{
            if(vehicleIDText.getText().toString().length() == 5 && isNumeric(vehicleIDText.getText().toString()) && !vehicleIDText.getText().isBlank() && !admin.getVehicles().containsKey(vehicleIDText.getText().toString()) && !isNumeric(vehicleNameText.getText().toString()) && !vehicleNameText.getText().isBlank() && vehicleCategoryCB.getValue() != null && isNumeric(vehicleNOfSeatsText.getText().toString()) && !vehicleNOfSeatsText.getText().isBlank()){
             admin.addVehicle(vehicleIDText.getText().toString(), vehicleNameText.getText().toString(),vehicleCategoryCB.getValue().toString(), Integer.parseInt(vehicleNOfSeatsText.getText().toString()));
             vehicleTableView.setItems(FXCollections.observableArrayList(admin.getVehicles().entrySet()));
             admin.save();
             addButtonStage.close();
            }
            else{
                //23ml alret warning hena
                Alert rulesAlert = new Alert(AlertType.WARNING);
                rulesAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                rulesAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                rulesAlert.setContentText(" Please be sure To Follow The Following Rules :  \n ID : Must Be 5 Digits And Doesn't Alresdy Belong to An Existing Vehicle \n Name : Must Contain At Least 1 Letter And/Or Special Character \n Category : Make Sure To Select A Type \n Number of Seats : Make Sure To Enter A Number");
                rulesAlert.showAndWait();
            }
        });
            
            
            
            addVehicleBorder.setCenter(addVehicleGrid);
            addVehicleGrid.add(vehicleIDLabel,0,0);
            addVehicleGrid.add(vehicleIDText,1,0);
            addVehicleGrid.add(vehicleNameLabel,0,1);
            addVehicleGrid.add(vehicleNameText,1,1);
            addVehicleGrid.add(vehicleCategoryLabel,0,2);
            addVehicleGrid.add(vehicleCategoryCB,1,2);
            addVehicleGrid.add(vehicleNOfSeatsLabel,0,3);
            addVehicleGrid.add(vehicleNOfSeatsText,1,3);
            addVehicleGrid.add(addButton,0,4);
            addVehicleGrid.add(eraseAddButton,1,4);
            addVehicleGrid.add(canceAddlButton,2,4);
            addButtonStage.showAndWait();
            
        });
        
        
        //border
         managingVehicleBorder.setCenter(vehicleTableView);
         managingVehicleBorder.setLeft(managingVehicleGrid);
         managingVehicleBorder.setTop(managingVehicleGridSearch);
         //top bar grid
         managingVehicleGridSearch.add(searchCB, 1, 0);
         managingVehicleGridSearch.add(searchButton, 2, 0);
         managingVehicleGridSearch.add(showOriginalListButton, 3, 0);
         //left bar
         managingVehicleGrid.add(addVehicleButton, 0, 0);
         managingVehicleGrid.add(adminIDLabel, 0, 2);
         managingVehicleGrid.add(adminNameLabel, 0, 4);
         managingVehicleGrid.add(mostBookedVehicleOverTimeButton, 0, 6);
         managingVehicleGrid.add(mostRevenueGeneratingVehicleOverTimeButton, 0, 7);
         managingVehicleGrid.add(backButton, 0, 25);
         
         
        //scene
        Scene vScene = new Scene(managingVehicleBorder, 900, 600);
        primaryStage.setScene(vScene);
        primaryStage.setTitle("Manage Vehicles");
    }
    
    //manage Trips
    public void manageTripsMenue(Stage primaryStage, Admin admin){
        BorderPane managingTripsBorder = new BorderPane();
        managingTripsBorder.setStyle("-fx-background-color: #333333;");
        //left grid
         GridPane managingTripsGrid = new GridPane();
         managingTripsGrid.setPadding(new Insets(25, 25, 25, 25));
         managingTripsGrid.setAlignment(Pos.TOP_LEFT);
         managingTripsGrid.setVgap(10);
         managingTripsGrid.setHgap(10);
         managingTripsGrid.setStyle("-fx-background-color: #333333;");
         
         //top grid
         GridPane managingTripsGridSearch =  new GridPane();
         managingTripsGridSearch.setVgap(100 );
         managingTripsGridSearch.setHgap(100);
         managingTripsGridSearch.setPadding(new Insets(5, 5, 5, 5));
         managingTripsGridSearch.setAlignment(Pos.TOP_CENTER);
         
         //tabel 
        
        ObservableList<Map.Entry<String, Trip>> items = FXCollections.observableArrayList(admin.getTrips().entrySet());
        TableView<HashMap.Entry<String, Trip>> tripsTableView = new TableView(items);
        tripsTableView.setEditable(true);
        
        TableColumn<Map.Entry<String, Trip>, String> tripIdColumn = new TableColumn<>("Key");
        tripIdColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                return new SimpleStringProperty(Trip.getValue().getKey());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, String> tripStartPointColumn = new TableColumn<>("Start Point");
        tripStartPointColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                return new SimpleStringProperty(Trip.getValue().getValue().getStartPoint());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, String> tripEndPointColumn = new TableColumn<>("End Point");
        tripEndPointColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                return new SimpleStringProperty(Trip.getValue().getValue().getEndPoint());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, Date> tripStartDateColumn = new TableColumn<>("Start Date");
        tripStartDateColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date>, ObservableValue<Date>>(){
            @Override
            public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date> Trip) {
                return new ReadOnlyObjectWrapper<Date>(Trip.getValue().getValue().getStartDate());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, Date> tripEndDateColumn = new TableColumn<>("End Date");
        tripEndDateColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date>, ObservableValue<Date>>(){
            @Override
            public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date> Trip) {
                return new ReadOnlyObjectWrapper<Date>(Trip.getValue().getValue().getEndDate());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, String> tripVehicleUsedColumn = new TableColumn<>("Vehicle Used");
        tripVehicleUsedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                
                return new SimpleStringProperty(Trip.getValue().getValue().getVehicle().getId());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, Double> tripPriceColumn = new TableColumn<>("Price");
        tripPriceColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double>, ObservableValue<Double>>(){
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double> Trip) {
                return new ReadOnlyObjectWrapper<Double>(Trip.getValue().getValue().getPrice());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, String> tripNumberOfBookingsColumn = new TableColumn<>("Number Of Bookings");
        tripNumberOfBookingsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip){
                return new SimpleStringProperty(Integer.toString(Trip.getValue().getValue().getBookings().size()) + " / " + Integer.toString(Trip.getValue().getValue().getSeats().size()));
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, Double> tripRevenueGeneratedColumn = new TableColumn<>("Revenue Generated");
        tripRevenueGeneratedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double>, ObservableValue<Double>>(){
            @Override
            public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double> Trip) {
                return new ReadOnlyObjectWrapper<Double>(Trip.getValue().getValue().getRevenueGenerated());
            }
        });
        
        TableColumn<Map.Entry<String, Trip>, String> tripMealAvailabilityColumn = new TableColumn<>("Meal Available");
        tripMealAvailabilityColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip){
                if(Trip.getValue().getValue().isMealAvailable()){
                    return new SimpleStringProperty("Yes");
                }
                else{
                    return new SimpleStringProperty("No");
                }
            }
        });
        
        
        
        
        
        tripsTableView.getColumns().addAll(tripIdColumn, tripVehicleUsedColumn, tripStartPointColumn, tripEndPointColumn, tripStartDateColumn, tripEndDateColumn, tripMealAvailabilityColumn, tripNumberOfBookingsColumn, tripPriceColumn, tripRevenueGeneratedColumn);
        
        tripsTableView.setScaleX(1);
        tripsTableView.setScaleY(1);
        tripsTableView.setScaleZ(1);
        
        tripsTableView.setPlaceholder(new Label("No Trips To Show."));
        
        //Tbale context menu Code
        tripsTableView.setRowFactory(new Callback<TableView<HashMap.Entry<String, Trip>>, TableRow<HashMap.Entry<String, Trip>>>(){
            @Override
            public TableRow<HashMap.Entry<String, Trip>> call(TableView<HashMap.Entry<String, Trip>> tableView){
                TableRow<HashMap.Entry<String, Trip>> row = new TableRow<>();
                
                ContextMenu rowMenu = new ContextMenu();
                //Menu Items 
                MenuItem editVehicleUsed = new MenuItem("Edit Vehicle Used");
                MenuItem editStartPoint = new MenuItem("Edit Start Point");
                MenuItem editEndPoint = new MenuItem("Edit End Point");
                MenuItem editStratDate = new MenuItem("Edit Start Date");
                MenuItem editEndDate = new MenuItem("Edit End Date");
                MenuItem editMealAvailability = new MenuItem("Edit Meal Availability");
                MenuItem editPrice = new MenuItem("Edit Price");
                MenuItem viewSeats = new MenuItem("View Seats");
                MenuItem removeTrip = new MenuItem("Remove Trip");
                
                //handle the events for these buttons here
                editVehicleUsed.setOnAction(eh -> {
                    TextInputDialog changeVehclieIDDialogBox = new TextInputDialog("Please Enter The New Vehicle ID : ");
                    changeVehclieIDDialogBox.setHeaderText("Change Vehicle ID");
                    changeVehclieIDDialogBox.setTitle("Change Vehicle ID");
                    changeVehclieIDDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeVehclieIDDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    changeVehclieIDDialogBox.showAndWait();
                    if(!changeVehclieIDDialogBox.getEditor().getText().isBlank() && !changeVehclieIDDialogBox.getEditor().getText().toString().equals("Please Enter The New Vehicle ID : ") && isNumeric(changeVehclieIDDialogBox.getEditor().getText().toString()) && changeVehclieIDDialogBox.getEditor().getText().toString().length() == 5 && admin.getVehicles().containsKey(changeVehclieIDDialogBox.getEditor().getText().toString()) ){
                        admin.editTripVehicle(row.getItem().getKey(), changeVehclieIDDialogBox.getEditor().getText().toString());
                        admin.save();
                        tripsTableView.refresh();
                    }
                });
                editStartPoint.setOnAction(eh -> {
                 TextInputDialog changeStartPointDialogBox = new TextInputDialog("Please Enter The New Start Point : ");
                 changeStartPointDialogBox.setHeaderText("Change Start Point");
                 changeStartPointDialogBox.setTitle("Change Start Point");
                 changeStartPointDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                 changeStartPointDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                 changeStartPointDialogBox.showAndWait();
                 if(!changeStartPointDialogBox.getEditor().getText().isBlank() && !changeStartPointDialogBox.getEditor().getText().toString().equals("Please Enter The New Start Point : ") ){
                     admin.editTripVehicle(row.getItem().getKey(), changeStartPointDialogBox.getEditor().getText().toString());
                     admin.save();
                     tripsTableView.refresh();
                    }
                });
                editEndPoint.setOnAction(eh -> {
                 TextInputDialog changeEndPointDialogBox = new TextInputDialog("Please Enter The New End Point : ");
                 changeEndPointDialogBox.setHeaderText("Change End Point");
                 changeEndPointDialogBox.setTitle("Change End Point");
                 changeEndPointDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                 changeEndPointDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                 changeEndPointDialogBox.showAndWait();
                 if(!changeEndPointDialogBox.getEditor().getText().isBlank() && !changeEndPointDialogBox.getEditor().getText().toString().equals("Please Enter The New End Point : ") ){
                        admin.editTripVehicle(row.getItem().getKey(), changeEndPointDialogBox.getEditor().getText().toString());
                        admin.save();
                        tripsTableView.refresh();
                 }
                });
                editStratDate.setOnAction(eh -> {
                    
                   Dialog <LocalDateTime> changeStartDate = new Dialog<>();
                    changeStartDate.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeStartDate.setHeaderText("Set A Specific Period Of Time");
                    changeStartDate.setTitle("Edit Start Date");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                   
                    
                    changeStartDate.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                   
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                   
                    
                    changeStartDate.getDialogPane().setContent(gridPane);
                    changeStartDate.showAndWait();
                    
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    if(from.getValue()!=null){
                        admin.editTripStartDate(row.getItem().getKey(),startDate );
                        admin.save();
                        tripsTableView.refresh();
                    }
                    else{
                        Alert alert = new Alert(AlertType.WARNING);
                        alert.setContentText("Be Sure It is't Empty");
                        alert.getDialogPane().setStyle("-fx-background-color: #333333;");
                        alert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        alert.showAndWait();
                    }
                });
                editEndDate.setOnAction(eh -> {
                    Dialog <LocalDateTime> changeEndDate = new Dialog<>();
                    changeEndDate.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeEndDate.setHeaderText("Set A Specific Period Of Time");
                    changeEndDate.setTitle("Edit End Date");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("to");
                   
                    
                    changeEndDate.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("to :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                   
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(to, 1, 0);
                   
                    
                    changeEndDate.getDialogPane().setContent(gridPane);
                    changeEndDate.showAndWait();
                    
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    if(to.getValue()!=null){
                        admin.editTripStartDate(row.getItem().getKey(),endDate );
                        admin.save();
                        tripsTableView.refresh();
                    }
                    else{
                        Alert alert = new Alert(AlertType.WARNING);
                        alert.setContentText("Be Sure It is't Empty");
                        alert.getDialogPane().setStyle("-fx-background-color: #333333;");
                         alert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        alert.showAndWait();
                    }
                });
                editMealAvailability.setOnAction(eh -> {
                 Alert mealAlert = new Alert(AlertType.CONFIRMATION, "Choose Availability : ");
                 mealAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                 mealAlert.setHeaderText("Edit Meal Availability");
                 mealAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                 CheckBox mealCB = new CheckBox();
                 mealAlert.getDialogPane().getChildren().add(mealCB);
                 mealAlert.getDialogPane().getChildren().get(3).setLayoutX(125);
                 mealAlert.getDialogPane().getChildren().get(3).setLayoutY(93);
                 Optional<ButtonType> r = mealAlert.showAndWait();
                 if(r.get() == ButtonType.OK){
                     admin.editTripMealAvailability(row.getItem().getKey(), mealCB.isSelected());
                     admin.save();
                     tripsTableView.refresh();
                 }
                });
                editPrice.setOnAction(eh -> {
                    TextInputDialog priceInputDialog = new TextInputDialog("Enter A New Price : ");
                    priceInputDialog.setHeaderText("Edit Price");
                    priceInputDialog.getDialogPane().setStyle("-fx-background-color: #333333;");
                    priceInputDialog.getDialogPane().getChildren().get(0).setStyle("-fx-text-fill: #FFFFFF;");
                    Optional<String> r = priceInputDialog.showAndWait();
                    if(r.isPresent()){
                        if(!priceInputDialog.getEditor().getText().isBlank() && isNumericDouble(priceInputDialog.getEditor().getText().toString())){
                            admin.editTripPrice(row.getItem().getKey(), Double.parseDouble(priceInputDialog.getEditor().getText().toString()));
                            admin.save();
                            tripsTableView.refresh();
                        }
                        else{
                            Alert alert = new Alert(AlertType.WARNING);
                            alert.setContentText("Be Sure To Enter A Number");
                            alert.getDialogPane().setStyle("-fx-background-color: #333333;");
                            alert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                            alert.showAndWait();
                        }
                    }
                    
                });
                viewSeats.setOnAction(eh -> {
                      //4kl al so8yar al hytl3 lama ados 3ala al button 34an a3ml add
                    BorderPane seatsStageBorder = new BorderPane(); 
                    GridPane seatsGrid = new GridPane();
                    seatsGrid.setAlignment(Pos.CENTER);
                    seatsGrid.setVgap(10);
                    seatsGrid.setHgap(10);
                    seatsGrid.setStyle("-fx-background-color: #333333;");
                    seatsStageBorder.setStyle("-fx-background-color: #333333;");

                    Scene seatsScene = new Scene(seatsStageBorder, 900, 800);
                    Stage seatStage = new Stage();
                    seatStage.setScene(seatsScene);
                    seatStage.setTitle("Seat Tabel Page");
            
                    //seat tabel
                    ObservableList<Map.Entry<Integer, Boolean>> items = FXCollections.observableArrayList(row.getItem().getValue().getSeats().entrySet());
                    TableView<Map.Entry<Integer, Boolean>> seatsTableView = new TableView(items);

                    TableColumn<Map.Entry<Integer, Boolean>, Integer> number = new TableColumn<>("Seat Number");
                    number.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, Integer>, ObservableValue<Integer>>(){
                        @Override 
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, Integer> seat){
                            return new ReadOnlyObjectWrapper<Integer>(seat.getValue().getKey());
                        }
                    });

                    TableColumn<Map.Entry<Integer, Boolean>, String> state = new TableColumn<>("Seat Booked");
                    state.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, String>, ObservableValue<String>>(){
                    @Override
                    public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, String> seat){
                        if(seat.getValue().getValue()){
                         return new SimpleStringProperty("No");
                        }
                        else{
                            return new SimpleStringProperty("Yes");
                        }
                    }
                    });

                    seatsTableView.getColumns().addAll(number, state);

                    seatsStageBorder.setCenter(seatsTableView);
                    seatStage.showAndWait();
                     });
                removeTrip.setOnAction(eh -> {
                    if(row.getItem().getValue().getBookings().size() == 0){
                        admin.removeTrip(row.getItem().getKey());
                        admin.save();
                        tableView.setItems(FXCollections.observableArrayList(admin.getTrips().entrySet()));
                    }
                    else{
                     Alert removeTripAlert = new Alert(AlertType.ERROR, "Please Make Sure That Thier Is No Booking For This Trip");
                        removeTripAlert.setTitle("Please Make Sure That Thier Is No Booking For This Trip");
                        removeTripAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                        removeTripAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        removeTripAlert.showAndWait();
                    }
                });

                     rowMenu.getItems().addAll(editVehicleUsed, editStartPoint, editEndPoint, editStratDate, editEndDate, editMealAvailability, editPrice, viewSeats, removeTrip);

                     row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                     return row;
            }
        });
        

         
        //labels
        Label adminNameLabel = new Label("Name: "+admin.getName());
        Label adminIDLabel = new Label("ID: "+admin.getId());
        adminNameLabel.setStyle("-fx-text-fill: #FFFFFF;");
        adminIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
         
        // left grid Buttons
        Button mostBookedTripOverTimeButton = new Button("Most Booked Trip / Time");
        Button mostRevenueGeneratingTripOverTimeButton = new Button("Most Revenue Generating Trip / Time");
        Button backButton = new Button("<- Back");
        backButton.setScaleX(1.35);
        backButton.setScaleY(1.1);
         
        mostBookedTripOverTimeButton.setOnAction(eh -> {
                    Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForMostBookedTripOverTime = new Dialog<>();
                    dialogForMostBookedTripOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForMostBookedTripOverTime.setTitle("Most Booked Trip Over Time");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForMostBookedTripOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForMostBookedTripOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                    dialogForMostBookedTripOverTime.getDialogPane().setContent(gridPane);
                    dialogForMostBookedTripOverTime.showAndWait();
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    Alert MostBookedTripAlert = new Alert(AlertType.INFORMATION, "the Most Booked Trip Details Are : \n " + admin.mostBookedTripOverTime(startDate, endDate));
                    MostBookedTripAlert.setHeaderText("Result :");
                    MostBookedTripAlert.setTitle("Most Booked Trip Over Time");
                    MostBookedTripAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                    MostBookedTripAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    MostBookedTripAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    MostBookedTripAlert.showAndWait();
                });
        mostRevenueGeneratingTripOverTimeButton.setOnAction(eh -> {
             Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForMostRevenueGeneratingTripOverTime = new Dialog<>();
                    dialogForMostRevenueGeneratingTripOverTime.setHeaderText("Set A Specific Period Of Time");
                    dialogForMostRevenueGeneratingTripOverTime.setTitle("Most Revenue Generating Trip Over Time");
                        
                    GridPane gridPane = new GridPane();
                    gridPane.setHgap(10);
                    gridPane.setVgap(10);
                    gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                    DateTimePicker from = new DateTimePicker();
                    from.setPromptText("From");
                    DateTimePicker to = new DateTimePicker();
                    to.setPromptText("To");
                    
                    dialogForMostRevenueGeneratingTripOverTime.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                    
                    Label fromLabel = new Label("From :");
                    fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    Label toLabel = new Label("To :");
                    toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    gridPane.add(fromLabel, 0, 0);
                    gridPane.add(from, 1, 0);
                    gridPane.add(toLabel, 2, 0);
                    gridPane.add(to, 3, 0);
                    
                    dialogForMostRevenueGeneratingTripOverTime.getDialogPane().setStyle("-fx-background-color: #333333;");
                    dialogForMostRevenueGeneratingTripOverTime.getDialogPane().setContent(gridPane);
                    dialogForMostRevenueGeneratingTripOverTime.showAndWait();
                    
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    
                    Alert MostRevenueTripAlert = new Alert(AlertType.INFORMATION, "the Most Revenue Generating Trip Details Are : \n " + admin.mostRevenueGeneratingTripOverTime(startDate, endDate));
                    MostRevenueTripAlert.setHeaderText("Result :");
                    MostRevenueTripAlert.setTitle("Most Booked Trip Over Time");
                    MostRevenueTripAlert.getDialogPane().setMinHeight(Region.USE_PREF_SIZE);
                    MostRevenueTripAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    MostRevenueTripAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    MostRevenueTripAlert.showAndWait();
         });
        backButton.setOnAction(eh -> {
            adminForm(primaryStage, admin);
        });
         
        //Search stuff
        Button showOriginalListButton = new Button("Original List");
        Button searchButton = new Button("Search"); 
        Button addTripButton = new Button("Add Trip");
        searchButton.setPrefWidth(100);
        showOriginalListButton.setPrefWidth(100);
        ArrayList<String> tripsSearchFields = new ArrayList();
        tripsSearchFields.add("ID");
        tripsSearchFields.add("Vehicle ID");
        tripsSearchFields.add("Start Point");
        tripsSearchFields.add("End Point");
        tripsSearchFields.add("Date");
        tripsSearchFields.add("Meal Availability");
        tripsSearchFields.add("Number of Seats Remaining");
        tripsSearchFields.add("Number of Bookings");
        tripsSearchFields.add("Price");
        ComboBox searchCB = new ComboBox(FXCollections.observableArrayList(tripsSearchFields));
        searchCB.setPromptText("Search By...");
        
        showOriginalListButton.setOnAction(eh -> {
            tripsTableView.setItems(FXCollections.observableArrayList(admin.getTrips().entrySet()));
        });
        
        searchButton.setOnAction(eh -> {
            if(searchCB.getValue() != null){
                switch(searchCB.getValue().toString()){
                    case "ID" :
                        TextInputDialog idSearchDialogBox = new TextInputDialog("Please Enter A Trip ID : ");
                        idSearchDialogBox.setHeaderText("Search By ID");
                        idSearchDialogBox.setTitle("Search By ID");
                        idSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        idSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> idResult = idSearchDialogBox.showAndWait();
                        if(idResult.isPresent()){
                            if(!idSearchDialogBox.getEditor().getText().isBlank() && idSearchDialogBox.getEditor().getText().length() == 5 && isNumeric(idSearchDialogBox.getEditor().getText())){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByID(idSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert idAlert = new Alert(AlertType.WARNING, "Invalid ID To Search For");
                                idAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                idAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                idAlert.showAndWait();
                            }
                        }
                        break;
                    case "Vehicle ID" : 
                        TextInputDialog vehicleIDSearchDialogBox = new TextInputDialog("Please Enter A Vehicle ID : ");
                        vehicleIDSearchDialogBox.setHeaderText("Search By Vehicle ID");
                        vehicleIDSearchDialogBox.setTitle("Search By Vehicle ID");
                        vehicleIDSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        vehicleIDSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> vehicleIDResult = vehicleIDSearchDialogBox.showAndWait();
                        if(vehicleIDResult.isPresent()){
                            if(!vehicleIDSearchDialogBox.getEditor().getText().isBlank() && vehicleIDSearchDialogBox.getEditor().getText().length() == 5 && isNumeric(vehicleIDSearchDialogBox.getEditor().getText())){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByVehicle(vehicleIDSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert idAlert = new Alert(AlertType.WARNING, "Invalid ID To Search For");
                                idAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                idAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                idAlert.showAndWait();
                            }
                        }
                        break;
                    case "Start Point" :
                        TextInputDialog startPointSearchDialogBox = new TextInputDialog("Please Enter A Start Point : ");
                        startPointSearchDialogBox.setHeaderText("Search By Start Point");
                        startPointSearchDialogBox.setTitle("Search By Start Point");
                        startPointSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        startPointSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> startPointResult = startPointSearchDialogBox.showAndWait();
                        if(startPointResult.isPresent()){
                            if(!startPointSearchDialogBox.getEditor().getText().isBlank() && !startPointSearchDialogBox.getEditor().getText().toString().equals("Please Enter A Start Point : ")){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByStartpoint(startPointSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert startPointSearchAlert = new Alert(AlertType.WARNING, "Invalid Start Point To Search For");
                                startPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                startPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                startPointSearchAlert.showAndWait();
                            }
                        }
                        break;

                    case "End Point" :
                        TextInputDialog endPointSearchDialogBox = new TextInputDialog("Please Enter A End Point : ");
                        endPointSearchDialogBox.setHeaderText("Search By End Point");
                        endPointSearchDialogBox.setTitle("Search By End Point");
                        endPointSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        endPointSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> endPointResult = endPointSearchDialogBox.showAndWait();
                        if(endPointResult.isPresent()){
                            if(!endPointSearchDialogBox.getEditor().getText().isBlank() && !endPointSearchDialogBox.getEditor().getText().toString().equals("Please Enter A End Point : ")){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByEndPoint(endPointSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert endPointSearchAlert = new Alert(AlertType.WARNING, "Invalid End Point To Search For");
                                endPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                endPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                endPointSearchAlert.showAndWait();
                            }
                        }
                        break;
                    case "Date" :
                        Dialog<Pair<LocalDateTime, LocalDateTime>> dialogForSearchByDate = new Dialog<>();
                        dialogForSearchByDate.setHeaderText("Set A Specific Period Of Time");
                        dialogForSearchByDate.setTitle("Search By Date");
                        
                        GridPane gridPane = new GridPane();
                        gridPane.setHgap(10);
                        gridPane.setVgap(10);
                        gridPane.setPadding(new Insets(20, 150, 10, 10));
                    
                        DateTimePicker from = new DateTimePicker();
                        from.setPromptText("From");
                        DateTimePicker to = new DateTimePicker();
                        to.setPromptText("To");
                    
                        dialogForSearchByDate.getDialogPane().getButtonTypes().addAll(ButtonType.OK);
                        
                        Label fromLabel = new Label("From :");
                        fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel = new Label("To :");
                        toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    
                        gridPane.add(fromLabel, 0, 0);
                        gridPane.add(from, 1, 0);
                        gridPane.add(toLabel, 2, 0);
                        gridPane.add(to, 3, 0);
                    
                        dialogForSearchByDate.getDialogPane().setStyle("-fx-background-color: #333333;");
                        dialogForSearchByDate.getDialogPane().setContent(gridPane);
                        dialogForSearchByDate.showAndWait();
                        Date startDate = new Date();
                        startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                        Date endDate = new Date();
                        endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                        
                        tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByDate(startDate, endDate)));
                        break;
                    case "Meal Availability" :
                        Alert mealAlert = new Alert(AlertType.CONFIRMATION, "Choose Availability : ");
                        mealAlert.setHeaderText("Search By Meal Availability");
                        CheckBox mealCB = new CheckBox();
                        mealAlert.getDialogPane().getChildren().add(mealCB);
                        mealAlert.getDialogPane().getChildren().get(3).setLayoutX(125);
                        mealAlert.getDialogPane().getChildren().get(3).setLayoutY(93);
                        Optional<ButtonType> r = mealAlert.showAndWait();
                        if(r.get() == ButtonType.OK){
                             tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByMealAvailability(mealCB.isSelected())));
                        }
                        break;
                    case "Number of Seats Remaining" :
                        Dialog<Pair<String, String>> searchTripsByNumberOfSeatsRemainingDialog = new Dialog<>();
                        searchTripsByNumberOfSeatsRemainingDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchTripByNumberOfSeatsRemaining = new GridPane();
                        gridPaneForSearchTripByNumberOfSeatsRemaining.setHgap(10);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.setVgap(10);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.setPadding(new Insets(20, 150, 10, 10));

                        TextField min = new TextField();
                        min.setPromptText("From");
                        TextField max = new TextField();
                        max.setPromptText("To");

                        Label fromLabel2 = new Label("From : ");
                        fromLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel2 = new Label("To : ");
                        toLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchTripByNumberOfSeatsRemaining.add(fromLabel2, 0, 0);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.add(min, 1, 0);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.add(toLabel2, 2, 0);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.add(max, 3, 0);
                        gridPaneForSearchTripByNumberOfSeatsRemaining.setStyle("-fx-background-color: #333333;");
                        
                        searchTripsByNumberOfSeatsRemainingDialog.getDialogPane().setContent(gridPaneForSearchTripByNumberOfSeatsRemaining);
                        
                        searchTripsByNumberOfSeatsRemainingDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(min.getText().toString(), max.getText().toString());
                            }
                            return null;
                        });
                        
                        Optional<Pair<String, String>> result = searchTripsByNumberOfSeatsRemainingDialog.showAndWait();

                        result.ifPresent(pair -> {
                            if(isNumeric(min.getText().toString()) && isNumeric(max.getText().toString())){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByNumberOfSeatsRemaining(Integer.parseInt(pair.getKey()), Integer.parseInt(pair.getValue()))));
                            }
                            else{
                                Alert numberOfSeatsSearchAlert = new Alert(AlertType.WARNING, "Invalid Number Of Seats Remaining Range To Search For");
                                numberOfSeatsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfSeatsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfSeatsSearchAlert.showAndWait();
                            }
                        });
                        break;
                    case "Number of Bookings" :
                        Dialog<Pair<String, String>> searchTripsByNumberOfBookingsDialog = new Dialog<>();
                        searchTripsByNumberOfBookingsDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchTripByNumberOfBookings = new GridPane();
                        gridPaneForSearchTripByNumberOfBookings.setHgap(10);
                        gridPaneForSearchTripByNumberOfBookings.setVgap(10);
                        gridPaneForSearchTripByNumberOfBookings.setPadding(new Insets(20, 150, 10, 10));

                        TextField min2 = new TextField();
                        min2.setPromptText("From");
                        TextField max2 = new TextField();
                        max2.setPromptText("To");

                        Label fromLabel3 = new Label("From : ");
                        fromLabel3.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel3 = new Label("To : ");
                        toLabel3.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchTripByNumberOfBookings.add(fromLabel3, 0, 0);
                        gridPaneForSearchTripByNumberOfBookings.add(min2, 1, 0);
                        gridPaneForSearchTripByNumberOfBookings.add(toLabel3, 2, 0);
                        gridPaneForSearchTripByNumberOfBookings.add(max2, 3, 0);
                        gridPaneForSearchTripByNumberOfBookings.setStyle("-fx-background-color: #333333;");
                        
                        searchTripsByNumberOfBookingsDialog.getDialogPane().setContent(gridPaneForSearchTripByNumberOfBookings);
                        
                        searchTripsByNumberOfBookingsDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(min2.getText().toString(), max2.getText().toString());
                            }
                            return null;
                        });
                        
                        Optional<Pair<String, String>> result2 = searchTripsByNumberOfBookingsDialog.showAndWait();

                        result2.ifPresent(pair -> {
                            if(isNumeric(min2.getText().toString()) && isNumeric(max2.getText().toString())){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.searchTripByNumberOfBookings(Integer.parseInt(pair.getKey()), Integer.parseInt(pair.getValue()))));
                            }
                            else{
                                Alert numberOfBookingsSearchAlert = new Alert(AlertType.WARNING, "Invalid Number Of Bookings Range To Search For");
                                numberOfBookingsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfBookingsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfBookingsSearchAlert.showAndWait();
                            }
                        });
                        break;
                    case "Price" :
                        Dialog<Pair<String, String>> searchTripsByPrice = new Dialog<>();
                        searchTripsByPrice.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchTripByPrice = new GridPane();
                        gridPaneForSearchTripByPrice.setHgap(10);
                        gridPaneForSearchTripByPrice.setVgap(10);
                        gridPaneForSearchTripByPrice.setPadding(new Insets(20, 150, 10, 10));

                        TextField min3 = new TextField();
                        min3.setPromptText("From");
                        TextField max3 = new TextField();
                        max3.setPromptText("To");

                        Label fromLabel4 = new Label("From : ");
                        fromLabel4.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel4 = new Label("To : ");
                        toLabel4.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchTripByPrice.add(fromLabel4, 0, 0);
                        gridPaneForSearchTripByPrice.add(min3, 1, 0);
                        gridPaneForSearchTripByPrice.add(toLabel4, 2, 0);
                        gridPaneForSearchTripByPrice.add(max3, 3, 0);
                        gridPaneForSearchTripByPrice.setStyle("-fx-background-color: #333333;");
                        
                        searchTripsByPrice.getDialogPane().setContent(gridPaneForSearchTripByPrice);
                        
                        searchTripsByPrice.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(min3.getText().toString(), max3.getText().toString());
                            }
                            return null;
                        });
                        
                        Optional<Pair<String, String>> result3 = searchTripsByPrice.showAndWait();

                        result3.ifPresent(pair -> {
                            if(isNumericDouble(min3.getText().toString()) && isNumericDouble(max3.getText().toString())){
                                tripsTableView.setItems(FXCollections.observableArrayList(admin.SearchTripByPrice(Double.parseDouble(pair.getKey()), Double.parseDouble(pair.getValue()))));
                            }
                            else{
                                Alert PriceSearchAlert = new Alert(AlertType.WARNING, "Invalid Price Range To Search For");
                                PriceSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                PriceSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                PriceSearchAlert.showAndWait();
                            }
                        });
                        break;
                }
            }
            else{
                Alert chooseSearchFieldAlert = new Alert(AlertType.ERROR, "Please Choose A Search Field To Search By !");
                chooseSearchFieldAlert.setTitle("No Search Field");
                chooseSearchFieldAlert.setHeaderText("No Search Field Selected !");
                chooseSearchFieldAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                chooseSearchFieldAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                chooseSearchFieldAlert.showAndWait();
            }
        });
         
        
        
        addTripButton.setOnAction(eh->{
             //4kl al so8yar al hytl3 lama ados 3ala al button 34an a3ml add
            BorderPane addTripsBorder = new BorderPane(); 
            GridPane addTripsGrid = new GridPane();
            addTripsGrid.setAlignment(Pos.CENTER);
            addTripsGrid.setVgap(10);
            addTripsGrid.setHgap(10);
            addTripsGrid.setStyle("-fx-background-color: #333333;");
            addTripsBorder.setStyle("-fx-background-color: #333333;");
              
            Scene addTripsScene = new Scene(addTripsBorder, 600, 500);
            Stage addButtonStage = new Stage();
            addButtonStage.setScene(addTripsScene);
            addButtonStage.setTitle("add Trips Page");
            
            //labels
            Label tripIDLabel = new Label("Trip ID");
            Label priceLabel = new Label("Price ");
            Label startPointLabel = new Label("Start Point");
            Label endPointLabel = new Label("End Point");
            Label vehicleIDLabel = new Label("Vehicle ID");
            
            //date
            DateTimePicker from = new DateTimePicker();
            from.setPromptText("From");
            DateTimePicker to = new DateTimePicker();
            to.setPromptText("To");
                    
                  
                        
            Label fromLabel = new Label("From :");
            fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
            Label toLabel = new Label("To :");
            toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                   
             
            tripIDLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
            priceLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
            startPointLabel .setStyle("-fx-text-fill: #FFFFFF;");
            endPointLabel.setStyle("-fx-text-fill: #FFFFFF;");
            vehicleIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
            
            //textfiled
            TextField tripIDText = new TextField();
            TextField priceText = new TextField();
            TextField startPointText = new TextField();
            TextField endPointText = new TextField();
            TextField vehicleIDText = new TextField();
            
            //Check box
            CheckBox mealCheckBox = new CheckBox();
            Label mealLabel = new Label("With meal");
            mealLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
            
            //buttons
            Button addTripsButton = new Button("Add Trip");
            Button eraseAddButton = new Button("Erase All");
            Button canceAddlButton = new Button ("Cancel");
            //hadel
            canceAddlButton.setOnAction(er->{
                addButtonStage.close();
            });
            
            eraseAddButton.setOnAction(er->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setHeaderText(null);
            alert.setContentText("Sure!?");
            alert.getButtonTypes().setAll(ButtonType.YES,ButtonType.NO);
            alert.getDialogPane().setStyle("-fx-background-color: #333333;");
            Optional <ButtonType> r = alert.showAndWait();
            if(  r.get() == ButtonType.YES){
                tripIDText.clear();
                priceText.clear();
                startPointText.clear();
                endPointText.clear();
                mealCheckBox.setSelected(false);
            }else{
                alert.close();
            } 
        });
            
            addTripsButton.setOnAction(er->{
                if(!tripIDText.getText().isBlank() && tripIDText.getText().toString().length() == 5 && isNumeric(tripIDText.getText().toString()) && !admin.getTrips().containsKey(tripIDText.getText().toString()) && !priceText.getText().isBlank() && isNumericDouble(priceText.getText().toString()) && !startPointText.getText().isBlank() && !isNumeric(startPointText.getText().toString()) && !endPointText.getText().isBlank() && !isNumeric(endPointText.getText().toString()) && !vehicleIDText.getText().isBlank() && vehicleIDText.getText().toString().length() == 5 && admin.getVehicles().containsKey(vehicleIDText.getText().toString())){
                    Date startDate = new Date();
                    startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    Date endDate = new Date();
                    endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                    admin.addTrip(tripIDText.getText().toString(), Double.parseDouble(priceText.getText().toString()), startPointText.getText().toString() , endPointText.getText().toString(), vehicleIDText.getText().toString(), startDate, endDate, mealCheckBox.isSelected());
                    admin.save();
                    tripsTableView.setItems(FXCollections.observableArrayList(admin.getTrips().entrySet()));
                    tripsTableView.refresh();
                    addButtonStage.close();
                }
                else{
                    Alert rulesAlert = new Alert(AlertType.WARNING);
                    rulesAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    rulesAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    rulesAlert.setContentText(" Please be sure To Follow The Following Rules :  \n Trip ID : Must Be 5 Digits And Doesn't Alresdy Belong to An Existing Trip \n Price : Must Be A Number \n Vehicle ID : Must Be 5 Digigts And Must Already Exist In The Vehicle List");
                    rulesAlert.showAndWait();
                }
            });
            
            
            //add all a333333333333333
            
            addTripsBorder.setCenter(addTripsGrid);
            addTripsGrid.add(tripIDLabel,0,0);
            addTripsGrid.add(tripIDText,1,0);
            addTripsGrid.add(priceLabel,0,1);
            addTripsGrid.add(priceText,1,1);
            addTripsGrid.add(startPointLabel,0,2);
            addTripsGrid.add(startPointText,1,2);
            addTripsGrid.add(endPointLabel,0,3);
            addTripsGrid.add(endPointText,1,3);
            addTripsGrid.add(vehicleIDLabel,0,4);
            addTripsGrid.add(vehicleIDText,1,4);
            addTripsGrid.add(fromLabel,0,5);
            addTripsGrid.add(from,1,5);
            addTripsGrid.add(toLabel,0,6);
            addTripsGrid.add(to,1,6);
            addTripsGrid.add(mealLabel,0,7);
            addTripsGrid.add(mealCheckBox,1,7);
            addTripsGrid.add(addTripsButton,0,8);
            addTripsGrid.add(eraseAddButton,1,8);
            addTripsGrid.add(canceAddlButton,2,8);
            addButtonStage.showAndWait();
            
        });        
        
         
        //border
         managingTripsBorder.setLeft(managingTripsGrid);
         managingTripsBorder.setTop(managingTripsGridSearch);
         managingTripsBorder.setCenter(tripsTableView);
         
        //left grid
         managingTripsGrid.add(addTripButton, 0, 0);
         managingTripsGrid.add(adminIDLabel, 0, 2);
         managingTripsGrid.add(adminNameLabel, 0, 4);
         managingTripsGrid.add(mostBookedTripOverTimeButton, 0, 6);
         managingTripsGrid.add(mostRevenueGeneratingTripOverTimeButton, 0, 7);
         managingTripsGrid.add(backButton, 0, 25);
         
        // top bar 
         managingTripsGridSearch.add(searchCB, 1, 0);
         managingTripsGridSearch.add(searchButton, 2, 0);
         managingTripsGridSearch.add(showOriginalListButton, 3, 0);
         
      
        
        Scene vScene = new Scene(managingTripsBorder, 900, 600);
        primaryStage.setScene(vScene);
        primaryStage.setTitle("Manage Trips");
    }
    
    //manage Receptionists
    public void manageReceptionistsMenue(Stage primaryStage, Admin admin){
         //4kl al from
         //border 
         BorderPane managingReceptionistBorder = new BorderPane();
         managingReceptionistBorder.setStyle("-fx-background-color: #333333;");
         //left grid
         GridPane managingReceptionistGrid = new GridPane();
         managingReceptionistGrid.setPadding(new Insets(25, 25, 25, 25));
         managingReceptionistGrid.setAlignment(Pos.TOP_LEFT);
         managingReceptionistGrid.setVgap(10);
         managingReceptionistGrid.setHgap(10);
         managingReceptionistGrid.setStyle("-fx-background-color: #333333;");
         
         //top grid
         GridPane managingReceptionistGridSearch =  new GridPane();
         managingReceptionistGridSearch.setVgap(100 );
         managingReceptionistGridSearch.setHgap(100);
         managingReceptionistGridSearch.setPadding(new Insets(5, 5, 5, 5));
         managingReceptionistGridSearch.setAlignment(Pos.TOP_CENTER);
         
         //labels
         Label adminNameLabel = new Label("Name: "+admin.getName());
         Label adminIDLabel = new Label("ID: "+admin.getId());
         adminNameLabel.setStyle("-fx-text-fill: #FFFFFF;");
         adminIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
         
         //left grid Buttons
         Button receptionistWithMaxBookingsButton = new Button("The Most Receptionist  With Booking");
         Button receptionistWithMaxRevenueButton = new Button("Most Revenue Generating Receptionist");
         Button backButton = new Button("<- Back");
         backButton.setScaleX(1.35);
         backButton.setScaleY(1.1);
         
         receptionistWithMaxBookingsButton.setOnAction(eh->{
           Alert receptionistWithMaxBookingsAlert = new Alert(AlertType.INFORMATION, admin.receptionistWithMaxBookings());
           receptionistWithMaxBookingsAlert.setTitle("Receptionist With Max Number Of Bookings info : ");
           receptionistWithMaxBookingsAlert.setTitle("Receptionist With Max Number Of Bookings info : ");
           receptionistWithMaxBookingsAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
           receptionistWithMaxBookingsAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
           receptionistWithMaxBookingsAlert.showAndWait();
         });
         receptionistWithMaxRevenueButton.setOnAction(eh->{
           Alert receptionistWithMaxRevenue = new Alert(AlertType.INFORMATION, admin.receptionistWithMaxRevenue());
           receptionistWithMaxRevenue.setTitle("Receptionist With Max Revenue info : ");
           receptionistWithMaxRevenue.setTitle("Receptionist With Max Revenue info : ");
           receptionistWithMaxRevenue.getDialogPane().setStyle("-fx-background-color: #333333;");
           receptionistWithMaxRevenue.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
           receptionistWithMaxRevenue.showAndWait();
         });
         backButton.setOnAction(eh -> {
         adminForm(primaryStage, admin);
         });
         
         // tabel
         ObservableList<Map.Entry<String, Receptionist>> items = FXCollections.observableArrayList(admin.getReceptionists().entrySet());
         TableView<HashMap.Entry<String, Receptionist>> receptionistTableView = new TableView(items);
         receptionistTableView.setEditable(true);
        
         TableColumn<Map.Entry<String, Receptionist>, String> receptionistIdColumn = new TableColumn<>("Key");
         receptionistIdColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String> receptionist) {
                return new SimpleStringProperty(receptionist.getValue().getKey());
            }
        });
         
         TableColumn<Map.Entry<String, Receptionist>, String> receptionistUsernameColumn = new TableColumn<>("Username");
         receptionistUsernameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String> receptionist) {
                return new SimpleStringProperty(receptionist.getValue().getValue().getUsername());
            }
        });
        
         TableColumn<Map.Entry<String, Receptionist>, String> receptionistNameColumn = new TableColumn<>("Name");
         receptionistNameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, String> receptionist) {
                return new SimpleStringProperty(receptionist.getValue().getValue().getName());
            }
        });
         
         TableColumn<Map.Entry<String, Receptionist>, Integer> receptionistNumberOfBookingsColumn = new TableColumn<>("Number Of Bookings");
         receptionistNumberOfBookingsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, Integer>, ObservableValue<Integer>>(){
             
             @Override
             public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, Integer> receptionist){
                 return new ReadOnlyObjectWrapper<Integer>(receptionist.getValue().getValue().getBookings().size());
             }
         });
         
         TableColumn<Map.Entry<String, Receptionist>, Double> receptionistRevenueGeneratedColumn = new TableColumn<>("Revenue Generated");
         receptionistRevenueGeneratedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, Double>, ObservableValue<Double>>(){
             @Override
             public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Receptionist>, Double> receptionist){
                 return new ReadOnlyObjectWrapper(receptionist.getValue().getValue().getRevenueGenerated());
             }
         });
         
         
         receptionistTableView.getColumns().addAll(receptionistIdColumn,receptionistUsernameColumn,receptionistNameColumn, receptionistNumberOfBookingsColumn, receptionistRevenueGeneratedColumn);
         receptionistTableView.setRowFactory(new Callback<TableView<HashMap.Entry<String, Receptionist>>, TableRow<HashMap.Entry<String, Receptionist>>>(){
             @Override
             public TableRow<HashMap.Entry<String, Receptionist>> call(TableView<HashMap.Entry<String, Receptionist>> tableView){
                 TableRow<HashMap.Entry<String, Receptionist>> row = new TableRow<>();
                 
                 ContextMenu rowMenu = new ContextMenu();
                 
                 //Context Menu Items
                 MenuItem editName = new MenuItem("Edit Name");
                 MenuItem viewBookings = new MenuItem("View Bookings Made");
                 MenuItem removeReceptionist = new MenuItem("Remove Receptionist");
                 
                 //items event handling
                 editName.setOnAction(eh -> {
                    TextInputDialog changeNameDialogBox = new TextInputDialog("Please Enter The New Name : ");
                    changeNameDialogBox.setHeaderText("Change Name");
                    changeNameDialogBox.setTitle("Change Name");
                    changeNameDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeNameDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    Optional<String> result = changeNameDialogBox.showAndWait();
                    if(result.isPresent()){
                        if(!changeNameDialogBox.getEditor().getText().isBlank() && !changeNameDialogBox.getEditor().getText().toString().equals("Please Enter The New Name : ") ){
                            admin.editReceptionistsName(row.getItem().getKey(), changeNameDialogBox.getEditor().getText().toString());
                            admin.save();
                            tableView.refresh();
                        } 
                    }
                 });
                 viewBookings.setOnAction(eh -> {
                    // handelha m3 boody lzm stage gdyd
                    BorderPane bookingsStageBorder = new BorderPane(); 
                    GridPane bookingsGrid = new GridPane();
                    bookingsGrid.setAlignment(Pos.CENTER);
                    bookingsGrid.setVgap(10);
                    bookingsGrid.setHgap(10);
                    bookingsGrid.setStyle("-fx-background-color: #333333;");
                    bookingsStageBorder.setStyle("-fx-background-color: #333333;");

                    Scene bookingsScene = new Scene(bookingsStageBorder, 900, 800);
                    Stage bookingsStage = new Stage();
                    bookingsStage.setScene(bookingsScene);
                    bookingsStage.setTitle("Seat Tabel Page");
            
                    // tabel
                    ObservableList<Map.Entry<String, Booking>> items = FXCollections.observableArrayList(row.getItem().getValue().getBookings().entrySet());
                    TableView<Map.Entry<String, Booking>> bookingsTableView = new TableView(items);

                    TableColumn<Map.Entry<String, Booking>, String> idTableColumn = new TableColumn<>("Key"); 
                    idTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getKey());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> receptionistIDTableColumn = new TableColumn<>("Receptionist's ID"); 
                    receptionistIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(row.getItem().getKey());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> guestIDTableColumn = new TableColumn<>("Guest's ID");
                    guestIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getValue().getGuest().getId());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> tripIDTableColumn = new TableColumn<>("Trip ID");
                    tripIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getValue().getTrip().getId());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Date> bookingDateTableColumn = new TableColumn<>("Booking Date");
                    bookingDateTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date>, ObservableValue<Date>>(){
                        @Override
                        public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date> booking){
                            return new ReadOnlyObjectWrapper<Date>(booking.getValue().getValue().getBookingDate());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Double> paymentAmountTableColumn = new TableColumn<>("Payment Amount");
                    paymentAmountTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double>, ObservableValue<Double>>(){
                        @Override
                        public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double> booking){
                            return new ReadOnlyObjectWrapper<Double>(booking.getValue().getValue().getPaymentAmount());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Integer> seatNumberTableColumn = new TableColumn<>("Seat Number");
                    seatNumberTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getSeatNumber());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> mealChoiceTableColumn = new TableColumn<>("Meal Choice");
                    mealChoiceTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            if(booking.getValue().getValue().isMealChoice()){
                                return new SimpleStringProperty("Yes");
                            }
                            else{
                                return new SimpleStringProperty("No");
                            }
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Integer> ratingTableColumn = new TableColumn<>("Rating");
                    ratingTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getRate());
                        }
                    });
                    
                    

                    bookingsTableView.getColumns().addAll(idTableColumn, receptionistIDTableColumn, guestIDTableColumn, tripIDTableColumn, bookingDateTableColumn, paymentAmountTableColumn, seatNumberTableColumn, mealChoiceTableColumn, ratingTableColumn);

                    bookingsStageBorder.setCenter(bookingsTableView);
                    bookingsStage.showAndWait();
                 });
                 removeReceptionist.setOnAction(eh -> {
                    Alert removalWarningAlert = new Alert(AlertType.CONFIRMATION, "Are You Sure !, Any Data Depending On This Entry Will Disapear And Will Show As Empty");
                    removalWarningAlert.setTitle("Are You Sure !");
                    removalWarningAlert.setHeaderText("Are You Sure !");
                    removalWarningAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    removalWarningAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    Optional<ButtonType> r = removalWarningAlert.showAndWait();
                    if(r.get() == ButtonType.OK){
                        
                        admin.removeReceptionist(row.getItem().getKey());
                        admin.save();
                        tableView.setItems(FXCollections.observableArrayList(admin.getReceptionists().entrySet()));
                    }
                 });
                 
                 rowMenu.getItems().addAll(editName, viewBookings, removeReceptionist);
                 
                 row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                 return row;
             }
         });
         
        
         // sreach stuff 
         Button showOriginalListButton = new Button("Original List");
         Button searchButton = new Button("Search"); 
         Button addReceptionistButton = new Button("Add Receptionist");
         searchButton.setPrefWidth(100);
         showOriginalListButton.setPrefWidth(100);
        
         ArrayList<String> receptionistSearchFields = new ArrayList();
         receptionistSearchFields.add("ID");
         receptionistSearchFields.add("Name");
         receptionistSearchFields.add("UserName");
         receptionistSearchFields.add("Number Of Bookings");
         receptionistSearchFields.add("Revenue Generated");
         ComboBox searchCB = new ComboBox(FXCollections.observableArrayList(receptionistSearchFields));
         searchCB.setPromptText("Search By...");
          
         
         searchButton.setOnAction(eh -> {
            if(searchCB.getValue() != null){
                switch(searchCB.getValue().toString()){
                    case "ID" :
                        TextInputDialog idSearchDialogBox = new TextInputDialog("Please Enter the Receptionist ID : ");
                        idSearchDialogBox.setHeaderText("Search By ID");
                        idSearchDialogBox.setTitle("Search By ID");
                        idSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        idSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> idResult = idSearchDialogBox.showAndWait();
                        if(idResult.isPresent()){
                             if(idResult.isPresent()){if(!idSearchDialogBox.getEditor().getText().isBlank() && idSearchDialogBox.getEditor().getText().length() == 5 && isNumeric(idSearchDialogBox.getEditor().getText()) && !idSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Receptionist ID : ")){
                                receptionistTableView.setItems(FXCollections.observableArrayList(admin.searchReceptionistByID(idSearchDialogBox.getEditor().getText())));
                            }
                            else{
                                Alert idAlert = new Alert(AlertType.WARNING, "Invalid ID To Search For");
                                idAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                idAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                idAlert.showAndWait();
                            }
                        }
                        break;
                        }
                    case "Name" : 
                        TextInputDialog nameSearchDialogBox = new TextInputDialog("Please Enter the Receptionist Name : ");
                        nameSearchDialogBox.setHeaderText("Search By Name");
                        nameSearchDialogBox.setTitle("Search By Name");
                        nameSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        nameSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> nameResult = nameSearchDialogBox.showAndWait();
                        if(nameResult.isPresent()){
                            if(!nameSearchDialogBox.getEditor().getText().isBlank() && !nameSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Receptionist Name : ")){
                                receptionistTableView.setItems(FXCollections.observableArrayList(admin.searchReceptionistByName(nameSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert startPointSearchAlert = new Alert(AlertType.WARNING, "Invalid Name To Search For");
                                startPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                startPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                startPointSearchAlert.showAndWait();
                            }
                        }
                        break;
                        
                    case "UserName" :
                        TextInputDialog usernameSearchDialogBox = new TextInputDialog("Please Enter the Receptionist Username : ");
                        usernameSearchDialogBox.setHeaderText("Search By Username");
                        usernameSearchDialogBox.setTitle("Search By username");
                        usernameSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        usernameSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> usernameResult = usernameSearchDialogBox.showAndWait();
                        if(usernameResult.isPresent()){
                            if(!usernameSearchDialogBox.getEditor().getText().isBlank() && !usernameSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Receptionist Username : ")){
                                receptionistTableView.setItems(FXCollections.observableArrayList(admin.searchReceptionistByUsername(usernameSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert startPointSearchAlert = new Alert(AlertType.WARNING, "Invalid Username To Search For");
                                startPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                startPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                startPointSearchAlert.showAndWait();
                            }
                        }
                        break;
                    case "Number Of Bookings" :
                        Dialog<Pair<Integer, Integer>> searchReceptionistsByNumberOfBookingsDialog = new Dialog<>();
                        searchReceptionistsByNumberOfBookingsDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchReceptionistsByNumberOfBookings = new GridPane();
                        gridPaneForSearchReceptionistsByNumberOfBookings.setHgap(10);
                        gridPaneForSearchReceptionistsByNumberOfBookings.setVgap(10);
                        gridPaneForSearchReceptionistsByNumberOfBookings.setPadding(new Insets(20, 150, 10, 10));

                        TextField from = new TextField();
                        from.setPromptText("From");
                        TextField to = new TextField();
                        to.setPromptText("To");

                        Label fromLabel = new Label("From : ");
                        fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel = new Label("To : ");
                        toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchReceptionistsByNumberOfBookings.add(fromLabel, 0, 0);
                        gridPaneForSearchReceptionistsByNumberOfBookings.add(from, 1, 0);
                        gridPaneForSearchReceptionistsByNumberOfBookings.add(toLabel, 2, 0);
                        gridPaneForSearchReceptionistsByNumberOfBookings.add(to, 3, 0);
                        gridPaneForSearchReceptionistsByNumberOfBookings.setStyle("-fx-background-color: #333333;");
                        
                        searchReceptionistsByNumberOfBookingsDialog.getDialogPane().setContent(gridPaneForSearchReceptionistsByNumberOfBookings);
                        
                        searchReceptionistsByNumberOfBookingsDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(Integer.parseInt(from.getText().toString()), Integer.parseInt(to.getText().toString()));
                            }
                            return null;
                        });
                        
                        Optional<Pair<Integer, Integer>> result = searchReceptionistsByNumberOfBookingsDialog.showAndWait();

                        result.ifPresent(pair -> {
                            if(isNumeric(from.getText().toString()) && isNumeric(to.getText().toString())){
                                receptionistTableView.setItems(FXCollections.observableArrayList(admin.searchReceptionistByNumberOfBookings(pair.getKey(), pair.getValue())));
                            }
                            else{
                                Alert numberOfBookingsSearchAlert = new Alert(AlertType.WARNING, "Invalid Number Of Bookings Range To Search For");
                                numberOfBookingsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfBookingsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfBookingsSearchAlert.showAndWait();
                            }
                        });
                        break;
                    case "Revenue Generated" :
                        Dialog<Pair<Double, Double>> searchReceptionistsByRevenueGeneratedDialog = new Dialog<>();
                        searchReceptionistsByRevenueGeneratedDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchReceptionistsByRevenueGenerated = new GridPane();
                        gridPaneForSearchReceptionistsByRevenueGenerated.setHgap(10);
                        gridPaneForSearchReceptionistsByRevenueGenerated.setVgap(10);
                        gridPaneForSearchReceptionistsByRevenueGenerated.setPadding(new Insets(20, 150, 10, 10));

                        TextField from2 = new TextField();
                        from2.setPromptText("From");
                        TextField to2 = new TextField();
                        to2.setPromptText("To");

                        Label fromLabel2 = new Label("From : ");
                        fromLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel2 = new Label("To : ");
                        toLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchReceptionistsByRevenueGenerated.add(fromLabel2, 0, 0);
                        gridPaneForSearchReceptionistsByRevenueGenerated.add(from2, 1, 0);
                        gridPaneForSearchReceptionistsByRevenueGenerated.add(toLabel2, 2, 0);
                        gridPaneForSearchReceptionistsByRevenueGenerated.add(to2, 3, 0);
                        gridPaneForSearchReceptionistsByRevenueGenerated.setStyle("-fx-background-color: #333333;");
                        
                        searchReceptionistsByRevenueGeneratedDialog.getDialogPane().setContent(gridPaneForSearchReceptionistsByRevenueGenerated);
                        
                        searchReceptionistsByRevenueGeneratedDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(Double.parseDouble(from2.getText().toString()), Double.parseDouble(to2.getText().toString()));
                            }
                            return null;
                        });
                        
                        Optional<Pair<Double, Double>> result2 = searchReceptionistsByRevenueGeneratedDialog.showAndWait();

                        result2.ifPresent(pair -> {
                            if(isNumericDouble(from2.getText().toString()) && isNumericDouble(to2.getText().toString())){
                                receptionistTableView.setItems(FXCollections.observableArrayList(admin.searchReceptionistByRevenueGenerated(pair.getKey(), pair.getValue())));
                            }
                            else{
                                Alert numberOfBookingsSearchAlert = new Alert(AlertType.WARNING, "Invalid Revenue Generated Range To Search For");
                                numberOfBookingsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfBookingsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfBookingsSearchAlert.showAndWait();
                            }
                        });
                        break;
                }
            }
            else{
                 //alert hena please select field to search by
                Alert selectField = new Alert(AlertType.WARNING);
                selectField.getDialogPane().setStyle("-fx-background-color: #333333;");
                selectField.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                selectField.setContentText("Please Select Field To Search By.");
                selectField.showAndWait();
            }
        });
         
         showOriginalListButton.setOnAction(eh -> {
           receptionistTableView.setItems(FXCollections.observableArrayList(admin.getReceptionists().entrySet()));
        });
        
         addReceptionistButton.setOnAction(eh->{
             //4kl al so8yar al hytl3 lama ados 3ala al button 34an a3ml add
            BorderPane addReceptionistBorder = new BorderPane(); 
            GridPane addReceptionistGrid = new GridPane();
            addReceptionistGrid.setAlignment(Pos.CENTER);
            addReceptionistGrid.setVgap(10);
            addReceptionistGrid.setHgap(10);
            addReceptionistGrid.setStyle("-fx-background-color: #333333;");
            addReceptionistBorder.setStyle("-fx-background-color: #333333;");
              
            Scene addReceptionistScene = new Scene(addReceptionistBorder,500,400);
            Stage addButtonStage = new Stage();
            addButtonStage.setScene(addReceptionistScene);
            addButtonStage.setTitle("add Receptionist Page");
            
            //labels
             Label receptionistNameLabel = new Label("Receptionist Name");
             Label receptionistIDLabel = new Label("Receptionist ID");
             Label receptionistUsernameLabel = new Label("Receptionist Username");
             Label receptionistPasswordLabel = new Label("Receptionist Password");
             receptionistNameLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             receptionistIDLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             receptionistUsernameLabel .setStyle("-fx-text-fill: #FFFFFF;");
             receptionistPasswordLabel.setStyle("-fx-text-fill: #FFFFFF;");
            
            //textfiled
            TextField receptionistNameText = new TextField();
            TextField receptionistIDText = new TextField();
            TextField receptionistUsernameText = new TextField();
            TextField receptionistPasswordText = new TextField();
            
            //buttons
            Button addButton = new Button("Add Receptionist");
            Button eraseAddButton = new Button("Erase All");
            Button canceAddlButton = new Button ("Cancel");
            //hadel
            canceAddlButton.setOnAction(er->{
                addButtonStage.close();
            });
            
            eraseAddButton.setOnAction(er->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setHeaderText(null);
            alert.setContentText("Are You Sure!?");
            alert.getDialogPane().setStyle("-fx-background-color: #333333;");
            alert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
            alert.getButtonTypes().setAll(ButtonType.YES,ButtonType.NO);
            Optional <ButtonType> r = alert.showAndWait();
            if(  r.get() == ButtonType.YES){
                receptionistNameText.clear();
                receptionistIDText.clear();
                receptionistUsernameText.clear();
                receptionistPasswordText.clear();
            }else{
                alert.close();
            } 
        });
            
            addButton.setOnAction(er->{
            if(receptionistIDText.getText().toString().length() == 5 && isNumeric(receptionistIDText.getText().toString()) && !receptionistIDText.getText().isBlank() && !admin.getReceptionists().containsKey(receptionistIDText.getText().toString()) && !isNumeric(receptionistNameText.getText().toString()) && !receptionistNameText.getText().isBlank() && !receptionistPasswordText.getText().isBlank() && !receptionistUsernameText.getText().isBlank()){
             admin.addReceptionist(receptionistIDText.getText().toString(), receptionistUsernameText.getText().toString(),receptionistPasswordText.getText().toString(), receptionistNameText.getText().toString());
             receptionistTableView.setItems(FXCollections.observableArrayList(admin.getReceptionists().entrySet()));
             admin.save();
             addButtonStage.close();
            }
            else{
                //23ml alret warning hena
                Alert rulesAlert = new Alert(AlertType.WARNING);
                rulesAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                rulesAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                rulesAlert.setContentText(" Please be sure To Follow The Following Rules :  \n ID : Must Be 5 Digits And Doesn't Alresdy Belong to An Existing Receptionist \n Name : Must Contain At Least 1 Letter And/Or Special Character \n Username : Must Contain At Least 1 Letter And/Or Special Character \n password : MAke sure to fill the text box");
                rulesAlert.showAndWait();
            }
        });
        
        
            addReceptionistBorder.setCenter(addReceptionistGrid);
            addReceptionistGrid.add(receptionistIDLabel,0,0);
            addReceptionistGrid.add(receptionistIDText,1,0);
            addReceptionistGrid.add(receptionistNameLabel,0,1);
            addReceptionistGrid.add(receptionistNameText,1,1);
            addReceptionistGrid.add(receptionistUsernameLabel,0,2);
            addReceptionistGrid.add(receptionistUsernameText,1,2);
            addReceptionistGrid.add(receptionistPasswordLabel,0,3);
            addReceptionistGrid.add(receptionistPasswordText,1,3);
            addReceptionistGrid.add(addButton,0,4);
            addReceptionistGrid.add(eraseAddButton,1,4);
            addReceptionistGrid.add(canceAddlButton,2,4);
            addButtonStage.showAndWait();
            
        });
        
         
         //border
         managingReceptionistBorder.setCenter(receptionistTableView);
         managingReceptionistBorder.setLeft(managingReceptionistGrid);
         managingReceptionistBorder.setTop(managingReceptionistGridSearch);
         
         //top bar grid
         managingReceptionistGridSearch.add(searchCB, 1, 0);
         managingReceptionistGridSearch.add(searchButton, 2, 0);
         managingReceptionistGridSearch.add(showOriginalListButton, 3, 0);
         
         //left bar
         managingReceptionistGrid.add(addReceptionistButton, 0, 0);
         managingReceptionistGrid.add(adminIDLabel, 0, 2);
         managingReceptionistGrid.add(adminNameLabel, 0, 4);
         managingReceptionistGrid.add(receptionistWithMaxBookingsButton, 0, 6);
         managingReceptionistGrid.add(receptionistWithMaxRevenueButton, 0, 7);
         managingReceptionistGrid.add(backButton, 0, 25);
         
         
        //scene
        Scene receptionistScene = new Scene(managingReceptionistBorder, 900, 600);
        primaryStage.setScene(receptionistScene);
        primaryStage.setTitle("Manage Receptionist");
        
    }
    
    //manage Guest 
    public void manageGuestMenue(Stage primaryStage , Admin admin){
         //4kl al from
         //border 
         BorderPane managingGuestBorder = new BorderPane();
         managingGuestBorder.setStyle("-fx-background-color: #333333;");
         //left grid
         GridPane managingGuestGrid = new GridPane();
         managingGuestGrid.setPadding(new Insets(25, 25, 25, 25));
         managingGuestGrid.setAlignment(Pos.TOP_LEFT);
         managingGuestGrid.setVgap(10);
         managingGuestGrid.setHgap(10);
         managingGuestGrid.setStyle("-fx-background-color: #333333;");
         
         //top grid
         GridPane managingGuestGridSearch =  new GridPane();
         managingGuestGridSearch.setVgap(100 );
         managingGuestGridSearch.setHgap(100);
         managingGuestGridSearch.setPadding(new Insets(5, 5, 5, 5));
         managingGuestGridSearch.setAlignment(Pos.TOP_CENTER);
         
         //labels
         Label adminNameLabel = new Label("Name: "+admin.getName());
         Label adminIDLabel = new Label("ID: "+admin.getId());
         adminNameLabel.setStyle("-fx-text-fill: #FFFFFF;");
         adminIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
         
         //left grid Buttons
         Button guestWithMaxBookingsButton = new Button("Guest with The Maxmim Booking");
         Button guestWithMaxRevenueButton = new Button("Guest With The Most Revenue");
         Button backButton = new Button("<- Back");
         backButton.setScaleX(1.35);
         backButton.setScaleY(1.1);
         guestWithMaxBookingsButton.setOnAction(eh->{
           Alert guestWithMaxBookingsAlert = new Alert(AlertType.INFORMATION, admin.GuestWithMaxBookings());
           guestWithMaxBookingsAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
           guestWithMaxBookingsAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
           guestWithMaxBookingsAlert.setTitle("Guest With Maximum Bookings");
           guestWithMaxBookingsAlert.setHeaderText("Guest With Maximum Bookings Details Are : ");
           guestWithMaxBookingsAlert.showAndWait();
         });
         guestWithMaxRevenueButton.setOnAction(eh->{
           Alert guestWithMaxRevenueAlert = new Alert(AlertType.INFORMATION, admin.GuestWithMaxRevenue());
           guestWithMaxRevenueAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
           guestWithMaxRevenueAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
           guestWithMaxRevenueAlert.setTitle("Guest With Maximum Revenue Generated");
           guestWithMaxRevenueAlert.setHeaderText("Guest With Maximum Revenue Generated Details Are : ");
           guestWithMaxRevenueAlert.showAndWait();
         });
         backButton.setOnAction(eh -> {
         adminForm(primaryStage, admin);
         });
         
         // tabel
         ObservableList<Map.Entry<String, Guest>> items = FXCollections.observableArrayList(admin.getGuests().entrySet());
         TableView<HashMap.Entry<String, Guest>> guestTableView = new TableView(items);
         guestTableView.setEditable(true);
        
         TableColumn<Map.Entry<String, Guest>, String> guestIdColumn = new TableColumn<>("Key");
         guestIdColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String> guest) {
                return new SimpleStringProperty(guest.getValue().getKey());
            }
        });
         
         TableColumn<Map.Entry<String, Guest>, String> guestUsernameColumn = new TableColumn<>("Username");
         guestUsernameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String> guest) {
                return new SimpleStringProperty(guest.getValue().getValue().getUsername());
            }
        });
        
         TableColumn<Map.Entry<String, Guest>, String> guestNameColumn = new TableColumn<>("Name");
         guestNameColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String>, ObservableValue<String>>() {

            @Override
            public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Guest>, String> guest) {
                return new SimpleStringProperty(guest.getValue().getValue().getName());
            }
        });
         
         TableColumn<Map.Entry<String, Guest>, Integer> guestNumberOfBookingsColumn = new TableColumn<>("Number Of Bookings");
         guestNumberOfBookingsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Guest>, Integer>, ObservableValue<Integer>>(){
             
             @Override
             public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Guest>, Integer> guest){
                 return new ReadOnlyObjectWrapper<Integer>(guest.getValue().getValue().getBookings().size());
             }
         });
         
         TableColumn<Map.Entry<String, Guest>, Double> guestRevenueGeneratedColumn = new TableColumn<>("Revenue Generated");
         guestRevenueGeneratedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Guest>, Double>, ObservableValue<Double>>(){
             
             @Override
             public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Guest>, Double> guest){
                 return new ReadOnlyObjectWrapper<Double>(guest.getValue().getValue().getRevenueGenerated());
             }
         });
         
         guestTableView.getColumns().addAll(guestIdColumn,guestUsernameColumn,guestNameColumn, guestNumberOfBookingsColumn, guestRevenueGeneratedColumn);
         guestTableView.setRowFactory(new Callback<TableView<Map.Entry<String, Guest>>, TableRow<Map.Entry<String, Guest>>>(){
             
             @Override
             public TableRow<Map.Entry<String, Guest>> call(TableView<Map.Entry<String, Guest>> guestTableView){
                 TableRow<Map.Entry<String, Guest>> row = new TableRow<>();
                 
                 ContextMenu rowMenu = new ContextMenu();
                 
                 //Context Menu Items
                 MenuItem editName = new MenuItem("Edit Name");
                 MenuItem viewBookings = new MenuItem("View Bookings Made");
                 MenuItem removeGuest = new MenuItem("Remove Guest");
                 
                 //event handeling
                 editName.setOnAction(eh -> {
                    TextInputDialog changeNameDialogBox = new TextInputDialog("Please Enter The New Name : ");
                    changeNameDialogBox.setHeaderText("Change Name");
                    changeNameDialogBox.setTitle("Change Name");
                    changeNameDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                    changeNameDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    Optional<String> result = changeNameDialogBox.showAndWait();
                    if(result.isPresent()){
                        if(!changeNameDialogBox.getEditor().getText().isBlank() && !changeNameDialogBox.getEditor().getText().toString().equals("Please Enter The New Name : ") ){
                            admin.editGuestName(row.getItem().getKey(), changeNameDialogBox.getEditor().getText().toString());
                            admin.save();
                            guestTableView.refresh();
                        } 
                    }   
                 });
                 viewBookings.setOnAction(eh -> {
                   // handelha m3 boody lzm stage gdyd
                    BorderPane bookingsStageBorder = new BorderPane(); 
                    GridPane bookingsGrid = new GridPane();
                    bookingsGrid.setAlignment(Pos.CENTER);
                    bookingsGrid.setVgap(10);
                    bookingsGrid.setHgap(10);
                    bookingsGrid.setStyle("-fx-background-color: #333333;");
                    bookingsStageBorder.setStyle("-fx-background-color: #333333;");

                    Scene bookingsScene = new Scene(bookingsStageBorder, 900, 800);
                    Stage bookingsStage = new Stage();
                    bookingsStage.setScene(bookingsScene);
                    bookingsStage.setTitle("Guest's Bookings Page");
                    
                    TableView<Map.Entry<String, Booking>> bookingsTableView =  new TableView<>();
                    bookingsTableView.setEditable(true);
                    ObservableList<Map.Entry<String , Booking>> items = FXCollections.observableArrayList(row.getItem().getValue().getBookings().entrySet());
                    bookingsTableView.setItems(items);
                    
                    
                    TableColumn<Map.Entry<String, Booking>, String> idTableColumn = new TableColumn<>("Key"); 
                    idTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getKey());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> receptionistIDTableColumn = new TableColumn<>("Receptionist's ID"); 
                    receptionistIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getValue().getResecptionist().getId());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> guestIDTableColumn = new TableColumn<>("Guest's ID");
                    guestIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getValue().getGuest().getId());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> tripIDTableColumn = new TableColumn<>("Trip ID");
                    tripIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            return new SimpleStringProperty(booking.getValue().getValue().getTrip().getId());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Date> bookingDateTableColumn = new TableColumn<>("Booking Date");
                    bookingDateTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date>, ObservableValue<Date>>(){
                        @Override
                        public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date> booking){
                            return new ReadOnlyObjectWrapper<Date>(booking.getValue().getValue().getBookingDate());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Double> paymentAmountTableColumn = new TableColumn<>("Payment Amount");
                    paymentAmountTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double>, ObservableValue<Double>>(){
                        @Override
                        public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double> booking){
                            return new ReadOnlyObjectWrapper<Double>(booking.getValue().getValue().getPaymentAmount());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Integer> seatNumberTableColumn = new TableColumn<>("Seat Number");
                    seatNumberTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getSeatNumber());
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, String> mealChoiceTableColumn = new TableColumn<>("Meal Choice");
                    mealChoiceTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            if(booking.getValue().getValue().isMealChoice()){
                                return new SimpleStringProperty("Yes");
                            }
                            else{
                                return new SimpleStringProperty("No");
                            }
                        }
                    });
                    
                    TableColumn<Map.Entry<String, Booking>, Integer> ratingTableColumn = new TableColumn<>("Rating");
                    ratingTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getRate());
                        }
                    });
                    
                    
                    bookingsTableView.getColumns().addAll(idTableColumn, receptionistIDTableColumn, guestIDTableColumn, tripIDTableColumn, bookingDateTableColumn, paymentAmountTableColumn, seatNumberTableColumn, mealChoiceTableColumn, ratingTableColumn);
                    
                    bookingsStageBorder.setCenter(bookingsTableView);
                    bookingsStage.showAndWait();
                    
                 });
                 removeGuest.setOnAction(eh -> {
                  Alert removalWarningAlert = new Alert(AlertType.CONFIRMATION, "Are You Sure !, Any Data Depending On This Entry Will Disapear And Will Show As Empty");
                    removalWarningAlert.setTitle("Are You Sure !");
                    removalWarningAlert.setHeaderText("Are You Sure !");
                    removalWarningAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    removalWarningAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    Optional<ButtonType> r = removalWarningAlert.showAndWait();
                    if(r.get() == ButtonType.OK){
                        
                        admin.removeGuest(row.getItem().getKey());
                        admin.save();
                        guestTableView.setItems(FXCollections.observableArrayList(admin.getGuests().entrySet()));
                    }   
                 });
                 
                 rowMenu.getItems().addAll(editName, viewBookings, removeGuest);
                 
                 row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                 return row;
             }
         });
         
        
         // sreach stuff 
         Button showOriginalListButton = new Button("Original List");
         Button searchButton = new Button("Search"); 
         Button addGuestButton = new Button("Add Guest");
         searchButton.setPrefWidth(100);
         showOriginalListButton.setPrefWidth(100);
        
         ArrayList<String> guestSearchFields = new ArrayList();
         guestSearchFields.add("ID");
         guestSearchFields.add("Name");
         guestSearchFields.add("UserName");
         guestSearchFields.add("Number Of Bookings");
         guestSearchFields.add("Revenue Generated");
         ComboBox searchCB = new ComboBox(FXCollections.observableArrayList(guestSearchFields));
         searchCB.setPromptText("Search By...");
        
         showOriginalListButton.setOnAction(eh -> {
            guestTableView.setItems(FXCollections.observableArrayList(admin.getGuests().entrySet()));
         });
         searchButton.setOnAction(eh->{
          if(searchCB.getValue() != null){
                switch(searchCB.getValue().toString()){
                    case "ID" :
                        TextInputDialog idSearchDialogBox = new TextInputDialog("Please Enter the Guest ID : ");
                        idSearchDialogBox.setHeaderText("Search By ID");
                        idSearchDialogBox.setTitle("Search By ID");
                        idSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        idSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> idResult = idSearchDialogBox.showAndWait();
                        if(idResult.isPresent()){
                             if(idResult.isPresent()){if(!idSearchDialogBox.getEditor().getText().isBlank() && idSearchDialogBox.getEditor().getText().length() == 5 && isNumeric(idSearchDialogBox.getEditor().getText()) && !idSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Guest ID : ")){
                                guestTableView.setItems(FXCollections.observableArrayList(admin.searchGuestByID(idSearchDialogBox.getEditor().getText())));
                            }
                            else{
                                Alert idAlert = new Alert(AlertType.WARNING, "Invalid ID To Search For");
                                idAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                idAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                idAlert.showAndWait();
                            }
                        }
                        break;
                        }
                    case "Name" : 
                        TextInputDialog nameSearchDialogBox = new TextInputDialog("Please Enter the Guest Name : ");
                        nameSearchDialogBox.setHeaderText("Search By Name");
                        nameSearchDialogBox.setTitle("Search By Name");
                        nameSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        nameSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> nameResult = nameSearchDialogBox.showAndWait();
                        if(nameResult.isPresent()){
                            if(!nameSearchDialogBox.getEditor().getText().isBlank() && !nameSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Guest Name : ")){
                                guestTableView.setItems(FXCollections.observableArrayList(admin.searchGuestByName(nameSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert startPointSearchAlert = new Alert(AlertType.WARNING, "Invalid Name To Search For");
                                startPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                startPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                startPointSearchAlert.showAndWait();
                            }
                        }
                        break;
                        
                    case "UserName" :
                        TextInputDialog usernameSearchDialogBox = new TextInputDialog("Please Enter the Guest Username : ");
                        usernameSearchDialogBox.setHeaderText("Search By Username");
                        usernameSearchDialogBox.setTitle("Search By username");
                        usernameSearchDialogBox.getDialogPane().setStyle("-fx-background-color: #333333;");
                        usernameSearchDialogBox.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        Optional<String> usernameResult = usernameSearchDialogBox.showAndWait();
                        if(usernameResult.isPresent()){
                            if(!usernameSearchDialogBox.getEditor().getText().isBlank() && !usernameSearchDialogBox.getEditor().getText().toString().equals("Please Enter the Receptionist Username : ")){
                                guestTableView.setItems(FXCollections.observableArrayList(admin.searchGuestByUsername(usernameSearchDialogBox.getEditor().getText().toString())));
                            }
                            else{
                                Alert startPointSearchAlert = new Alert(AlertType.WARNING, "Invalid Username To Search For");
                                startPointSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                startPointSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                startPointSearchAlert.showAndWait();
                            }
                        }
                        break;
                    case "Number Of Bookings" : 
                        Dialog<Pair<Integer, Integer>> searchGuestsByNumberOfBookingsDialog = new Dialog<>();
                        searchGuestsByNumberOfBookingsDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchGuestsByNumberOfBookings = new GridPane();
                        gridPaneForSearchGuestsByNumberOfBookings.setHgap(10);
                        gridPaneForSearchGuestsByNumberOfBookings.setVgap(10);
                        gridPaneForSearchGuestsByNumberOfBookings.setPadding(new Insets(20, 150, 10, 10));

                        TextField from = new TextField();
                        from.setPromptText("From");
                        TextField to = new TextField();
                        to.setPromptText("To");

                        Label fromLabel = new Label("From : ");
                        fromLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel = new Label("To : ");
                        toLabel.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchGuestsByNumberOfBookings.add(fromLabel, 0, 0);
                        gridPaneForSearchGuestsByNumberOfBookings.add(from, 1, 0);
                        gridPaneForSearchGuestsByNumberOfBookings.add(toLabel, 2, 0);
                        gridPaneForSearchGuestsByNumberOfBookings.add(to, 3, 0);
                        gridPaneForSearchGuestsByNumberOfBookings.setStyle("-fx-background-color: #333333;");
                        
                        searchGuestsByNumberOfBookingsDialog.getDialogPane().setContent(gridPaneForSearchGuestsByNumberOfBookings);
                        
                        searchGuestsByNumberOfBookingsDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(Integer.parseInt(from.getText().toString()), Integer.parseInt(to.getText().toString()));
                            }
                            return null;
                        });
                        
                        Optional<Pair<Integer, Integer>> result = searchGuestsByNumberOfBookingsDialog.showAndWait();

                        result.ifPresent(pair -> {
                            if(isNumeric(from.getText().toString()) && isNumeric(to.getText().toString())){
                                guestTableView.setItems(FXCollections.observableArrayList(admin.searchGuestByNumberOfBookings(pair.getKey(), pair.getValue())));
                            }
                            else{
                                Alert numberOfBookingsSearchAlert = new Alert(AlertType.WARNING, "Invalid Number Of Bookings Range To Search For");
                                numberOfBookingsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfBookingsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfBookingsSearchAlert.showAndWait();
                            }
                        });
                        break;


                    case "Revenue Generated" :
                        Dialog<Pair<Double, Double>> searchGuestsByRevenueGeneratedDialog = new Dialog<>();
                        searchGuestsByRevenueGeneratedDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                        GridPane gridPaneForSearchGuestsByRevenueGenerated = new GridPane();
                        gridPaneForSearchGuestsByRevenueGenerated.setHgap(10);
                        gridPaneForSearchGuestsByRevenueGenerated.setVgap(10);
                        gridPaneForSearchGuestsByRevenueGenerated.setPadding(new Insets(20, 150, 10, 10));

                        TextField from2 = new TextField();
                        from2.setPromptText("From");
                        TextField to2 = new TextField();
                        to2.setPromptText("To");

                        Label fromLabel2 = new Label("From : ");
                        fromLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        Label toLabel2 = new Label("To : ");
                        toLabel2.setStyle("-fx-text-fill: #FFFFFF;");
                        
                        gridPaneForSearchGuestsByRevenueGenerated.add(fromLabel2, 0, 0);
                        gridPaneForSearchGuestsByRevenueGenerated.add(from2, 1, 0);
                        gridPaneForSearchGuestsByRevenueGenerated.add(toLabel2, 2, 0);
                        gridPaneForSearchGuestsByRevenueGenerated.add(to2, 3, 0);
                        gridPaneForSearchGuestsByRevenueGenerated.setStyle("-fx-background-color: #333333;");
                        
                        searchGuestsByRevenueGeneratedDialog.getDialogPane().setContent(gridPaneForSearchGuestsByRevenueGenerated);
                        
                        searchGuestsByRevenueGeneratedDialog.setResultConverter(dialogButton -> {
                            if (dialogButton.equals(ButtonType.OK)) {
                                return new Pair<>(Double.parseDouble(from2.getText().toString()), Double.parseDouble(to2.getText().toString()));
                            }
                            return null;
                        });
                        
                        Optional<Pair<Double, Double>> result2 = searchGuestsByRevenueGeneratedDialog.showAndWait();

                        result2.ifPresent(pair -> {
                            if(isNumericDouble(from2.getText().toString()) && isNumericDouble(to2.getText().toString())){
                                guestTableView.setItems(FXCollections.observableArrayList(admin.searchGuestByRevenueGenerated(pair.getKey(), pair.getValue())));
                            }
                            else{
                                Alert numberOfBookingsSearchAlert = new Alert(AlertType.WARNING, "Invalid RevenueGenerated Range To Search For");
                                numberOfBookingsSearchAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                                numberOfBookingsSearchAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                                numberOfBookingsSearchAlert.showAndWait();
                            }
                        });
                        break;
                }
            }
            else{
                 //alert hena please select field to search by
                Alert selectField = new Alert(AlertType.WARNING);
                selectField.getDialogPane().setStyle("-fx-background-color: #333333;");
                selectField.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                selectField.setContentText("Please Select Field To Search By.");
                selectField.showAndWait();
            }
        });
         
         addGuestButton.setOnAction(eh->{
            //4kl al so8yar al hytl3 lama ados 3ala al button 34an a3ml add
            BorderPane addGuestBorder = new BorderPane(); 
            GridPane addGuestGrid = new GridPane();
            addGuestGrid.setAlignment(Pos.CENTER);
            addGuestGrid.setVgap(10);
            addGuestGrid.setHgap(10);
            addGuestGrid.setStyle("-fx-background-color: #333333;");
            addGuestBorder.setStyle("-fx-background-color: #333333;");
              
            Scene addGuestScene = new Scene(addGuestBorder,500,400);
            Stage addButtonStage = new Stage();
            addButtonStage.setScene(addGuestScene);
            addButtonStage.setTitle("add Guest Page");
            
            //labels
             Label guestNameLabel = new Label("Guest Name");
             Label guestIDLabel = new Label("Guest ID");
             Label guestUsernameLabel = new Label("Guest Username");
             Label guestPasswordLabel = new Label("Guest Password");
             guestNameLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             guestIDLabel .setStyle("-fx-text-fill: #FFFFFF;"); 
             guestUsernameLabel .setStyle("-fx-text-fill: #FFFFFF;");
             guestPasswordLabel.setStyle("-fx-text-fill: #FFFFFF;");
            
            //textfiled
            TextField guestNameText = new TextField();
            TextField guestIDText = new TextField();
            TextField guestUsernameText = new TextField();
            TextField guestPasswordText = new TextField();
            
            //buttons
            Button addButton = new Button("Add Guest");
            Button eraseAddButton = new Button("Erase All");
            Button canceAddlButton = new Button ("Cancel");
            //hadel
            canceAddlButton.setOnAction(er->{
                addButtonStage.close();
            });
            
            eraseAddButton.setOnAction(er->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setHeaderText(null);
            alert.setContentText("Are You Sure!?");
            alert.getDialogPane().setStyle("-fx-background-color: #333333;");
            alert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
            alert.getButtonTypes().setAll(ButtonType.YES,ButtonType.NO);
            Optional <ButtonType> r = alert.showAndWait();
            if(  r.get() == ButtonType.YES){
                guestNameText.clear();
                guestIDText.clear();
                guestUsernameText.clear();
                guestPasswordText.clear();
            }else{
                alert.close();
            } 
        });
            
            addButton.setOnAction(er->{
            if(guestIDText.getText().toString().length() == 5 && isNumeric(guestIDText.getText().toString()) && !guestIDText.getText().isBlank() && !admin.getReceptionists().containsKey(guestIDText.getText().toString()) && !isNumeric(guestNameText.getText().toString()) && !guestNameText.getText().isBlank() && !guestPasswordText.getText().isBlank() && !guestUsernameText.getText().isBlank()){
             admin.addGuest(guestIDText.getText().toString(), guestUsernameText.getText().toString(),guestPasswordText.getText().toString(), guestNameText.getText().toString());
             guestTableView.setItems(FXCollections.observableArrayList(admin.getGuests().entrySet()));
             admin.save();
             addButtonStage.close();
            }
            else{
                //23ml alret warning hena
                Alert rulesAlert = new Alert(AlertType.WARNING);
                rulesAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                rulesAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                rulesAlert.setContentText(" Please be sure To Follow The Following Rules :  \n ID : Must Be 5 Digits And Doesn't Alresdy Belong to An Existing Receptionist \n Name : Must Contain At Least 1 Letter And/Or Special Character \n Username : Must Contain At Least 1 Letter And/Or Special Character \n password : MAke sure to fill the text box");
                rulesAlert.showAndWait();
            }
        });
        
        
            addGuestBorder.setCenter(addGuestGrid);
            addGuestGrid.add(guestIDLabel,0,0);
            addGuestGrid.add(guestIDText,1,0);
            addGuestGrid.add(guestNameLabel,0,1);
            addGuestGrid.add(guestNameText,1,1);
            addGuestGrid.add(guestUsernameLabel,0,2);
            addGuestGrid.add(guestUsernameText,1,2);
            addGuestGrid.add(guestPasswordLabel,0,3);
            addGuestGrid.add(guestPasswordText,1,3);
            addGuestGrid.add(addButton,0,4);
            addGuestGrid.add(eraseAddButton,1,4);
            addGuestGrid.add(canceAddlButton,2,4);
            addButtonStage.showAndWait();
            
        });
        
         //border
         managingGuestBorder.setCenter(guestTableView);
         managingGuestBorder.setLeft(managingGuestGrid);
         managingGuestBorder.setTop(managingGuestGridSearch);
         
         //top bar grid
         managingGuestGridSearch.add(searchCB, 1, 0);
         managingGuestGridSearch.add(searchButton, 2, 0);
         managingGuestGridSearch.add(showOriginalListButton, 3, 0);
         
         //left bar
         managingGuestGrid.add(addGuestButton, 0, 0);
         managingGuestGrid.add(adminIDLabel, 0, 2);
         managingGuestGrid.add(adminNameLabel, 0, 4);
         managingGuestGrid.add(guestWithMaxBookingsButton, 0, 6);
         managingGuestGrid.add(guestWithMaxRevenueButton, 0, 7);
         managingGuestGrid.add(backButton, 0, 25);
         
         
        //scene
        Scene guestScene = new Scene(managingGuestBorder, 900, 600);
        primaryStage.setScene(guestScene);
        primaryStage.setTitle("Manage Guests");
        
    }
    
    //Accounts forms
    //Admin form 
    public void adminForm(Stage primaryStage, Admin admin) {
        
                 //add logo
                 Image logo = new Image("file:redlogo.png"); 
                 ImageView logoViewer = new ImageView(logo);
                 
                 
                 // 4kl al form
                 BorderPane adminBorder = new BorderPane();
                 GridPane adminGrid = new GridPane();
                 adminGrid.setAlignment(Pos.CENTER);
                 adminGrid.setHgap(10);
                 adminGrid.setVgap(10);
                 adminGrid.setPadding(new Insets(25, 25, 25, 25));
                 adminGrid.setStyle("-fx-background-color: #333333;");
                 adminBorder.setStyle("-fx-background-color: #333333;");
                 
                 // left border buttons
                 Button manageVehclesButton =  new Button("Manage Vehcles");
                 Button manageTripsButton = new Button ("Manage Trips");
                 Button manageGuestsButton = new Button("Manage Guests");
                 Button manageReceptionistsButton = new Button("Manage Receptionists");
                 
                 //tnzemt al buttons
                 adminBorder.setCenter(adminGrid);
                 //adminBorder.setCenter(logoViewer);
                 adminGrid.add(logoViewer, 0, 0);
                 adminGrid.add(manageVehclesButton, 0, 1);
                 adminGrid.add(manageTripsButton,0,2);
                 adminGrid.add(manageReceptionistsButton,0,3);
                 adminGrid.add(manageGuestsButton,0,4);
                 
                 
                 //Event handle
                 manageVehclesButton.setOnAction(e -> {manageVehiclesMenue(primaryStage, admin);});
                 manageTripsButton.setOnAction(e -> {manageTripsMenue(primaryStage, admin);});
                 manageGuestsButton.setOnAction(e -> {manageGuestMenue( primaryStage ,  admin);});
                 manageReceptionistsButton.setOnAction(e -> {manageReceptionistsMenue(primaryStage, admin);});
                 
                 //scene and stage
                 Scene adminScene = new Scene(adminBorder, 900, 600);
                 primaryStage.setScene(adminScene);
                 primaryStage.setTitle("Admin page");
    }
    
    
    
    //Receptionist Form
    public void receptionistForm(Stage primaryStage, Receptionist receptionist){
         //4kl al from
         Stage addBookingStage = new Stage();
         //add logo 
         Image logo = new Image("file:redlogo.png");
         ImageView logoViewer = new ImageView(logo);
         
         //border 
         BorderPane receptionistBorder = new BorderPane();
         receptionistBorder.setStyle("-fx-background-color: #333333;");
         
         //left grid
         GridPane receptionistGrid = new GridPane();
         receptionistGrid.setPadding(new Insets(25, 25, 25, 25));
         receptionistGrid.setAlignment(Pos.TOP_LEFT);
         receptionistGrid.setVgap(10);
         receptionistGrid.setHgap(10);
         receptionistGrid.setStyle("-fx-background-color: #333333;");
         
       
         GridPane receptionistGridSearch =  new GridPane();
         receptionistGridSearch.setVgap(100 );
         receptionistGridSearch.setHgap(100);
         receptionistGridSearch.setPadding(new Insets(5, 5, 5, 5));
         receptionistGridSearch.setAlignment(Pos.TOP_CENTER);
         
         
         //left grid 
         Label receptionistIDLabel = new Label("ID: " + receptionist.getId());
         receptionistIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
         Label receptionistNameLabel = new Label("Name: " + receptionist.getName());
         receptionistNameLabel.setStyle("-fx-text-fill: #FFFFFF;");
         Button addBookingForGuest = new Button("Add Bookings For Guest");
         
         //tabel
         TableView<Map.Entry<String, Booking>> receptionistBookingsTableView = new TableView<>(FXCollections.observableArrayList(receptionist.getBookings().entrySet()));
         receptionistBookingsTableView.setEditable(true);
         
         TableColumn<Map.Entry<String, Booking>, String> idTableColumn = new TableColumn<>("Key");
         idTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
             @Override
             public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                 return new SimpleStringProperty(booking.getValue().getKey());
             }
         });
         
         TableColumn<Map.Entry<String, Booking>, String> guestIDTableColumn = new TableColumn<>("Guest's ID");
         guestIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
             @Override
             public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                 return new SimpleStringProperty(booking.getValue().getValue().getGuest().getId());
             }
         });
         
         TableColumn<Map.Entry<String, Booking>, String> tripIDTableColumn = new TableColumn<>("Trip ID");
         tripIDTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
             @Override
             public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
             return new SimpleStringProperty(booking.getValue().getValue().getTrip().getId());
             }
         });
         
         TableColumn<Map.Entry<String, Booking>, Date> bookingDateTableColumn = new TableColumn<>("Booking Date");
         bookingDateTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date>, ObservableValue<Date>>(){
                        @Override
                        public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date> booking){
                            return new ReadOnlyObjectWrapper<Date>(booking.getValue().getValue().getBookingDate());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Double> paymentAmountTableColumn = new TableColumn<>("Payment Amount");
         paymentAmountTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double>, ObservableValue<Double>>(){
                        @Override
                        public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double> booking){
                            return new ReadOnlyObjectWrapper<Double>(booking.getValue().getValue().getPaymentAmount());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Integer> seatNumberTableColumn = new TableColumn<>("Seat Number");
         seatNumberTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getSeatNumber());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, String> mealChoiceTableColumn = new TableColumn<>("Meal Choice");
         mealChoiceTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            if(booking.getValue().getValue().isMealChoice()){
                                return new SimpleStringProperty("Yes");
                            }
                            else{
                                return new SimpleStringProperty("No");
                            }
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Integer> ratingTableColumn = new TableColumn<>("Rating");
         ratingTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getRate());
                        }
                    });
         
         receptionistBookingsTableView.getColumns().addAll(idTableColumn, tripIDTableColumn, bookingDateTableColumn, paymentAmountTableColumn, seatNumberTableColumn, mealChoiceTableColumn, ratingTableColumn);
         
         receptionistBookingsTableView.setRowFactory(new Callback<TableView<Map.Entry<String, Booking>>, TableRow<Map.Entry<String, Booking>>>(){
         
             @Override
             public TableRow<Map.Entry<String, Booking>> call(TableView<Map.Entry<String, Booking>> tableView){
                 
                 TableRow<Map.Entry<String, Booking>> row = new TableRow<>();
                 
                 ContextMenu rowMenu = new ContextMenu();
                 
                 //Context Menu Items
                 MenuItem editSeatNumber = new MenuItem("Change Seat Number");
                 MenuItem editMealChoice = new MenuItem("Change Meal Choice");
                 MenuItem cancelBooking = new MenuItem("Cancel Booking");
                 
                 //event handeling
                 editSeatNumber.setOnAction(eh -> {
                     TextInputDialog newSeatInputDialog = new TextInputDialog("Please Enter A New Vild Seat : ");
                     newSeatInputDialog.setTitle("Change Seat Number");
                     newSeatInputDialog.getDialogPane().setStyle("-fx-background-color: #333333;");
                     newSeatInputDialog.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                     Optional<String> r = newSeatInputDialog.showAndWait();
                     if(r.isPresent()){
                         if(isNumeric(r.get())){
                             receptionist.setPrefrenceSeatNumberForGuest(row.getItem().getValue().getGuest().getId(), row.getItem().getKey(), Integer.parseInt(r.get()));
                         }
                         else{
                             Alert invalidseatNumberAlert = new Alert(AlertType.ERROR, "Please Make Sure To Enter A Number !");
                             invalidseatNumberAlert.setTitle("Invalid Seat Number");
                             invalidseatNumberAlert.setHeaderText("Invalid New Seat Number !");
                             invalidseatNumberAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                             invalidseatNumberAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                             invalidseatNumberAlert.showAndWait();
                         }
                     }
                 });
                 editMealChoice.setOnAction(eh -> {
                     receptionist.setPrefrenceMealChoice(row.getItem().getValue().getGuest().getId(), row.getItem().getKey(), !row.getItem().getValue().isMealChoice());
                 });
                 cancelBooking.setOnAction(eh -> {
                     Alert cancelBookingAlert = new Alert(AlertType.CONFIRMATION, "Are You Sure ?!");
                     cancelBookingAlert.setTitle("Cancel Booking Confirmation");
                     cancelBookingAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                     cancelBookingAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                     Optional<ButtonType> r = cancelBookingAlert.showAndWait();
                     if(r.get() == ButtonType.OK){
                         receptionist.cancelBooking(row.getItem().getValue().getGuest().getId(), row.getItem().getKey());
                         tableView.setItems(FXCollections.observableArrayList(receptionist.getBookings().entrySet()));
                         tableView.refresh();
                     }
                 });
                 
                 rowMenu.getItems().addAll(editSeatNumber, editMealChoice, cancelBooking);
                 
                 row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                 return row;
             }
         });
         
         
         addBookingForGuest.setOnAction(e->{
             
             //left grids
             GridPane addBookingForGuestGrid = new GridPane();
             addBookingForGuestGrid.setPadding(new Insets(25, 25, 25, 25));
             addBookingForGuestGrid.setAlignment(Pos.CENTER_LEFT);
             addBookingForGuestGrid.setVgap(10);
             addBookingForGuestGrid.setHgap(10);
             addBookingForGuestGrid.setStyle("-fx-background-color: #333333;");
             //Border
             BorderPane addBookingForGuestBorder = new BorderPane();
             addBookingForGuestBorder.setStyle("-fx-background-color: #333333;");
             
             //top grid
             GridPane addBookingForGuestSearchGrid =  new GridPane();
             addBookingForGuestSearchGrid.setVgap(100 );
             addBookingForGuestSearchGrid.setHgap(100);
             addBookingForGuestSearchGrid.setPadding(new Insets(5, 5, 5, 5));
             addBookingForGuestSearchGrid.setAlignment(Pos.TOP_CENTER);
             
             
             
             
             //label
             Label tripIDLabel = new Label("Trip ID");
             tripIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label startPointLabel = new Label("Start Point");
             startPointLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label endPointLabel = new Label("End Point");
             endPointLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label minPriceLabel = new Label("Minimun Price");
             minPriceLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label maxPriceLabel = new Label("Maximum Price");
             maxPriceLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label vehicleCategoryLabel = new Label("Vehicle Category");
             vehicleCategoryLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label startDateLabel = new Label("Start Date");
             startDateLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label endDateLabel = new Label("End Date");
             endDateLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label mealAvilibaleLabel =  new Label("Meal Available");
             mealAvilibaleLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label withMealLabel = new Label("With");
             withMealLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label withoutMealLabel = new Label("Without");
             withoutMealLabel.setStyle("-fx-text-fill: #FFFFFF;");
             Label numberOfSeatsAvilibaleLabel = new Label("Minmum Number Of Seats");
             numberOfSeatsAvilibaleLabel.setStyle("-fx-text-fill: #FFFFFF;");
             
             //search stuff
             TextField tripsIDTextField = new TextField();
             TextField startPointTextField = new TextField();
             TextField endPointTextField = new TextField();
             TextField minPriceTextField = new TextField();
             TextField maxPriceTextField = new TextField();
             TextField minNumberOfSeatsAvilibaleTextField = new TextField();
             ArrayList<String> categoeies = new ArrayList();
             categoeies.add("Bus");
             categoeies.add("Mini Bus");
             categoeies.add("Super Jet");
             categoeies.add("Private Car");
             ComboBox vehicleCategoryCB = new ComboBox(FXCollections.observableArrayList(categoeies));
             //date
             DateTimePicker from = new DateTimePicker();
             from.setPromptText("From");
             DateTimePicker to = new DateTimePicker();
             to.setPromptText("To");
             //Check box
             CheckBox withMealCheckBox = new CheckBox();
             CheckBox withoutMealCheckBox = new CheckBox();
             withMealCheckBox.setSelected(true);
             withoutMealCheckBox.setSelected(true);
             
             
             //Button
             Button searchButton =  new Button("Search");
             Button eraseAllButton = new Button("Reset All");
             Button confirmTripButton = new Button("Confirm Selected Trip");
             
             
             //table
             ObservableList items = FXCollections.observableArrayList(receptionist.getTrips().entrySet());
             TableView<Map.Entry<String, Trip>> tripsTableView = new TableView<>(items);
             tripsTableView.setEditable(true);
             
             TableColumn<Map.Entry<String, Trip>, String> tripIdColumn = new TableColumn<>("Key");
             tripIdColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>() {

                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                    return new SimpleStringProperty(Trip.getValue().getKey());
                }
             });

             TableColumn<Map.Entry<String, Trip>, String> tripStartPointColumn = new TableColumn<>("Start Point");
             tripStartPointColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                    return new SimpleStringProperty(Trip.getValue().getValue().getStartPoint());
                }
             });

             TableColumn<Map.Entry<String, Trip>, String> tripEndPointColumn = new TableColumn<>("End Point");
             tripEndPointColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {
                    return new SimpleStringProperty(Trip.getValue().getValue().getEndPoint());
                }
             });

            TableColumn<Map.Entry<String, Trip>, Date> tripStartDateColumn = new TableColumn<>("Start Date");
            tripStartDateColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date>, ObservableValue<Date>>(){
                @Override
                public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date> Trip) {
                    return new ReadOnlyObjectWrapper<Date>(Trip.getValue().getValue().getStartDate());
                }
            });

            TableColumn<Map.Entry<String, Trip>, Date> tripEndDateColumn = new TableColumn<>("End Date");
            tripEndDateColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date>, ObservableValue<Date>>(){
                @Override
                public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Date> Trip) {
                    return new ReadOnlyObjectWrapper<Date>(Trip.getValue().getValue().getEndDate());
                }
            });

            TableColumn<Map.Entry<String, Trip>, String> tripVehicleUsedColumn = new TableColumn<>("Vehicle Used");
            tripVehicleUsedColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip) {

                    return new SimpleStringProperty(Trip.getValue().getValue().getVehicle().getId());
                }
            });

            TableColumn<Map.Entry<String, Trip>, Double> tripPriceColumn = new TableColumn<>("Price");
            tripPriceColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double>, ObservableValue<Double>>(){
                @Override
                public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, Double> Trip) {
                    return new ReadOnlyObjectWrapper<Double>(Trip.getValue().getValue().getPrice());
                }
            });

            TableColumn<Map.Entry<String, Trip>, String> tripNumberOfBookingsColumn = new TableColumn<>("Number Of Bookings");
            tripNumberOfBookingsColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip){
                    return new SimpleStringProperty(Integer.toString(Trip.getValue().getValue().getBookings().size()) + " / " + Integer.toString(Trip.getValue().getValue().getSeats().size()));
                }
            });

            TableColumn<Map.Entry<String, Trip>, String> tripMealAvailabilityColumn = new TableColumn<>("Meal Available");
            tripMealAvailabilityColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String>, ObservableValue<String>>(){
                @Override
                public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Trip>, String> Trip){
                    if(Trip.getValue().getValue().isMealAvailable()){
                        return new SimpleStringProperty("Yes");
                    }
                    else{
                        return new SimpleStringProperty("No");
                    }
                }
            });
            
            
            
            tripsTableView.getColumns().addAll(tripIdColumn, tripVehicleUsedColumn, tripStartPointColumn, tripEndPointColumn, tripStartDateColumn, tripEndDateColumn, tripMealAvailabilityColumn, tripNumberOfBookingsColumn, tripPriceColumn);
            tripsTableView.setRowFactory(new Callback<TableView<Map.Entry<String, Trip>>, TableRow<Map.Entry<String, Trip>>>(){
                
                @Override
                public TableRow<Map.Entry<String, Trip>> call(TableView<Map.Entry<String, Trip>> tableView){
                    TableRow<Map.Entry<String, Trip>> row = new TableRow<>();
                    
                    ContextMenu rowMenu = new ContextMenu();
                 
                    //Context Menu Items
                    MenuItem viewSeats = new MenuItem("Check Seats");
                    
                    //event handeling
                    viewSeats.setOnAction(eh -> {
                        BorderPane seatsStageBorder = new BorderPane(); 
                        GridPane seatsGrid = new GridPane();
                        seatsGrid.setAlignment(Pos.CENTER);
                        seatsGrid.setVgap(10);
                        seatsGrid.setHgap(10);
                        seatsGrid.setStyle("-fx-background-color: #333333;");
                        seatsStageBorder.setStyle("-fx-background-color: #333333;");

                        Scene seatsScene = new Scene(seatsStageBorder, 900, 800);
                        Stage seatStage = new Stage();
                        seatStage.setScene(seatsScene);
                        seatStage.setTitle("Seat Tabel Page");

                        //seat tabel
                        ObservableList<Map.Entry<Integer, Boolean>> items = FXCollections.observableArrayList(row.getItem().getValue().getSeats().entrySet());
                        TableView<Map.Entry<Integer, Boolean>> seatsTableView = new TableView(items);

                        TableColumn<Map.Entry<Integer, Boolean>, Integer> number = new TableColumn<>("Seat Number");
                        number.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, Integer>, ObservableValue<Integer>>(){
                            @Override 
                            public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, Integer> seat){
                                return new ReadOnlyObjectWrapper<Integer>(seat.getValue().getKey());
                            }
                    });

                        TableColumn<Map.Entry<Integer, Boolean>, String> state = new TableColumn<>("Seat Booked");
                        state.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<Integer, Boolean>, String> seat){
                            if(seat.getValue().getValue()){
                             return new SimpleStringProperty("No");
                            }
                            else{
                                return new SimpleStringProperty("Yes");
                            }
                        }
                        });

                        seatsTableView.getColumns().addAll(number, state);

                        seatsStageBorder.setCenter(seatsTableView);
                        seatStage.showAndWait();
                    });
                    
                    rowMenu.getItems().add(viewSeats);
                    
                    row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                    return row;
                }
            });
            
            searchButton.setOnAction(eh->{
                 Alert errorAlert =new Alert(AlertType.ERROR, "sample text here");
                 errorAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                 errorAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                 
                 
                 List<Map.Entry<String, Trip>> searchedTrips = new ArrayList(receptionist.getTrips().entrySet());
                 if(!tripsIDTextField.getText().isBlank()){
                     if(tripsIDTextField.getText().toString().length() == 5 && isNumeric(tripsIDTextField.getText().toString())){
                         searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().getId().equals(tripsIDTextField.getText().toString())).collect(Collectors.toList());
                     }
                     else{
                         errorAlert.setTitle("Invalid ID");
                         errorAlert.setHeaderText("ERROR : Invalid ID");
                         errorAlert.setContentText("Please Make Sure That The ID is Exactly 5 Digits !");
                         errorAlert.showAndWait();
                     }
                 }
                 if(!startPointTextField.getText().isBlank()){
                     searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().getStartPoint().contains(startPointTextField.getText().toString())).collect(Collectors.toList());
                 }
                 if(!endPointTextField.getText().isBlank()){
                     searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().getEndPoint().contains(endPointTextField.getText().toString())).collect(Collectors.toList());
                 }
                 if(!minPriceTextField.getText().isBlank() || !maxPriceTextField.getText().isBlank()){
                     if(!maxPriceTextField.getText().isBlank() && !minPriceTextField.getText().isBlank()){
                        if(isNumericDouble(minPriceTextField.getText().toString()) && isNumericDouble(minPriceTextField.getText().toString())){
                            searchedTrips = searchedTrips.stream().filter(trip -> (trip.getValue().getPrice() >= Double.parseDouble(minPriceTextField.getText().toString()) && (trip.getValue().getPrice() <= Double.parseDouble(maxPriceTextField.getText().toString())))).collect(Collectors.toList());
                        }
                        else{
                            errorAlert.setTitle("Invalid Prices");
                            errorAlert.setHeaderText("ERROR : Invalid Prices");
                            errorAlert.setContentText("Please Make Sure To Have Both Price Values As Numbers !");
                            errorAlert.showAndWait();
                        }
                     }
                     else{
                            errorAlert.setTitle("Invalid Field Entry");
                            errorAlert.setHeaderText("ERROR : Field Entry");
                            errorAlert.setContentText("Please Make Sure To Have Both Minimum And Maximum Prices Entered !");
                            errorAlert.showAndWait();
                     }
                 }
                 if(!minNumberOfSeatsAvilibaleTextField.getText().isBlank()){
                     if(isNumeric(minNumberOfSeatsAvilibaleTextField.getText().toString())){
                         searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().getNumberOfSeatsRemaining() >= Integer.parseInt(minNumberOfSeatsAvilibaleTextField.getText().toString())).collect(Collectors.toList());
                     }
                     else{
                            errorAlert.setTitle("Invalid Number Of Seats");
                            errorAlert.setHeaderText("ERROR : Number Of Seats");
                            errorAlert.setContentText("Please Make Sure That The Number Of Seats Is An Integer !");
                            errorAlert.showAndWait();
                     }
                 }
                 if(vehicleCategoryCB.getValue() != null){
                     searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().getVehicle().getCategory().equals(vehicleCategoryCB.getValue().toString())).collect(Collectors.toList());
                 }
                 if(from.getValue() != null || to.getValue() != null){
                     if(from.getValue() != null && to.getValue() != null){
                         final Date startDate = Date.from(from.getDateTimeValue().toInstant(ZoneOffset.UTC));
                         final Date endDate = Date.from(to.getDateTimeValue().toInstant(ZoneOffset.UTC));
                         searchedTrips = searchedTrips.stream().filter(trip -> (startDate.compareTo(trip.getValue().getStartDate()) <= 0) && (endDate.compareTo(trip.getValue().getEndDate()) >= 0)).collect(Collectors.toList());
                     }
                     else{
                         errorAlert.setTitle("Invalid Field Entry");
                         errorAlert.setHeaderText("ERROR : Field Entry");
                         errorAlert.setContentText("Please Make Sure That Both The Start Date And The End Date Are Entered !");
                         errorAlert.showAndWait();
                     }
                 }
                 if(!withMealCheckBox.isSelected() || !withoutMealCheckBox.isSelected()){
                     if(!withMealCheckBox.isSelected() && !withoutMealCheckBox.isSelected()){
                         errorAlert.setTitle("Invalid Field Entry");
                         errorAlert.setHeaderText("ERROR : Field Entry");
                         errorAlert.setContentText("Please Make Sure That At Least One Meal Option Is Selected !, The List Will Default Back To Show Both Options.");
                         errorAlert.showAndWait();
                         withMealCheckBox.setSelected(true);
                         withoutMealCheckBox.setSelected(true);
                     }
                     else if(!withMealCheckBox.isSelected()){
                         searchedTrips = searchedTrips.stream().filter(trip -> !trip.getValue().isMealAvailable()).collect(Collectors.toList());
                     }
                     else{
                         searchedTrips = searchedTrips.stream().filter(trip -> trip.getValue().isMealAvailable()).collect(Collectors.toList());
                     }
                 }
                 
                 ObservableList searchedItems = FXCollections.observableArrayList(searchedTrips);
                 tripsTableView.setItems(searchedItems);
             });
            eraseAllButton.setOnAction(eh->{
                tripsIDTextField.clear();
                startPointTextField.clear();
                endPointTextField.clear();
                minPriceTextField.clear();
                maxPriceTextField.clear();
                minNumberOfSeatsAvilibaleTextField.clear();
                vehicleCategoryCB.getSelectionModel().select(null);
                from.getEditor().clear();
                from.setValue(null);
                to.getEditor().clear();
                to.setValue(null);
                withMealCheckBox.setSelected(true);
                withoutMealCheckBox.setSelected(true);
                
                ObservableList orignalItems = FXCollections.observableArrayList(receptionist.getTrips().entrySet());
                tripsTableView.setItems(orignalItems);
            });
            confirmTripButton.setOnAction(eh -> {
                
                if(tripsTableView.getSelectionModel().getSelectedItem() != null){
                    Trip selectedTrip = tripsTableView.getSelectionModel().getSelectedItem().getValue();
                    
                    GridPane confirmtripButtonGrid = new GridPane();
                    confirmtripButtonGrid.setPadding(new Insets(25, 25, 25, 25));
                    confirmtripButtonGrid.setAlignment(Pos.CENTER);
                    confirmtripButtonGrid.setVgap(10);
                    confirmtripButtonGrid.setHgap(10);
                    confirmtripButtonGrid.setStyle("-fx-background-color: #333333;");
                    Label bookingIDLabel = new Label("Booking ID");
                    Label guestIDLabel = new Label("Guest ID");
                    Label seatNumberLabel = new Label("Seat Number");
                    Label mealChoiceLabel = new Label("With Meal?");
                    Label mealNotAvailiable = new Label("Sorry No Meals Are Not Availiable For This Trip"); 
                    bookingIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    guestIDLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    seatNumberLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    mealChoiceLabel.setStyle("-fx-text-fill: #FFFFFF;");
                    mealNotAvailiable.setStyle("-fx-text-fill: #FFFFFF;");
                    
                    TextField bookingIDTextFiled = new TextField();
                    TextField guestIDTextFiled = new TextField();
                    TextField seatNumberTextFiled = new TextField();
                    CheckBox mealChoiceCheckBox = new CheckBox();
                    Button addButton = new Button("Add Booking");
                    
                    addButton.setOnAction(es->{
                        Alert errorAlert =new Alert(AlertType.ERROR, "sample text here");
                        errorAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                        errorAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                        if(!bookingIDTextFiled.getText().isBlank() || !guestIDTextFiled.getText().isBlank() || !seatNumberTextFiled.getText().isBlank() || !receptionist.getBookings().containsKey(bookingIDTextFiled.getText().toString())){
                            if(bookingIDTextFiled.getText().toString().length() == 5 && isNumeric(bookingIDTextFiled.getText().toString())){
                                if(guestIDTextFiled.getText().toString().length() == 5 && isNumeric(guestIDTextFiled.getText().toString()) && receptionist.getGuests().containsKey(guestIDTextFiled.getText().toString())){
                                    if(isNumeric(seatNumberTextFiled.getText().toString()) && selectedTrip.getVehicle().getNumberOfSeats() >= Integer.parseInt(seatNumberTextFiled.getText().toString()) && Integer.parseInt(seatNumberTextFiled.getText().toString()) > 0){
                                        if(selectedTrip.getSeats().get(Integer.parseInt(seatNumberTextFiled.getText().toString()))){
                                            receptionist.addBookingForGuest(guestIDTextFiled.getText().toString(), bookingIDTextFiled.getText().toString(), selectedTrip.getId(), new Date(), Integer.parseInt(seatNumberTextFiled.getText().toString()), mealChoiceCheckBox.isSelected());
                                            receptionistBookingsTableView.setItems(FXCollections.observableArrayList(receptionist.getBookings().entrySet()));
                                            receptionistBookingsTableView.refresh();
                                            addBookingStage.close();
                                        }
                                        else{
                                            errorAlert.setTitle("Seat Taken");
                                            errorAlert.setHeaderText("ERROR : Seat Taken");
                                            errorAlert.setContentText("Seat is Already Taken !");
                                            errorAlert.showAndWait();
                                            
                                        }
                                    }
                                    else{
                                        errorAlert.setTitle("Invalid Seat");
                                        errorAlert.setHeaderText("ERROR : Invalid Seat");
                                        errorAlert.setContentText("make Sure That Seat Number Is integer And That This Selected Seat Actually Exists in The Selected Trip !");
                                        errorAlert.showAndWait();
                                    }
                                }
                                else{
                                    errorAlert.setTitle("Invalid Guest ID");
                                    errorAlert.setHeaderText("ERROR : Invalid Guest ID");
                                    errorAlert.setContentText("Make Sure That Guest's ID  Is 5 Digits And Is A Guest ID For An Existing Guest Account !");
                                    errorAlert.showAndWait();
                                }
                            }
                            else{
                                errorAlert.setTitle("Invalid Booking ID");
                                errorAlert.setHeaderText("ERROR : Invalid Booking ID");
                                errorAlert.setContentText("Make Sure That Booking ID Is Exactly 5 Digits And Doesn't Already Exists For An Existing Booking!");
                                errorAlert.showAndWait();  
                            }
                        }
                        else{
                            errorAlert.setTitle("Invalid Field Entry");
                            errorAlert.setHeaderText("ERROR : Field Entry");
                            errorAlert.setContentText("All The Field Are Required, Please Make Sure To Fill All Of Them Out !");
                            errorAlert.showAndWait();  
                        }
                    });
                    
                    confirmtripButtonGrid.add(bookingIDLabel, 0, 0);
                    confirmtripButtonGrid.add(bookingIDTextFiled, 1, 0);
                    confirmtripButtonGrid.add(guestIDLabel, 0, 1);
                    confirmtripButtonGrid.add(guestIDTextFiled, 1, 1);
                    confirmtripButtonGrid.add(seatNumberLabel, 0, 2);
                    confirmtripButtonGrid.add(seatNumberTextFiled, 1, 2);
                    if(selectedTrip.isMealAvailable()){
                        confirmtripButtonGrid.add(mealChoiceLabel, 0, 3);
                        confirmtripButtonGrid.add(mealChoiceCheckBox, 1, 3);
                    }
                    else{
                        confirmtripButtonGrid.add(mealNotAvailiable, 1, 3);
                    }
                    confirmtripButtonGrid.add(addButton, 0, 4);
                    Scene confirmtripScene = new Scene(confirmtripButtonGrid, 600, 400);
                    addBookingStage.setScene(confirmtripScene);
                    addBookingStage.setTitle("Confirm Trip Page");
                    
                }
                else{
                    Alert errorAlert =new Alert(AlertType.ERROR, "sample text here");
                    errorAlert.getDialogPane().setStyle("-fx-background-color: #333333;");
                    errorAlert.getDialogPane().getChildren().get(1).setStyle("-fx-text-fill: #FFFFFF;");
                    errorAlert.setTitle("Invaild Selection");
                    errorAlert.setHeaderText("ERROR : Invalid Selection");
                    errorAlert.setContentText("You Must Select a Trip");
                    
                }
            });
            
            
             HBox mealHBox = new HBox();
             mealHBox.getChildren().addAll(withMealLabel,withMealCheckBox,withoutMealLabel,withoutMealCheckBox);
             mealHBox.setSpacing(5);
            
             addBookingForGuestBorder.setCenter(tripsTableView);
             addBookingForGuestBorder.setLeft(addBookingForGuestGrid);
             addBookingForGuestGrid.add(tripIDLabel, 0, 0);
             addBookingForGuestGrid.add(tripsIDTextField, 1, 0);
             addBookingForGuestGrid.add(startPointLabel, 0, 1);
             addBookingForGuestGrid.add(startPointTextField, 1, 1);
             addBookingForGuestGrid.add(endPointLabel, 0, 2);
             addBookingForGuestGrid.add(endPointTextField, 1, 2);
             addBookingForGuestGrid.add(minPriceLabel, 0, 3);
             addBookingForGuestGrid.add(minPriceTextField, 1, 3);
             addBookingForGuestGrid.add(maxPriceLabel, 0, 4);
             addBookingForGuestGrid.add(maxPriceTextField, 1, 4);
             addBookingForGuestGrid.add(numberOfSeatsAvilibaleLabel,0,5);
             addBookingForGuestGrid.add(minNumberOfSeatsAvilibaleTextField,1,5);
             addBookingForGuestGrid.add(vehicleCategoryLabel, 0, 6); 
             addBookingForGuestGrid.add(vehicleCategoryCB, 1, 6); 
             addBookingForGuestGrid.add(startDateLabel, 0, 7); 
             addBookingForGuestGrid.add(from, 1, 7); 
             addBookingForGuestGrid.add(endDateLabel, 0, 8); 
             addBookingForGuestGrid.add(to, 1, 8);
             addBookingForGuestGrid.add(mealAvilibaleLabel, 0, 9);
             addBookingForGuestGrid.add(mealHBox, 1, 9);
             addBookingForGuestGrid.add(searchButton,0,10);
             addBookingForGuestGrid.add(eraseAllButton,1,10);
             addBookingForGuestGrid.add(confirmTripButton,0,11);
             
             Scene addBookingScene = new Scene(addBookingForGuestBorder, 1200, 600);
             addBookingStage.setScene(addBookingScene);
             addBookingStage.setTitle("Add Booking Page");
             addBookingStage.showAndWait();
             
         });
         
         
         receptionistBorder.setCenter(receptionistBookingsTableView);
         receptionistBorder.setLeft(receptionistGrid);
         receptionistGrid.add(logoViewer, 0, 1);
         receptionistGrid.add(receptionistIDLabel, 0, 3);
         receptionistGrid.add(receptionistNameLabel,0,5);
         receptionistGrid.add(addBookingForGuest,0,7);
         
        Scene receptionistFormScene = new Scene(receptionistBorder, 900, 600);
        primaryStage.setScene(receptionistFormScene);
        primaryStage.setTitle("Receptionist Form");
         
    }
    
    
    //Guest Form
    public void guestForm(Stage primaryStage, Guest guest){
      BorderPane guestBorder = new BorderPane();
      GridPane guestGrid = new GridPane();
      guestGrid.setAlignment(Pos.TOP_LEFT);
      guestGrid.setHgap(10);
      guestGrid.setVgap(10);
      guestGrid.setPadding(new Insets(25, 25, 25, 25));
      guestGrid.setStyle("-fx-background-color: #333333;");
      guestBorder.setStyle("-fx-background-color: #333333;"); 
      
       //add logo 
         Image logo = new Image("file:redlogo.png");
         ImageView logoViewer = new ImageView(logo);
         
      
      //tabel
       TableView<Map.Entry<String, Booking>> guestBookingsTableView = new TableView<>(FXCollections.observableArrayList(guest.getBookings().entrySet()));
         guestBookingsTableView.setEditable(true);
         
         TableColumn<Map.Entry<String, Booking>, String> idTableColumn = new TableColumn<>("Key");
         idTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
             @Override
             public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                 return new SimpleStringProperty(booking.getValue().getKey());
             }
         });
         
         TableColumn<Map.Entry<String, Booking>, Date> bookingDateTableColumn = new TableColumn<>("Booking Date");
         bookingDateTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date>, ObservableValue<Date>>(){
                        @Override
                        public ObservableValue<Date> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Date> booking){
                            return new ReadOnlyObjectWrapper<Date>(booking.getValue().getValue().getBookingDate());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Double> paymentAmountTableColumn = new TableColumn<>("Payment Amount");
         paymentAmountTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double>, ObservableValue<Double>>(){
                        @Override
                        public ObservableValue<Double> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Double> booking){
                            return new ReadOnlyObjectWrapper<Double>(booking.getValue().getValue().getPaymentAmount());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Integer> seatNumberTableColumn = new TableColumn<>("Seat Number");
         seatNumberTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getSeatNumber());
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, String> mealChoiceTableColumn = new TableColumn<>("Meal Choice");
         mealChoiceTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String>, ObservableValue<String>>(){
                        @Override
                        public ObservableValue<String> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, String> booking){
                            if(booking.getValue().getValue().isMealChoice()){
                                return new SimpleStringProperty("Yes");
                            }
                            else{
                                return new SimpleStringProperty("No");
                            }
                        }
                    });
         
         TableColumn<Map.Entry<String, Booking>, Integer> ratingTableColumn = new TableColumn<>("Rating");
         ratingTableColumn.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer>, ObservableValue<Integer>>(){
                        @Override
                        public ObservableValue<Integer> call(TableColumn.CellDataFeatures<Map.Entry<String, Booking>, Integer> booking){
                            return new ReadOnlyObjectWrapper<Integer>(booking.getValue().getValue().getRate());
                        }
                    });
         
         guestBookingsTableView.getColumns().addAll(idTableColumn, bookingDateTableColumn, paymentAmountTableColumn, seatNumberTableColumn, mealChoiceTableColumn, ratingTableColumn);
         
         guestBookingsTableView.setRowFactory(new Callback<TableView<Map.Entry<String, Booking>>, TableRow<Map.Entry<String, Booking>>>(){
              
          
         @Override
             public TableRow<Map.Entry<String, Booking>> call(TableView<Map.Entry<String, Booking>> tableView){
              TableRow<Map.Entry<String, Booking>> row = new TableRow<>();
                 
                 ContextMenu rowMenu = new ContextMenu();
                 
                 //Context Menu Items
                 MenuItem rateTrip = new MenuItem("Rate The Trip");
                 
                 //Action
                 rateTrip.setOnAction(eh->{
                     BorderPane ratingBorderPane = new BorderPane();
                     Scene ratingScene = new Scene(ratingBorderPane,400,200);
                     Stage rateTripStage = new Stage();
                     rateTripStage.setScene(ratingScene);
                     
                     GridPane rateTripGrid = new GridPane();
                        rateTripGrid.setAlignment(Pos.CENTER);
                        rateTripGrid.setHgap(10);
                        rateTripGrid.setVgap(10);
                        rateTripGrid.setPadding(new Insets(5, 5, 5, 5));
                        rateTripGrid.setStyle("-fx-background-color: #333333;");
                        ratingBorderPane.setStyle("-fx-background-color: #333333;"); 
                 
                     
                     
                     //radio buttons
                     ToggleGroup tg = new ToggleGroup(); 
                     RadioButton oneRadioButton = new RadioButton("1");
                     oneRadioButton.setStyle("-fx-text-fill: #FFFFFF;");
                     RadioButton twoRadioButton = new RadioButton("2");
                     twoRadioButton.setStyle("-fx-text-fill: #FFFFFF;");
                     RadioButton threeRadioButton = new RadioButton("3");
                     threeRadioButton.setStyle("-fx-text-fill: #FFFFFF;");
                     RadioButton fourRadioButton = new RadioButton("4");
                     fourRadioButton.setStyle("-fx-text-fill: #FFFFFF;");
                     RadioButton fiveRadioButton = new RadioButton("5");
                     fiveRadioButton.setStyle("-fx-text-fill: #FFFFFF;");
                     oneRadioButton.setToggleGroup(tg);
                     twoRadioButton.setToggleGroup(tg);
                     threeRadioButton.setToggleGroup(tg);
                     fourRadioButton.setToggleGroup(tg);
                     fiveRadioButton.setToggleGroup(tg);
                     //button
                     Button setRating = new Button("Set Rating");
                     
                     setRating.setOnAction(er->{
                         
                         if(oneRadioButton.isSelected()){
                             guest.rateTrip(row.getItem().getKey(), 1);
                             tableView.refresh();
                         }
                         else if(twoRadioButton.isSelected()){
                             guest.rateTrip(row.getItem().getKey(), 2);
                             tableView.refresh();
                         } 
                         else if(threeRadioButton.isSelected()){
                             guest.rateTrip(row.getItem().getKey(), 3);
                             tableView.refresh();
                         }
                          else if(fourRadioButton.isSelected()){
                             guest.rateTrip(row.getItem().getKey(), 4);
                             tableView.refresh();
                         }
                          else{
                              guest.rateTrip(row.getItem().getKey(), 5);
                             tableView.refresh();
                          }
                         
                         rateTripStage.close();
                     });
                     
                     
                     ratingBorderPane.setCenter(rateTripGrid);
                   
                     rateTripGrid.add(oneRadioButton,1,0);
                    
                     rateTripGrid.add(twoRadioButton,3,0);
                    
                     rateTripGrid.add(threeRadioButton,5,0);
                   
                     rateTripGrid.add(fourRadioButton,7,0);
                    
                     rateTripGrid.add(fiveRadioButton,9,0);
                     rateTripGrid.add(setRating,0,1);
                     
                     rateTripStage.showAndWait();
                 });
                 rowMenu.getItems().addAll(rateTrip);
                 
                 row.contextMenuProperty().bind(Bindings.when(Bindings.isNotNull(row.itemProperty())).then(rowMenu).otherwise((ContextMenu)null));
                 return row;
             }
             
          });
         
         Label guestIDLabel = new Label("Guest ID: " + guest.getId());
         guestIDLabel.setStyle("-fx-text-fill: #FFFFFF;");

         Label guestNameLabel = new Label("Guest Name: " + guest.getName());
         guestNameLabel.setStyle("-fx-text-fill: #FFFFFF;");

         guestBorder.setCenter(guestBookingsTableView);
         guestBorder.setLeft(guestGrid);
         
         guestGrid.add(logoViewer, 0, 0);
          guestGrid.add(guestIDLabel, 0, 1);
         guestGrid.add(guestNameLabel, 0, 2);
        
         
         
         //scene and stage
      Scene guestScene = new Scene(guestBorder, 900, 600);
      primaryStage.setScene(guestScene);
      primaryStage.setTitle("Admin page");
      
    }
    
    //login form
    public void logInForm (Stage primaryStage, Admin admin){
        //creating the shap of login 
        BorderPane loginBorder = new BorderPane();
        GridPane loginGrid = new GridPane();
        loginGrid.setAlignment(javafx.geometry.Pos.CENTER);
        loginGrid.setHgap(10);
        loginGrid.setVgap(10);
        loginGrid.setPadding(new Insets(25, 25, 25, 25));
        loginGrid.setStyle("-fx-background-color: #333333;");
        loginBorder.setStyle("-fx-background-color: #333333;");
        //login Title
        HBox titleBox = new HBox();
        titleBox.setAlignment(javafx.geometry.Pos.CENTER);
        Label titelNameLabel = new Label("LogIn");
        titelNameLabel.setStyle("-fx-text-fill: #FFFFFF;"); 
        titelNameLabel.setScaleX(3);
        titelNameLabel.setScaleY(3);
        titelNameLabel.setScaleZ(3);
        titleBox.getChildren().addAll(titelNameLabel);
        //User Name 
        Label userNameLabel = new Label("User Name:");
        userNameLabel.setStyle("-fx-text-fill: #FFFFFF;"); 
        TextField userNameText = new TextField();
        //password 
        Label passwordLabel = new Label("Password:");
        passwordLabel.setStyle("-fx-text-fill: #FFFFFF;");
        TextField passwordText = new TextField();
        //done button
        Button logInButton = new Button("Log In");
        // erase all button
        Button eraseAllButton = new Button("Erase All");
        // cancel
        Button cancelButton = new Button ("Cancel");
        // tnzemt al buttons
        titleBox.setPrefSize(55, 55);
        loginBorder.setTop(titleBox);
        loginBorder.setCenter(loginGrid);
        loginGrid.add(userNameLabel, 0, 0);
        loginGrid.add(userNameText, 1, 0);
        loginGrid.add(passwordLabel,0,1);
        loginGrid.add(passwordText,1,1);
        loginGrid.add(logInButton,0,2);
        loginGrid.add(cancelButton,1,2);
        loginGrid.add(eraseAllButton,2,2);
        
        // event handling 
        logInButton.setOnAction(e->{
            //comment bgrb fe al  admin lesa';
            boolean accFound = false;
            if(userNameText.getText().equals(admin.getUsername()) && passwordText.getText().equals(admin.getPassword()) && !accFound){
                accFound = true;   
                adminForm(primaryStage, admin);
            }
            if(!accFound){
                for(HashMap.Entry<String, Receptionist> receptionist : admin.getReceptionists().entrySet()){
                    if(userNameText.getText().equals(receptionist.getValue().getUsername()) && passwordText.getText().equals(receptionist.getValue().getPassword()) && !accFound){
                        accFound = true;
                        receptionistForm(primaryStage, receptionist.getValue()); 
                    }
                }
            }
            if(!accFound){
                for(HashMap.Entry<String, Guest> guest : admin.getGuests().entrySet()){
                    if(userNameText.getText().equals(guest.getValue().getUsername()) && passwordText.getText().equals(guest.getValue().getPassword()) && !accFound){
                        accFound = true;
                        guestForm(primaryStage, guest.getValue()); 
                    }
                }
            }
            if(!accFound){
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Login Error");
                alert.setContentText("Invalid username or password");
                alert.showAndWait();
            }
        });
        cancelButton.setOnAction(e->{
            primaryStage.close();
        });
        eraseAllButton.setOnAction(e->{
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setHeaderText(null);
            alert.setContentText("Sure!?");
            alert.getButtonTypes().setAll(ButtonType.YES,ButtonType.NO);
            Optional <ButtonType> r = alert.showAndWait();
            if(  r.get() == ButtonType.YES){
                userNameText.clear();
                passwordText.clear();
            }else{
                alert.close();
            }
           
        });
        // scene show 
        Scene loginScene = new Scene(loginBorder, 400, 200);
        primaryStage.setScene(loginScene);
        primaryStage.setTitle("Login page");
        
    }
    
    
     @Override
    public void start(Stage primaryStage) {
//       Admin newAdmin = new Admin();
//       newAdmin.save();
        
        Admin admin = null;
        try(ObjectInputStream adminOIS = new ObjectInputStream(new FileInputStream("adminFile.txt"))){
            admin = (Admin)adminOIS.readObject();
            adminOIS.close();
            ObjectInputStream tripsOIS = new ObjectInputStream(new FileInputStream("tripsFile.txt"));
            admin.setTrips((HashMap<String, Trip>)tripsOIS.readObject());
            tripsOIS.close();
            ObjectInputStream guestsOIS = new ObjectInputStream(new FileInputStream("guestsFile.txt"));
            admin.setGuests((HashMap<String, Guest>)guestsOIS.readObject());
            guestsOIS.close();
            ObjectInputStream vehiclesOIS = new ObjectInputStream(new FileInputStream("vehiclesFile.txt"));
            admin.setVehicles((HashMap<String, Vehicle>)vehiclesOIS.readObject());
            vehiclesOIS.close();
            System.out.println("Loaded");
        }
        catch(Exception e){
            System.out.println("dah t7t");
            e.printStackTrace();
        }
        logInForm(primaryStage, admin);
        primaryStage.show();
        final Admin adminFinal = admin;
        primaryStage.setOnCloseRequest(eh -> {
            adminFinal.save();
        });
    }
    public static void main(String[] args) {
            launch(args);
    }
    

}
