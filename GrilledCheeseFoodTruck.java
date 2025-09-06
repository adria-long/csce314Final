//Adriana Long
//CSCE 314
//Spring 2025
package app;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.*;
import java.util.*;

//create item interface
interface Item {
    String getName(); //gets the name of the item
    double getPrice(); //gets the price of the item
}

//creating an abstractitem class that implements item
abstract class AbstractItem implements Item{
    protected String name;
    protected double price;

    public AbstractItem(String name, double price){ //AbstractItem constructor
        this.name = name; //sets the string name to the given name
        this.price = price; //sets the double price to the given price
    }

    public String getName(){
        return name; //returns the name of the item
    }

    public double getPrice(){
        return price; //returns the price of the item
    }
}

//Grilled Cheese Class
class GrilledCheese extends AbstractItem{
    public GrilledCheese(){
        super("Grilled Cheese", 4.00); //creates griled cheese item using abstractitem
    }
}

//Drink Class
class Drink extends AbstractItem{
    public Drink(String name){
        super(name, 2.00); //creates drink item (sodas) using abstractitem
        if (name.equalsIgnoreCase("water")){ //if the name == water, changes price to 1.00
            price = 1.00;
        }
    }
}

//Slot Class
class Slot{
    private Item item;
    private int quantity;
    private int maxCap;

    public Slot(Item item, int quantity, int maxCap){ //Slot constructor
        this.item = item; //assigned the item
        this.quantity = quantity; //the number of the item remaining
        this.maxCap = maxCap; //the max capacity of that slot
    }

    public int getQuantity(){
        return quantity; //returns the current quantity
    }

    public Item getItem(){
        return item; //returns the item
    }

    public boolean dispense(){
        if (quantity > 0){ //if the quantity is greater than 0
            quantity--; //decreases the inventory
            return true;
        }
        return false;
    }

    public void restock(int quantity){ //restocks to specific quanity
        this.quantity = quantity; 
    }

    public void restockFull(){ //restocks to max capacity
        quantity = maxCap;
    }
}

class FoodTruck{ //customor side
    private final Map<String, List<Slot>> slots = new HashMap<>(); //hash map of the slots
    private final Map<String, Integer> sold = new HashMap<>(); //hashmap that tracks the amount sold of each item
    private double totalRev = 0;


    protected void addSlot(String name, int slotAmount, int maxCap){
        List<Slot> sList = new ArrayList<>(); //creates empty list for the slots
        for (int i = 0; i < slotAmount; i++){
            Item item;
            if (name.equalsIgnoreCase("Grilled Cheese")){
                item = new GrilledCheese(); //creating grilled cheese item
            }
            else{
                item = new Drink(name); //creating drink item
            }
            sList.add(new Slot(item, maxCap, maxCap)); //prestocks the item
        }
        slots.put(name, sList); //adds to slots
        sold.put(name, 0); //adds to sold
    }
    private void slotsSetup(){ //setting up the slots for the food truck.
        addSlot("Grilled Cheese", 2, 32);
        addSlot("Water", 2, 16);
        addSlot("Coke", 2, 16);
        addSlot("Sprite", 1, 16);
        addSlot("Root Beer", 1, 16);
    }

    public FoodTruck(){
        slotsSetup(); //calls to setup the food truck
    }

    public boolean dispense(String name){ //dispense item if available
        List<Slot> itemSlots = slots.get(name); //gets list of slots under the item
        Slot best = null; //highest quantity slot
        int max = -1; //set to -1 to not accept empty slots

        for (Slot slot : itemSlots){ //going through each slot
            if ((slot.getQuantity() > 0) && (slot.getQuantity() > max)){ //checks to see which slot has the most quantity
                best = slot; //sets the slot to the best
                max = slot.getQuantity(); //updates the max to the quanity of the slot
            }
        }

        if (best!= null && best.dispense()){ //if a slot was found and can be dispensed
            sold.put(name, sold.get(name) + 1); //updates the sold count
            double money = best.getItem().getPrice(); //gets the price of the item
            totalRev += money; //adds the price to the total rev
            return true;
        }

        return false; //returns nothing to dispense
    }

    public int getSlotQuantity(String name, int slotIn){
        List<Slot> itemSlots = slots.get(name);
        if (itemSlots != null && slotIn >= 0 && slotIn < itemSlots.size()){
            return itemSlots.get(slotIn).getQuantity();
        }
        return -1;
    }

    public Map<String, List<Slot>> getSlots(){
        return slots; //returns the slots
    }

    public int getSold(String name){
        return sold.get(name); //returns number sold of the item
    }

    public double getTotalRev(){
        return totalRev; //returns the total revenue made
    }

