package com.pluralsight.user;

import com.pluralsight.premium.Cheese;
import com.pluralsight.premium.Meat;
import com.pluralsight.product.Chips;
import com.pluralsight.product.Drink;
import com.pluralsight.product.Product;
import com.pluralsight.product.Sandwich;
import com.pluralsight.toppings.RegularTopping;
import com.pluralsight.toppings.Sauce;
import com.pluralsight.toppings.Topping;

import java.util.Scanner;
//Fix the checkout, fix it double sending the chips and drink price, make it return to homepage after checkout
public class UserInterface {
    private Scanner scan = new Scanner(System.in);
    Order order = new Order();
    ReceiptWriter receiptWriter = new ReceiptWriter();

    public void displayHomeScreen(){
        boolean done = false;

        while(!done){
            System.out.println("Welcome to BOB's(Bread On Bread) my special deli store. ");
            System.out.println("0. Exit");
            System.out.println("1. New Order");
            System.out.print("Your choice: ");

            String choice = scan.nextLine();

            switch (choice){
                case "0":
                    done = true;
                    System.out.println("Thank you for visiting!");
                    break;
                case "1":
                    displayOrderScreen();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        }
    }


    public void displayOrderScreen(){
        boolean done = false;
        while (!done) {
            System.out.println();
            displayOrder(order);
            System.out.println("0. Exit." +
                    "\n1. Create a Sandwich." +
                    "\n2. Add Drink." +
                    "\n3. Add Chips." +
                    "\n4. Remove any item" +
                    "\n5. CheckOut.");
            System.out.print("Your choice: ");
            String choice = scan.nextLine();

            switch (choice) {
                case "0":
                    done = true;
                    break;
                case "1":
                    addSandwich();
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addChips();
                    break;
                case "4":
                    removeItem(order);
                    break;
                case "5":
                    checkout();
                    return;
                default:
                    System.out.println("Not a valid option. Sorry try again.");
            }
            //Methods for each choice selected
        }
    }

    public void displayOrder(Order order) {

        if (order.getProducts().isEmpty()){
            System.out.println("Your order is empty currently.");
            return;
        }

        System.out.println("Your Order");
        for (Product product : order.getProducts()) {
            System.out.print(product);
            System.out.println(" $" + product.getPrice());
            }
    }

    public void checkout() {
        displayOrder(order);
        System.out.println("Total: $" + order.getTotal());
        System.out.println("Would you like to confirm or cancel?");
        System.out.println("0. Cancel");
        System.out.println("1. Confirm");
        String choice = scan.nextLine();

        if (choice.equals("1")) {
            System.out.println("Creating the receipt");
            displayOrder(order);
            System.out.println("Your total is: $" + order.getTotal());
            receiptWriter.receiptCreator(order);
            order = new Order();
        }
        else if(choice.equals("0")){
            order = new Order();
            System.out.println("Order has been canceled.");
        }
        else{
            System.out.println("Invalid choice.");
        }
    }

    public void addSandwich(){
        String breadType = "";//Stores to empty for the bread to be replacing it.
        boolean isDone = false;
        while(!isDone) {
            System.out.println("What Bread type would you like?");
            System.out.println("0. Exit");
            System.out.println("1. White");
            System.out.println("2. Wheat");
            System.out.println("3. Rye");
            System.out.println("4. wrap");
            System.out.println("5. Specialty Sandwiches");
            System.out.print("Choice: ");
            String choice = scan.nextLine();


            switch (choice) {
                case "0":
                    return;
                case "1":
                    breadType = "White";
                    isDone = true;
                    break;
                case "2":
                    breadType = "Wheat";
                    isDone = true;
                    break;
                case "3":
                    breadType = "Rye";
                    isDone = true;
                    break;
                case "4":
                    breadType = "Wrap";
                    isDone = true;
                    break;
                case "5":
                    specialtySandwich(order);
                    return;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }

        String size = "";//Stores an empty if the size isn't answered

        boolean isFinished = false;
        while(!isFinished) {
            System.out.println("Choose a size:");
            System.out.println("1. Small");
            System.out.println("2. Medium");
            System.out.println("3. Large");

            System.out.print("Your choice: ");
            String sizeChoice = scan.nextLine();


            switch (sizeChoice) {
                case "1":
                    size = "Small";
                    isFinished = true;
                    break;
                case "2":
                    size = "Medium";
                    isFinished = true;
                    break;
                case "3":
                    size = "Large";
                    isFinished = true;
                    break;
                default:
                    System.out.println("Invalid size.");
                    break;
            }
        }
        boolean isComplete = false;
        boolean isToasted = false;

        while(!isComplete) {
            System.out.print("Would you like it toasted?(Y/N) ");
            String toasted = scan.nextLine();

            if (toasted.equalsIgnoreCase("Y")) {
                System.out.println("Your bread is toasted");
                isToasted = true;
                isComplete = true;
            } else if (toasted.equalsIgnoreCase("N")) {
                System.out.println("Your bread is not toasted");
                isToasted = false;
                isComplete = true;
            } else {
                System.out.println("Invalid option.");
            }
        }
        Sandwich sandwich = new Sandwich(size, breadType, isToasted);

        boolean complete = false;
        while (!complete){
            System.out.println("Toppings for the sandwich");
            System.out.println("0. Exit");
            System.out.println("1. Meat");
            System.out.println("2. Cheese");
            System.out.println("3. Regular Toppings");
            System.out.println("4. Sauce");

            System.out.print("Your choice: ");
            String toppingChoice = scan.nextLine();

            switch (toppingChoice) {
                case "0":
                    complete = true;
                    break;
                case "1":
                    meatSelection(sandwich);
                    break;
                case "2":
                    cheeseSelection(sandwich);
                    break;
                case "3":
                    regularToppingSelection(sandwich);
                    break;
                case "4":
                    sauceSelection(sandwich);
                    break;
                default:
                    System.out.println("Invalid topping choice.");
                    break;
            }
        }
        order.addProduct(sandwich);
    }

   public void addDrink() {
       String flavor = "";//Stores to empty for the drink to be replacing it.

       boolean isDone = false;
       while (!isDone) {
           System.out.println("Available Drinks:");
           System.out.println("0. Exit");
           System.out.println("1. Pepsi");
           System.out.println("2. Root Beer");
           System.out.println("3. Coke");
           System.out.println("4. Sprite");
           System.out.println("5. Fanta");
           System.out.println("6. Mtn Dew");

           System.out.print("Choose a drink: ");
           String choice = scan.nextLine();

           switch (choice) {
               case "0":
                   return;
               case "1":
                   flavor = "Pepsi";
                   isDone = true;
                   break;
               case "2":
                   flavor = "Root Beer";
                   isDone = true;
                   break;
               case "3":
                   flavor = "Coke";
                   isDone = true;
                   break;
               case "4":
                   flavor = "Sprite";
                   isDone = true;
                   break;
               case "5":
                   flavor = "Fanta";
                   isDone = true;
                   break;
               case "6":
                   flavor = "Mtn Dew";
                   isDone = true;
                   break;
               default:
                   System.out.println("Invalid drink choice.");
                   break;
           }
       }

           String size = "";//Stores an empty if the size isn't answered

       boolean isdone = false;

       while(!isdone) {
           System.out.println("Choose a size:");
           System.out.println("1. Small");
           System.out.println("2. Medium");
           System.out.println("3. Large");

           System.out.print("Your choice: ");
           String sizeChoice = scan.nextLine();

           switch (sizeChoice) {
               case "1":
                   size = "Small";
                   isdone = true;
                   break;
               case "2":
                   size = "Medium";
                   isdone = true;
                   break;
               case "3":
                   size = "Large";
                   isdone = true;
                   break;
               default:
                   System.out.println("Invalid size.");
                   break;
           }
       }
           Drink drink = new Drink(size, flavor);
           order.addProduct(drink);

           System.out.println("A " + size + " " + flavor + " added to your order.");
   }

   public void addChips(){
           String flavor = "";
           boolean isDone = false;
           while(!isDone) {
               System.out.println("Available Chips:");
               System.out.println("0. Exit");
               System.out.println("1. SunChips");
               System.out.println("2. Doritos");
               System.out.println("3. Lay's");
               System.out.println("4. Pringles");
               System.out.println("5. Takis");
               System.out.println("6. Frito's");

               System.out.print("Choose some chips ");
               String name = scan.nextLine();

               switch (name) {
                   case "0":
                       return;
                   case "1":
                       flavor = "SunChips";
                       isDone = true;
                       break;
                   case "2":
                       flavor = "Doritos";
                       isDone = true;
                       break;
                   case "3":
                       flavor = "Lay's";
                       isDone = true;
                       break;
                   case "4":
                       flavor = "Pringles";
                       isDone = true;
                       break;
                   case "5":
                       flavor = "Takis";
                       isDone = true;
                       break;
                   case "6":
                       flavor = "Frito's";
                       isDone = true;
                       break;
                   default:
                       System.out.println("Invalid chip choice.");
                       break;
               }
           }

           Chips chips = new Chips(flavor);
           order.addProduct(chips);

           System.out.println(chips + " was added to your order.");

   }

   public void removeItem(Order order){
       System.out.println("What item would you like to remove?");
       System.out.println("Or press enter to leave");
       int number = 1;
       for (Product product : order.getProducts()) {
           System.out.println(number + ". " +  product.getName());
           number++;
       }
           System.out.println("Your choice: ");
           String choice = scan.nextLine();
           try {
               int itemNumber = Integer.parseInt(choice);

               if(itemNumber >= 1 && itemNumber <= order.getProducts().size()){
                   Product product = order.getProducts().get(itemNumber - 1);
                   order.removeProduct(product);

                   System.out.println(product.getName() + " has been removed.");
               }
               else {
                   System.out.println("Invalid item number.");
               }
           }
           catch (NumberFormatException e) {
               System.out.println("Returning back to ordering screen");
           }
   }

   public void meatSelection(Sandwich sandwich){
        boolean isDone = false;

        while (!isDone) {
            System.out.println("Meat Selection: ");
            System.out.println("0. Done");
            System.out.println("1. Steak");
            System.out.println("2. Ham");
            System.out.println("3. Salami");
            System.out.println("4. Roast Beef");
            System.out.println("5. Chicken");
            System.out.println("6. Bacon");

            System.out.print("Your choice: ");
            String meatChoice = scan.nextLine();

            String meatsName = "";

            switch (meatChoice) {
                case "0":
                    return;
                case "1":
                    meatsName = "Steak";
                    break;
                case "2":
                    meatsName = "Ham";
                    break;
                case "3":
                    meatsName = "Salami";
                    break;
                case "4":
                    meatsName = "Roast Beef";
                    break;
                case "5":
                    meatsName = "Chicken";
                    break;
                case "6":
                    meatsName = "Bacon";
                    break;
                default:
                    System.out.println("Invalid meat choice.");
                    continue;
            }
            System.out.println("You chosen " + meatsName);
            System.out.println("Would you like extra? (Will be an additional charge)");
            System.out.println("Y/N");
            String choice = scan.nextLine();
            boolean isExtra = false;

            if (choice.equalsIgnoreCase("Y")){
                isExtra = true;
                System.out.println("Extra " + meatsName + " has been added");
            }
            else if (choice.equalsIgnoreCase("N")) {
                isExtra = false;
                System.out.println("No additional meat was added");
            }
            else {
                System.out.println("Invalid choice");
            }

            Meat meat = new Meat(sandwich.getSize(), meatsName, isExtra);

            sandwich.addTopping(meat);
        }
   }

   public void cheeseSelection(Sandwich sandwich){
       boolean isDone = false;

       while (!isDone) {
           System.out.println("Cheese Selection: ");
           System.out.println("0. Done");
           System.out.println("1. American");
           System.out.println("2. Provolone");
           System.out.println("3. Cheddar");
           System.out.println("4. Swiss");

           System.out.print("Your choice: ");
           String cheeseChoice = scan.nextLine();

           String cheeseName = "";

           switch (cheeseChoice) {
               case "0":
                   return;
               case "1":
                   cheeseName = "American";
                   break;
               case "2":
                   cheeseName = "Provolone";
                   break;
               case "3":
                   cheeseName = "Cheddar";
                   break;
               case "4":
                   cheeseName = "Swiss";
                   break;
               default:
                   System.out.println("Invalid cheese choice.");
                   continue;
           }
           System.out.println("You chosen " + cheeseName);
           System.out.println("Would you like extra? (Will be an additional charge)");
           System.out.println("Y/N");
           String choice = scan.nextLine();
           boolean isExtra = false;

           if (choice.equalsIgnoreCase("Y")){
               isExtra = true;
               System.out.println("Extra " + cheeseName + " has been added");
           }
           else if (choice.equalsIgnoreCase("N")) {
               isExtra = false;
               System.out.println("No additional cheese was added");
           }
           else {
               System.out.println("Invalid choice");
           }

           Cheese cheese = new Cheese(sandwich.getSize(), cheeseName, isExtra);

           sandwich.addTopping(cheese);
       }
   }

   public void regularToppingSelection(Sandwich sandwich){
       boolean isDone = false;

       while (!isDone) {
           System.out.println("Regular Toppings: ");
           System.out.println("0. Done");
           System.out.println("1. Lettuce");
           System.out.println("2. Peppers");
           System.out.println("3. Onions");
           System.out.println("4. Tomatoes");
           System.out.println("5. Jalapenos");
           System.out.println("6. Cucumbers");
           System.out.println("7. Pickles");
           System.out.println("8. Guacamole");
           System.out.println("9. Mushrooms");

           System.out.print("Your choice: ");
           String toppingChoice = scan.nextLine();

           String toppingsName = "";

           switch (toppingChoice) {
               case "0":
                   return;
               case "1":
                   toppingsName = "Lettuce";
                   break;
               case "2":
                   toppingsName = "Peppers";
                   break;
               case "3":
                   toppingsName = "Onions";
                   break;
               case "4":
                   toppingsName = "Tomatoes";
                   break;
               case "5":
                   toppingsName = "Jalapenos";
                   break;
               case "6":
                   toppingsName = "Cucumbers";
                   break;
               case "7":
                   toppingsName = "Pickles";
                   break;
               case "8":
                   toppingsName = "Guacamole";
                   break;
               case "9":
                   toppingsName = "Mushrooms";
                   break;
               default:
                   System.out.println("Invalid topping choice.");
                   break;
           }
           System.out.println("You chosen " + toppingsName);

           RegularTopping regularTopping = new RegularTopping(toppingsName);

           sandwich.addTopping(regularTopping);
       }
   }

   public void sauceSelection(Sandwich sandwich){
       boolean isDone = false;

       while (!isDone) {
           System.out.println("Regular Toppings: ");
           System.out.println("0. Done");
           System.out.println("1. Mayo");
           System.out.println("2. Mustard");
           System.out.println("3. Ketchup");
           System.out.println("4. Italian");
           System.out.println("5. Thousand Island");
           System.out.println("6. Vinaigrette");
           System.out.println("7. Ranch");

           System.out.print("Your choice: ");
           String sauceChoice = scan.nextLine();

           String sauceName = "";

           switch (sauceChoice) {
               case "0":
                   return;
               case "1":
                   sauceName = "Mayo";
                   break;
               case "2":
                   sauceName = "Mustard";
                   break;
               case "3":
                   sauceName = "Ketchup";
                   break;
               case "4":
                   sauceName = "Italian";
                   break;
               case "5":
                   sauceName = "Thousand Island";
                   break;
               case "6":
                   sauceName = "Vinaigrette";
                   break;
               case "7":
                   sauceName = "Ranch";
                   break;
               default:
                   System.out.println("Invalid sauce choice.");
                   break;
           }
           System.out.println("You chosen " + sauceName);

           Sauce sauce = new Sauce(sauceName);

           sandwich.addTopping(sauce);
       }
   }

   //Special Orders
//Make the specialty Sandwiches able to be edit just in case they want to change things
    public void specialtySandwich(Order order){

        Sandwich sandwich = null;
        boolean isDone = false;

        while (!isDone) {
            System.out.println("Special Sandwiches (Only medium and only toasted)");
            System.out.println("0. Exit");
            System.out.println("1. BLT");
            System.out.println("2. Philly Cheese Steak");
            System.out.print("Your pick: ");

            String yourPick = scan.nextLine();

            switch (yourPick) {
                case "0":
                    System.out.println("No special sandwich returning back to the order screen.");
                    return;
                case "1":
                    System.out.println("Picking BLT");
                    System.out.println("Would you like to make changes or keep it how it is?");
                    sandwich = order.BLT();
                    isDone = true;
                    break;
                case "2":
                    System.out.println("Picking Philly Cheese");
                    System.out.println("Would you like to make changes or keep it how it is?");
                    sandwich = order.PhillyCheeseSteak();
                    isDone = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }

        modifySandwich(sandwich);
    }

    public void modifySandwich(Sandwich sandwich){
        boolean isFinished = false;

        while(!isFinished){
            System.out.println("Your Speciality Sandwich:");
            System.out.println(sandwich);

            System.out.println("What would you like to change?");
            System.out.println("0. Done");
            System.out.println("1. Change Bread");
            System.out.println("2. Change size");
            System.out.println("3. Change Toasted Option");

            System.out.print("Your choice: ");
            String choice = scan.nextLine();

            switch (choice){
                case "0":
                    isFinished = true;
                    break;
                case "1":
                    System.out.println("Enter new bread type:");
                    String breadType = scan.nextLine();
                    sandwich.setBreadType(breadType);
                    break;

                case "2":
                    System.out.println("Enter new size:");
                    String size = scan.nextLine();
                    sandwich.setSize(size);
                    break;

                case "3":
                    System.out.println("Would you like it toasted? Y/N");
                    String toasted = scan.nextLine();

                    if (toasted.equalsIgnoreCase("Y")) {
                        sandwich.setToasted(true);
                    } else if (toasted.equalsIgnoreCase("N")) {
                        sandwich.setToasted(false);
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;

                case "4":
                    System.out.println("What topping would you like to add?");
                    System.out.println("1. Meat");
                    System.out.println("2. Cheese");
                    System.out.println("3. Regular Toppings");
                    System.out.println("4. Sauce");

                    String toppingChoice = scan.nextLine();

                    switch (toppingChoice) {
                        case "1":
                            meatSelection(sandwich);
                            break;
                        case "2":
                            cheeseSelection(sandwich);
                            break;
                        case "3":
                            regularToppingSelection(sandwich);
                            break;
                        case "4":
                            sauceSelection(sandwich);
                            break;
                        default:
                            System.out.println("Invalid choice.");
                            break;
                    }
                    break;

                case "5":
                    System.out.println("What topping would you like to remove?");

                    int number = 1;

                    for (Topping topping : sandwich.getToppings()) {
                        System.out.println(number + ". " + topping.getName());
                        number++;
                    }

                    System.out.println("0. Go back");
                    System.out.print("Your choice: ");

                    String pick = scan.nextLine();

                    try {
                        int itemNumber = Integer.parseInt(pick);

                        if (itemNumber == 0) {
                            break;
                        }

                        if (itemNumber >= 1 &&
                                itemNumber <= sandwich.getToppings().size()) {

                            Topping topping = sandwich.getToppings().get(itemNumber - 1);

                            sandwich.getToppings().remove(topping);

                            System.out.println(topping.getName() + " has been removed.");
                        } else {
                            System.out.println("Invalid topping number.");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid choice.");
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }


}
