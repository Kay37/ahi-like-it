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

    String goodbyeMessage = "\nThanks for eating at Ahi Like It! Goodbye.";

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
            int homeScreenChoice = InputToolbox.promptInt("\nChoice: ", 0, 1);
            switch (homeScreenChoice) {
                case 1:
                    processNewOrderRequest();
                    break;
                case 0:
                    System.out.print(goodbyeMessage);
                    homeScreenRunning = false;
                    break;
            }
        }

    }

    public void orderScreen() {

        boolean orderScreenRunning = true;

        while (orderScreenRunning) {
            System.out.print("Please choose one of the following options: \n");

            System.out.println("\n 1) Add Poke Bowl \n 2) Add Drink \n 3) Add Spam Musubi \n 4) Checkout \n 0) Cancel Order");
            int orderScreenChoice = InputToolbox.promptInt("Choice: ", 0, 4);
            switch (orderScreenChoice) {
                case 1:
                    processAddPokeBowlRequest();
                    break;
                case 2:
                    processAddDrinkRequest();
                    break;
                case 3:
                    processAddSpamMusubiRequest();
                    break;
                case 4:
                    processCheckoutRequest();
                    break;
                case 0:
                    System.out.println("Cancelling order and returning to home screen.");
                    order = null;
                    orderScreenRunning = false;
                    break;
            }
        }
    }

    public void processAddPokeBowlRequest() {

        System.out.println("Great choice! A couple of questions about your Poke Bowl: ");

        boolean baseMenuRunning = true;

        while (baseMenuRunning) {

            System.out.println("""
                    Poke Bowl base:
                    1) White rice
                    2) Brown rice
                    3) Greens
                    4) Half & Half
                    5) Changed your mind? Cancel order
                    """);
            int base = InputToolbox.promptInt("Choice: ", 1, 4);
            switch (base) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    baseMenuRunning = false;
                    break;
            }

        }

        //🥖 Add PokeBowl Flow
        //
        //    Prompt for:
        //    Base type (White Rice, Brown Rice, Greens, Half & Half)
        //    Size
        //    Toppings (user should be able to add extras of each)
        //    Proteins
        //    Regular toppings & Sauces
        //    Premium toppings
        //    Make It Lava or not

    }

    public void processAddDrinkRequest() {

        //    🥤 Add Drink
        //
        //    Select drink size and flavor
        //

    }

    public void processAddSpamMusubiRequest() {

        //    🍟 Add Spam Musubi
        //
        //    How many?
        //

    }

    public void processCheckoutRequest() {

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
