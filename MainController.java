//Adriana Long
//CSCE 314
//Spring 2025
package app;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class MainController {
    private FoodTruck foodTruck;
    private Admin admin;
    private AdminController adminController;
    //Main view labels
    @FXML
    private Label grilledCheeseLabel1;
    @FXML
    private Label gc_price_1;
    @FXML
    private Label grilledCheeseLabel2;
    @FXML
    private Label gc_price_2;
    @FXML
    private Label itemLabel3;
    @FXML
    private Label water_price_1;
    @FXML
    private Label itemLabel4;
    @FXML
    private Label water_price_2;
    @FXML
    private Label itemLabel5;
    @FXML
    private Label coke_price_1;
    @FXML
    private Label itemLabel6;
    @FXML
    private Label coke_price_2;
    @FXML
    private Label itemLabel7;
    @FXML
    private Label sprite_price;
    @FXML
    private Label itemLabel8;
    @FXML
    private Label rb_price;
    @FXML
    private Label total_revenue_label;
    //Main view buttons
    @FXML
    private Button cokeButton;
    @FXML
    private Button waterButton;
    @FXML
    private Button grilledCheeseButton;
    @FXML
    private Button spriteButton;
    @FXML
    private Button rootBeerButton;
    @FXML
    private Button adminPanelButton;
    
    public void setFoodTruck(FoodTruck foodTruck) {//sets foodtruck so that everything shares the same foodtruck info
        this.foodTruck = foodTruck;
        this.admin = new Admin(foodTruck);
        updateAmountLabels();
        updatePrices();
    }

    public void updateAmountLabels(){ //updates the labels to the proper quantity each time it's called
        grilledCheeseLabel1.setText("Item Amount: " + foodTruck.getSlotQuantity("Grilled Cheese", 0));
        grilledCheeseLabel2.setText("Item Amount: " + foodTruck.getSlotQuantity("Grilled Cheese", 1));
        itemLabel3.setText("Item Amount: " + foodTruck.getSlotQuantity("Water", 0));
        itemLabel4.setText("Item Amount: " + foodTruck.getSlotQuantity("Water", 1));
        itemLabel5.setText("Item Amount: " + foodTruck.getSlotQuantity("Coke", 0));
        itemLabel6.setText("Item Amount: " + foodTruck.getSlotQuantity("Coke", 1));
        itemLabel7.setText("Item Amount: " + foodTruck.getSlotQuantity("Sprite", 0));
        itemLabel8.setText("Item Amount: " + foodTruck.getSlotQuantity("Root Beer", 0));
        total_revenue_label.setText("Total Revenue: " + String.format("%,.2f", foodTruck.getTotalRev()));
    }

    public void updatePrices(){ //updates the labels to the proper price of each item
        gc_price_1.setText("Grilled Cheese $" + String.format("%,.2f", foodTruck.getProduct("Grilled Cheese").getPrice()));
        gc_price_2.setText("Grilled Cheese $" + String.format("%,.2f", foodTruck.getProduct("Grilled Cheese").getPrice()));
        water_price_1.setText("Water $" + String.format("%,.2f", foodTruck.getProduct("Water").getPrice()));
        water_price_2.setText("Water $" + String.format("%,.2f", foodTruck.getProduct("Water").getPrice()));
        coke_price_1.setText("Coke $" + String.format("%,.2f", foodTruck.getProduct("Coke").getPrice()));
        coke_price_2.setText("Coke $" + String.format("%,.2f", foodTruck.getProduct("Coke").getPrice()));
        sprite_price.setText("Sprite $" + String.format("%,.2f", foodTruck.getProduct("Sprite").getPrice()));
        rb_price.setText("Root Beer $" + String.format("%,.2f", foodTruck.getProduct("Root Beer").getPrice()));
    }
    public void enableGCButton(){ //reenables the grilled cheese button
        grilledCheeseButton.setDisable(false);
    }

    public void enableWaterButton(){ //reenables the water button
        waterButton.setDisable(false);
    }

    public void enableCokeButton(){ //reenables the coke button
        cokeButton.setDisable(false);
    }

    public void enableSpriteButton(){ //reenables the sprite button
        spriteButton.setDisable(false);
    }

    public void enableRootBeerButton(){ //reenables the root beer button
        rootBeerButton.setDisable(false);
    }

    public void initialize(){
        grilledCheeseButton.setOnAction(e -> { //buying grilled cheese button
            if (!foodTruck.dispense("Grilled Cheese")){ //if you can't dispense a grilled cheese (quantity = 0)
                grilledCheeseButton.setDisable(true); //it'll disable the button
            }
            if (adminController != null) {   //if admin panel is open
                adminController.updateStats(); //it'll show the admin panel sold stat update as you click the button
            } 
            updateAmountLabels();
            DataManager.saveData(foodTruck); //saves data after each purchase
        });

        waterButton.setOnAction(e -> {
            if (!foodTruck.dispense("Water")){
                waterButton.setDisable(true);
            }
            if (adminController != null) { 
                adminController.updateStats();
            }
            updateAmountLabels();
            DataManager.saveData(foodTruck);
        });

        cokeButton.setOnAction(e -> {
            if (!foodTruck.dispense("Coke")){
                cokeButton.setDisable(true);
            }
            if (adminController != null) {  
                adminController.updateStats();
            }
            updateAmountLabels();
            DataManager.saveData(foodTruck);
        });

        spriteButton.setOnAction(e -> {
            if (!foodTruck.dispense("Sprite")){
                spriteButton.setDisable(true);
            }
            if (adminController != null) { 
                adminController.updateStats();
            }
            updateAmountLabels();
            DataManager.saveData(foodTruck);
        });
        
        rootBeerButton.setOnAction(e -> {
            if (!foodTruck.dispense("Root Beer")){
                rootBeerButton.setDisable(true);
            }
            if (adminController != null) {
                adminController.updateStats();
            }
            updateAmountLabels();
            DataManager.saveData(foodTruck);
        });
        
        adminPanelButton.setOnAction(e -> { //opens the admin panel from the button
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminPanel.fxml"));
                Parent root = loader.load();
    
                adminController = loader.getController(); //gets the admin controller
                adminController.setFoodTruck(foodTruck); //syncs the food truck info
                adminController.setMainController(this); // link back to update main
                adminController.updateStats(); // sync labels on open
    
                Stage stage = new Stage();
                stage.setTitle("Admin Panel");
                stage.setScene(new Scene(root));
                stage.show();
            } catch (Exception c) {
                c.printStackTrace();
            }
        });
    }
    
}
