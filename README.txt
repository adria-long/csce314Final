When the program starts running, it'll open the main food truck view.
In this view, you can buy different items such as a grilled cheese, water, coke, sprite, and root beer.
Every time a button is selected, the total revenue will increase and the item quantity under the item will decrease.
You can also access the admin panel by using the admin panel button that is located on the food truck's door.

Inside the admin panel, there are a few different features.
First, there are two different restock methods.
One is restocking by slot, and the other is restocking by item.
The slots are ordered 1–4 for the top row of items in the food truck, and 5–8 for the bottom row of items.
When you click a restock-by-slot button, it will only restock that slot.
When you click a restock-by-item button, it will restock all the slots that item has.

Another feature of the admin panel is its sales statistics.
Under the sales statistics, it will show how much of each item is sold, what the most and least popular items are, and the total revenue.

There's also another feature: when you close the program and re-open it, the information it had before will stay the same.
If you want to reset the information for a "new day," you can go into the admin panel and click the Reset Sales button.
This button will restock everything, set the total revenue back to 0, and reset the sales statistics.

---

How to compile and run the program:

1. Open Powershell and make sure the directory is inside the `src` folder of the project.  
    (For example: `ALong_FinalProject/src`)
2. To compile, copy and paste the following into the Powershell
    javac --module-path "../lib" --add-modules javafx.controls,javafx.fxml app/*.java
3. To run, copy and paste the following into the Powershell
    java "-Djava.library.path=../lib/bin" --module-path "../lib" --add-modules javafx.controls,javafx.fxml app.GrilledCheeseFoodTruck