    public Item getProduct(String name){ //gets any item by name
        List<Slot> slot = slots.get(name);
        if (slot != null && !slot.isEmpty()){
            return slot.get(0).getItem(); //returns the item
        }
        return null; //returns nothing if item not found
    }

    public void setTotalRev(double totalRev){
        this.totalRev = totalRev; //set total rev to given
    }

    public void setSold(String name, int amount){
        sold.put(name, amount); //set sold of item to given item 
    }
}

class Admin{
    private final FoodTruck foodTruck;

    public Admin(FoodTruck foodTruck){ //constructor that links admin to foodtruck
        this.foodTruck = foodTruck;
    }

    public void restock(String name, int slotIn){ //restocks specific slot
        foodTruck.getSlots().get(name).get(slotIn).restockFull();
    }

    public void restockAll(String name){ //restocks all slots for given item
        for (Slot s : foodTruck.getSlots().get(name)){
            s.restockFull();
        }
    }

    public String getMostPopular(){ //find and returns most popular drink
        String mostPopular = null;
        int maxSold = Integer.MIN_VALUE;

        Map<String,List<Slot>> slots = foodTruck.getSlots();

        for (String item : slots.keySet()){ //goes through each item
            if (item.equalsIgnoreCase("Grilled Cheese")){ //skips grilled cheese
                continue;
            }
            int amountSold = foodTruck.getSold(item);

            if (amountSold > maxSold){ //checks if this item sold more
                maxSold = amountSold;
                mostPopular = item;
            }
        }
        return mostPopular;
    }

    public String getLeastPopular(){ //find and returns least popular drink
        String leastPopular = null;
        int minSold = Integer.MAX_VALUE;

        Map<String,List<Slot>> slots = foodTruck.getSlots();

        for (String item : slots.keySet()){
            if (item.equalsIgnoreCase("Grilled Cheese")){
                continue;
            }
            int amountSold = foodTruck.getSold(item);

            if (amountSold < minSold){ //checks to see if this item sold less
                minSold = amountSold;
                leastPopular = item;
            }
        }
        return leastPopular;
    }

    public int getSold(String name){
        return foodTruck.getSold(name); //returns number sold of the item
    }

    public double getTotalRev(){
        return foodTruck.getTotalRev(); //returns the total revenue made
    }

}

class DataManager{ //keeping data persistent even after it closes the program
    static final String fileName = "foodtruck_data.txt";

    //saving the data into the file
    public static void saveData(FoodTruck foodTruck){
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName)); //creating the writer
            writer.write(String.format("%.2f", foodTruck.getTotalRev())); //writes total revenue
            writer.newLine(); 
            for(String name : foodTruck.getSlots().keySet()){ //loops through each item
                int soldAmount = foodTruck.getSold(name); //gets the amount sold of the item
                List<Slot> slots = foodTruck.getSlots().get(name); //gets the lis of slots
                String line = name + "," + soldAmount;
                for (Slot slot : slots){ 
                    line += "," + slot.getQuantity(); //adds each slot's quantity to the line
                }
                writer.write(line);
                writer.newLine();
            }
            writer.close();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
    public static void loadData(FoodTruck foodTruck){
        try {
            Scanner scan = new Scanner(new File(fileName));
            if (scan.hasNextLine()){
                String totRevLine = scan.next(); //reads total revenue
                double totalRev = Double.parseDouble(totRevLine); //turns it from string to double
                foodTruck.setTotalRev(totalRev); //sets the total revenue
            }

            while(scan.hasNextLine()){ //reads each item line
                String line = scan.nextLine();
                if (!line.contains(",")){ //skips the lines that are bad
                    continue;
                }
                String[] parts = line.split(",");
                String name = parts[0]; //gets the item name
                int soldAmount = Integer.parseInt(parts[1]); //turns the soldAmount string into int
                List<Slot> sList = foodTruck.getSlots().get(name);

                if(sList != null){
                    for (int i = 0; i < sList.size();i++){
                        int quanity = Integer.parseInt(parts[i+2]); // the slots start after name and sold amount;
                        sList.get(i).restock(quanity); //restocks slot to remaining quantity
                    }
                    foodTruck.setSold(name, soldAmount);
                }
            }
            scan.close();
        } catch (FileNotFoundException e){
            System.out.println("File not found");
        }
    }
}

public class GrilledCheeseFoodTruck extends Application{
    private FoodTruck foodTruck;

    @Override
    public void start(Stage stage) throws Exception {
        FoodTruck foodTruck = new FoodTruck();
        DataManager.loadData(foodTruck);

        FXMLLoader mainLoader = new FXMLLoader(getClass().getResource("MainView.fxml"));
        Parent root = mainLoader.load();
        
        MainController mainController = mainLoader.getController(); //gets the main controller
        mainController.setFoodTruck(foodTruck); //syncs the food truck info
        
        stage.setTitle("Grilled Cheese Food Truck");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

