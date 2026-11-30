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

    // Method containing what the homeScreen is and does.
    public static void homeScreen() {

        System.out.print("\nWelcome to Ahi Like It! Please choose one of the following options: ");

        boolean homeScreenRunning = true;

        int homeScreenIteration = 0;

        while (homeScreenRunning) {
            if (homeScreenIteration >= 1) {
                System.out.print("Please choose one of the following options: \n");
            }
            String homeScreenChoice = InputToolbox.promptChoice("", "\n 1) New Order", "\n 0) Exit");
            switch (homeScreenChoice) {
                case "1":
//                    processNewOrderRequest();
                    break;
                case "0":
                    System.out.println("Thanks for eating at Ahi Like It! Goodbye.");
                    homeScreenRunning = false;
                    break;
                default:
                    //We want to color code warnings like this
                    System.out.println("Please enter a valid option. Refer to the numbers next to the options.");
                    break;
            }
            homeScreenIteration++;
        }

    }

    public static void orderScreen() {

        //   🧺 Order Screen
        //
        //    1) Add Sandwich
        //    2) Add Drink
        //    3) Add Chips
        //    4) Checkout
        //    0) Cancel Order

    }

    public static void makeABowl() {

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

    public static void addADrink() {

        //    🥤 Add Drink
        //
        //    Select drink size and flavor
        //

    }

    public static void addASide() {

        //    🍟 Add Chips
        //
        //    Select chip type
        //

    }

    public static void checkout() {

        //    ✅ Checkout
        //
        //    Display full order summary and price
        //    Options:
        //    Confirm → generate receipt file
        //    Cancel → discard order

    }

    public void processNewOrderRequest() {
        Order newOrder = order(bowls, additionals);

    }

}
