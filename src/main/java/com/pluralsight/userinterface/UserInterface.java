package com.pluralsight.userinterface;

import com.pluralsight.models.Order;
import com.pluralsight.utility.InputToolbox;

public class UserInterface {

    private Order currentOrder;

    public UserInterface(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public void setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    //🏠 Home Screen

  //   1) New Order
    // 0) Exit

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
                    System.out.println("Goodbye message!");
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

//    🧺 Order Screen
//
//    1) Add Sandwich
//    2) Add Drink
//    3) Add Chips
//    4) Checkout
//    0) Cancel Order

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

//    🥤 Add Drink
//
//    Select drink size and flavor
//
//    🍟 Add Chips
//
//    Select chip type
//
//    ✅ Checkout
//
//    Display full order summary and price
//    Options:
//    Confirm → generate receipt file
//    Cancel → discard order


}
