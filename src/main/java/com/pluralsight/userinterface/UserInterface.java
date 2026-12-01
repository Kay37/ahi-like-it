package com.pluralsight.userinterface;

import com.pluralsight.models.Order;
import com.pluralsight.models.PokeBowlBuilder;
import com.pluralsight.models.enums.Base;
import com.pluralsight.models.enums.BowlSize;
import com.pluralsight.utility.InputToolbox;

import java.util.Arrays;

public class UserInterface {

    //! The UserInterface will contain an order, so that it can be modified per user request/interaction
    private Order order;

    //! Constructor for the UserInterface so we can build one in Main
    public UserInterface() {
    }

    //! We want a getter for the Order so we can view the contents and calculate a total
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    //! goodbyeMessage declared here so I can call to it more easily later.
    String goodbyeMessage = "\nThanks for eating at Ahi Like It! Goodbye.";

    //! Method to call to UserInterface methods and display them in the
    //! fashion and order that is desired. Creates new FileWriter upon init
    //! as well.
    public void display() {
        init();
        homeScreen();
    }

    //! For my Ink and Needle Ledger, I had an iteration count, so I knew when
    //! to print only the welcome message versus the initial welcome message + menu
    //! This got removed and replaced with init, which I can call within display()
    //! which fixes my jimmy-rigged way of getting the right timing / order.
    public void init() {
        System.out.println("\nWelcome to Ahi Like It!");
    }

    // Method containing what the homeScreen is and does.
    public void homeScreen() {

        //! Variable to allow us to loop our homeScreen
        boolean homeScreenRunning = true;

        //! Loop the homeScreen
        while (homeScreenRunning) {
            System.out.print("Please choose one of the following options: \n");
            System.out.println("\n 1) New Order \n 0) Exit");
            //! Asking the user what their choice is and storing it in an int
            int homeScreenChoice = InputToolbox.promptInt("\nChoice: ", 0, 1);
            //! Different things to do depending on user's choice
            switch (homeScreenChoice) {
                case 1:
                    //! If the user chose to create a new order, we will process that request with a method
                    processNewOrderRequest();
                    break;
                case 0:
                    System.out.print(goodbyeMessage);
                    homeScreenRunning = false;
                    break;
            }
        }

    }

    //! Method for our orderScreen. Same logic as homeScreen.
    public void orderScreen() {

        //! Refer to logic explanation of menu from homeScreen above.
        boolean orderScreenRunning = true;

        while (orderScreenRunning) {
            System.out.print("\nPlease choose one of the following options: \n");

            System.out.println("\n 1) Add Poke Bowl \n 2) Add Drink \n 3) Add Spam Musubi \n 4) Checkout \n 0) Cancel Order");
            int orderScreenChoice = InputToolbox.promptInt("\nChoice: ", 0, 4);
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
                    System.out.println("\nCancelling order and returning to home screen.");
                    order = null;
                    orderScreenRunning = false;
                    break;
            }
        }
    }

    //! Method to add a PokeBowl to our order, if the user requested.
    public void processAddPokeBowlRequest() {

        PokeBowlBuilder bowlBuilder = new PokeBowlBuilder();
        BowlSize[] bowlSizes = BowlSize.values();
        String[] bowlSizeOptions = new String[bowlSizes.length];

        for (int i = 0; i < bowlSizes.length; i++) {
            bowlSizeOptions[i] = bowlSizes[i].getDisplayName();
        }

        String sizeChoice = InputToolbox.promptOptions("What size of Poke Bowl today? \n", bowlSizeOptions);

        BowlSize userSizeChoice = Arrays.stream(bowlSizes).filter(bowlSize -> bowlSize.getDisplayName().equals(sizeChoice)).findFirst().orElseThrow();

        bowlBuilder.bowlSize(userSizeChoice);

        System.out.println("\nGreat choice!\n");
        //! Creating a String Array that holds our multiple options, so that the promptOptions helper method
        //! has an Array to loop over and input validate cleanly.
        Base[] bowlBases = Base.values();
        String[] baseOptionStrings = new String[bowlBases.length];
        for (int i = 0; i < bowlBases.length; i++) {
            baseOptionStrings[i] = bowlBases[i].getDisplayName();
        }

        //! Storing user's choice of base for the PokeBowl so we can build the order later with this variable.
        String baseChoice = InputToolbox.promptOptions("What type of base for your Poke Bowl? \n", baseOptionStrings);

        Base userBaseChoice = Arrays.stream(bowlBases).filter(base -> base.getDisplayName().equals(baseChoice)).findFirst().orElseThrow();

        bowlBuilder.bowlBase(userBaseChoice);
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

    //! If the user chooses new order from the homeScreen, we build a new Order object and then display the orderScreen
    //! so that they can build their order.
    public void processNewOrderRequest() {
        order = new Order();
        orderScreen();

    }

}
