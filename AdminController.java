//Adriana Long
//CSCE 314
//Spring 2025
package app;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class AdminController {
    private FoodTruck foodTruck;
    private Admin admin;
    private MainController mainController;
    //admin panel labels
    @FXML
    private Label gc_sold_label;
    @FXML
    private Label water_sold_label;
    @FXML
    private Label coke_sold_label;
    @FXML
    private Label sprite_sold_label;
    @FXML
    private Label rootbeer_sold_label;
    @FXML
    private Label total_revenue_label;
    @FXML
    private Label most_popular_label;
    @FXML
    private Label least_popular_label;

    //admin panel buttons
    @FXML
    private Button slot_1_restock_button;
    @FXML
    private Button slot_2_restock_button;
    @FXML
    private Button slot_3_restock_button;
    @FXML
    private Button slot_4_restock_button;
    @FXML
    private Button slot_5_restock_button;
    @FXML
    private Button slot_6_restock_button;
    @FXML
    private Button slot_7_restock_button;
    @FXML
    private Button slot_8_restock_button;
    @FXML
    private Button gc_restock_button;
    @FXML
    private Button coke_restock_button;
    @FXML
    private Button water_restock_button;
    @FXML
    private Button sprite_restock_button;
    @FXML
    private Button rootbeer_restock_button;
    @FXML
    private Button reset_button;

    public void setFoodTruck(FoodTruck foodTruck) { //sets foodtruck so that everything shares the same foodtruck info
        this.foodTruck = foodTruck;
        this.admin = new Admin(foodTruck);
        updateStats();
    }

    public void setMainController(MainController mainController){ //links main controller to admin controller
        this.mainController = mainController;
    }

    public void updateStats(){ //updates the sales stats each time it's called
        gc_sold_label.setText("Grilled Cheese Sold: " + admin.getSold("Grilled Cheese"));
        water_sold_label.setText("Water Sold: " + admin.getSold("Water"));
        coke_sold_label.setText("Coke Sold: " + admin.getSold("Coke"));
        sprite_sold_label.setText("Sprite Sold: " + admin.getSold("Sprite"));
        rootbeer_sold_label.setText("Root Beer Sold: " + admin.getSold("Root Beer"));
        total_revenue_label.setText("Total Revenue: $" + String.format("%,.2f", foodTruck.getTotalRev()));
        most_popular_label.setText("Most Popular Drink: " + admin.getMostPopular());
        least_popular_label.setText("Least Popular Drink: " + admin.getLeastPopular());
    }

    private void handleResetButton(){ //resets the stats and updates DataManager to reflect that
        for (String name : foodTruck.getSlots().keySet()){ //loops through each of the items
            for (Slot slot : foodTruck.getSlots().get(name)){ //goes through each slot the item has
                slot.restockFull(); //fully stocks slot
            }
            foodTruck.setSold(name, 0); //resets the sold count for the item
        }
        foodTruck.setTotalRev(0); //resets revenue to 0
        mainController.updateAmountLabels(); //updates the quantity labels
        updateStats(); //updates the sales stats in admin panel
        DataManager.saveData(foodTruck); //saves the reset to the file
    }

    public void initialize(){
        slot_1_restock_button.setOnAction(e -> { //restocks slot 1
            admin.restock("Grilled Cheese", 0);
            mainController.enableGCButton(); //updates the amount labels of the slot 
            mainController.updateAmountLabels(); //updates the amount labels of the slot 
            DataManager.saveData(foodTruck);
        });

        slot_2_restock_button.setOnAction(e -> {//restocks slot 2
            admin.restock("Grilled Cheese", 1);
            mainController.enableGCButton();
            mainController.updateAmountLabels();     
            DataManager.saveData(foodTruck);   
        });

        slot_3_restock_button.setOnAction(e -> {//restocks slot 3
            admin.restock("Water", 0);
            mainController.enableWaterButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);        
        });

        slot_4_restock_button.setOnAction(e -> {//restocks slot 4
            admin.restock("Water", 1);
            mainController.enableWaterButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);     
        });

        slot_5_restock_button.setOnAction(e -> {//restocks slot 5
            admin.restock("Coke", 0);
            mainController.enableCokeButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);
        });

        slot_6_restock_button.setOnAction(e -> {//restocks slot 6
            admin.restock("Coke", 1);
            mainController.enableCokeButton(); 
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);         
        });

        slot_7_restock_button.setOnAction(e -> {//restocks slot 7
            admin.restock("Sprite", 0);
            mainController.enableSpriteButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);      
        });

        slot_8_restock_button.setOnAction(e -> {//restocks slot 8
            admin.restock("Root Beer", 0);
            mainController.enableRootBeerButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);        
        });

        gc_restock_button.setOnAction(e -> { //restocks all of the grilled cheese slots
            admin.restockAll("Grilled Cheese");
            mainController.enableGCButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);      
        });

        water_restock_button.setOnAction(e -> { //restocks all of the water slots
            admin.restockAll("Water");
            mainController.enableWaterButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);       
        });

        coke_restock_button.setOnAction(e -> { //restocks all of the coke slots
            admin.restockAll("Coke");
            mainController.enableCokeButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);         
        });

        sprite_restock_button.setOnAction(e -> { //restocks all of the sprite slots
            admin.restockAll("Sprite");
            mainController.enableSpriteButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);         
        });

        rootbeer_restock_button.setOnAction(e -> { //restocks all of the root beer slots
            admin.restockAll("Root Beer");
            mainController.enableRootBeerButton();
            mainController.updateAmountLabels();   
            DataManager.saveData(foodTruck);         
        });

        reset_button.setOnAction(e -> { //resets stats of the food truck
            handleResetButton();
        });
    }
}
