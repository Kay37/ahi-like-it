package com.pluralsight.userinterface;

import com.pluralsight.models.Order;
import com.pluralsight.utility.InputToolbox;

public class UserInterface {

    private Order order;

    public UserInterface() {
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    // Method to call to UserInterface methods and display them in the
    // fashion and order that is desired. Creates new FileWriter upon init
    // as well.
    public void display() {
        init();
        homeScreen();
    }

    public void init() {
        System.out.println("\nWelcome to Ahi Like It!");
    }

    // Method containing what the homeScreen is and does.
    public void homeScreen() {

        boolean homeScreenRunning = true;

        while (homeScreenRunning) {
                System.out.print("Please choose one of the following options: \n");
            System.out.println("\n 1) New Order \n 0) Exit");
            int homeScreenChoice = InputToolbox.promptInt("Choice: ", 0, 1);
            switch (homeScreenChoice) {
                case 1:
                    processNewOrderRequest();
                    break;
                case 0:
                    System.out.println("Thanks for eating at Ahi Like It! Goodbye.");
                    homeScreenRunning = false;
                    break;
            }
        }

    }

    public void orderScreen() {

        //   🧺 Order Screen
        //
        //    1) Add Sandwich
        //    2) Add Drink
        //    3) Add Chips
        //    4) Checkout
        //    0) Cancel Order

    }

    public void makeABowl() {

        //🥖 Add Sandwich Flow
        //
        //    Prompt for:
        //    Bread type
        //    Size
        //    Toppings (user should be able to add extras of each)
        //    Meats
        //            Cheeses
        //    Regular toppings
        //    Sauces
        //    Toasted or not

    }

    public void addADrink() {

        //    🥤 Add Drink
        //
        //    Select drink size and flavor
        //

    }

    public void addASide() {

        //    🍟 Add Chips
        //
        //    Select chip type
        //

    }

    public void checkout() {

        //    ✅ Checkout
        //
        //    Display full order summary and price
        //    Options:
        //    Confirm → generate receipt file
        //    Cancel → discard order

    }

    public void processNewOrderRequest() {
        order = new Order();
        orderScreen();

    }

}
