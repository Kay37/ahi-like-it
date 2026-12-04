package com.pluralsight.userinterface;

import com.pluralsight.models.*;
import com.pluralsight.models.enums.*;
import com.pluralsight.utility.AsciiArt;
import com.pluralsight.utility.CrayonBox;
import com.pluralsight.utility.InputToolbox;
import com.pluralsight.utility.ReceiptWriter;

import java.util.Arrays;
import java.util.List;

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
    //! fashion and order that is desired.
    public void display() {
        init();
        homeScreen();
    }

    //! For my Ink and Needle Ledger, I had an iteration count, so I knew when
    //! to print only the welcome message versus the initial welcome message + menu
    //! This got removed and replaced with init, which I can call within display()
    //! which fixes my jimmy-rigged way of getting the right timing / order.
    public void init() {
        System.out.println(AsciiArt.BANNER_SMALL);
        System.out.println(CrayonBox.BOLD + CrayonBox.CYAN + "\nWelcome to Ahi Like It!" + CrayonBox.RESET);
    }

    // Method containing what the homeScreen is and does.
    public void homeScreen() {

        //! Variable to allow us to loop our homeScreen
        boolean homeScreenRunning = true;

        //! Loop the homeScreen
        while (homeScreenRunning) {
            System.out.print(CrayonBox.CYAN + "Please choose one of the following options: \n" + CrayonBox.RESET);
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
                    System.out.print(CrayonBox.GREEN + goodbyeMessage + CrayonBox.RESET);
                    homeScreenRunning = false;
                    break;
            }
        }

    }

    //! Method for our orderScreen. Same logic as homeScreen.
    public void orderScreen() {

        //! Refer to logic explanation of menu from homeScreen above.

        while (order != null) {

            if (order.isValid()) {
                System.out.println(CrayonBox.CYAN + "\nYour order: \n" + CrayonBox.RESET);
                printOrderItems();
                System.out.println(CrayonBox.CYAN + "---".repeat(12) + CrayonBox.RESET);
            } else {
                System.out.println("Your order is currently empty.");
            }
            System.out.print(CrayonBox.CYAN + "\nPlease choose one of the following options: \n" + CrayonBox.RESET);

            System.out.println("\n 1) Build a Custom Poke Bowl \n 2) Add a Signature Poke Bowl \n 3) Add Drink \n 4) Add Spam Musubi \n 5) Checkout \n 0) Cancel Order");
            int orderScreenChoice = InputToolbox.promptInt("\nChoice: ", 0, 5);
            switch (orderScreenChoice) {
                case 1:
                    processAddPokeBowlRequest();
                    break;
                case 2:
                    processAddSignatureBowlRequest();
                    break;
                case 3:
                    processAddDrinkRequest();
                    break;
                case 4:
                    processAddSpamMusubiRequest();
                    break;
                case 5:
                    processCheckoutRequest();
                    break;
                case 0:
                    System.out.println(CrayonBox.RED + "\nCancelling order and returning to home screen." + CrayonBox.RESET);
                    order = null;
                    break;
            }
        }
    }

    //! Method to add a PokeBowl to our order, if the user requested.
    public void processAddPokeBowlRequest() {


        //? Creating a Builder object from our PokeBowlBuilder class to allow us to Build PokeBowl objects choice by
        //? choice.
        PokeBowlBuilder bowlBuilder = new PokeBowlBuilder();

        BowlSize userSizeChoice = askForBowlSize();

        //? Call to our bowlBuilder Object. This method stores the BowlSize, or the size of the bowl, if we hand it to
        //? the method (userSizeChoice). The method then returns the builder object itself to whoever called it - which
        //? is the UserInterface in this case. Why does this method need to return anything? Why not void? It lets us
        //? chain calls - bowlBuilder.bowlSize().bowlBase() is possible because it gets returned after every call.
        bowlBuilder.bowlSize(userSizeChoice);

        System.out.println(CrayonBox.GREEN + "\nGreat choice!\n" + CrayonBox.RESET);


        //? Then, we call the Builder to save the user's base choice as the Base for this bowl. Then, the Builder
        //? is returned to the UserInterface class (who called it), which allows calls to be chained.
        bowlBuilder.bowlBase(askForBase());

        //? This is an int to count how many Topping objects were actually added to our PokeBowl. It will increase
        //? if toppings get added.
        int howManyToppingsAdded = 0;

        //? For each Category constant that we are calling category from the Array of constants returned from
        //? Category.values()

        do {
            for (Category category : Category.values()) {
                //? Stream the ToppingType.values() method's returned Array, and filter it by each toppingType we use
                //? the getCategory getter and see if it matches the current category Constant. If it does, put it in
                //? a ToppingType[] array with .toArray. We called this new array categoryToppings.
                ToppingType[] categoryToppings =
                        Arrays.stream(ToppingType.values())
                                .filter(toppingType -> toppingType.getCategory().equals(category))
                                .toArray(ToppingType[]::new);


                //? We are creating a new String[] Array that we can use to display to the user. The size of this String
                //? Array is the length of our categoryToppings array that we made just a bit ago, but we're adding
                //? + 1 to the size because that extra slot in the Array will be held by "Done" which allows the user
                //? to quit adding toppings / leave the loop. If we didn't do +1, "Done" would get placed at the last
                //? slot in the Array, then my for loop would fill every slot (including last slot) and "Done" would be
                //? discarded, meaning the user could never leave the topping loop and the program keeps asking forever.
                String[] categoryToppingNames = new String[categoryToppings.length + 1];
                //? The last spot will ALWAYS be equal to "Done"
                categoryToppingNames[categoryToppingNames.length - 1] = "Done";

                for (int i = 0; i < categoryToppings.length; i++) {
                    categoryToppingNames[i] = categoryToppings[i].getDisplayName();
                }

                boolean addToppingLoop = true;

                do {

                    String toppingChoice =
                            InputToolbox.promptOptions("\nWhat topping would you like to add? Choose from "
                                    + category.getDisplayName() + ":", categoryToppingNames);

                    if (toppingChoice.equalsIgnoreCase("Done")) {
                        addToppingLoop = false;
                    } else {
                        ToppingType userToppingChoice =
                                Arrays.stream(categoryToppings)
                                        .filter(toppingType -> toppingType.getDisplayName().equals(toppingChoice))
                                        .findFirst()
                                        .orElseThrow();

                        boolean wantsExtra =
                                InputToolbox.promptYesNo("Would you like an extra portion of " + toppingChoice + "?");

                        Topping newTopping = new Topping(userSizeChoice, userToppingChoice, wantsExtra);
                        bowlBuilder.addTopping(newTopping);
                        howManyToppingsAdded++;
                    }
                } while (addToppingLoop);
            }
            if (howManyToppingsAdded == 0) {
                System.out.println(CrayonBox.RED + "\nUh oh! As per Ahi Like It policy, a Poke Bowl must contain at least one topping!" +
                        " Please add a topping to continue building" + CrayonBox.RESET);
            }
        } while (howManyToppingsAdded == 0);

        askToRemoveTopping(bowlBuilder);

        boolean lava =
                InputToolbox.promptYesNo("Would you like to Make It Lava? (Spicy Mayo seared on top)");
        bowlBuilder.lava(lava);

        PokeBowl newPokeBowl = bowlBuilder.build();

        order.addItem(newPokeBowl);

        System.out.println(CrayonBox.GREEN + "You've added a " + newPokeBowl.getName()
                + " to your order, which costs $" + newPokeBowl.getPrice() + "." + CrayonBox.RESET);
        System.out.println(CrayonBox.YELLOW + "Your current total is: $" + order.calculateTotal() + CrayonBox.RESET);

    }

    public void processAddSignatureBowlRequest() {

        SignatureBowl[] signatureBowls = SignatureBowl.values();

        String[] signatureBowlNames = new String[signatureBowls.length + 1];

        signatureBowlNames[signatureBowlNames.length - 1] = "Return to order menu";

        for (int i = 0; i < signatureBowls.length; i++) {
            signatureBowlNames[i] = signatureBowls[i].getDisplayName();
        }

        String signatureBowlChoice =
                InputToolbox.promptOptions("What signature bowl would you like? ", signatureBowlNames);
        if (signatureBowlChoice.equalsIgnoreCase("Return to order menu")) {
            return;
        }
        SignatureBowl signatureBowlUserChoice =
                Arrays.stream(signatureBowls)
                        .filter(signatureBowl -> signatureBowl.getDisplayName().
                                equalsIgnoreCase(signatureBowlChoice))
                        .findFirst()
                        .orElseThrow();

        PokeBowlBuilder signatureBowlBuilder = new PokeBowlBuilder();
        signatureBowlBuilder.signatureBowl(signatureBowlUserChoice);
        BowlSize signatureBowlSizeChoice = askForBowlSize();
        signatureBowlBuilder.bowlSize(signatureBowlSizeChoice);
        Base signatureBowlBase = askForBase();
        signatureBowlBuilder.bowlBase(signatureBowlBase);

        List<ToppingType> signatureBowlToppings;

        switch (signatureBowlUserChoice) {
            case ONO_GRINDZ -> {
                signatureBowlToppings = OnoGrindz.DEFAULT_TOPPINGS;
            }
            case AHI_LOVER -> {
                signatureBowlToppings = AhiLover.DEFAULT_TOPPINGS;
            }
            case HAOLE -> {
                signatureBowlToppings = Haole.DEFAULT_TOPPINGS;
            }
            case KILAUEA -> {
                signatureBowlToppings = Kilauea.DEFAULT_TOPPINGS;
            }
            default -> throw new IllegalStateException("You must choose a valid signature bowl.");
        }


        for (ToppingType toppingType : signatureBowlToppings) {
            Topping newTopping = new Topping(signatureBowlSizeChoice, toppingType, false);
            signatureBowlBuilder.addTopping(newTopping);
        }

        askToRemoveTopping(signatureBowlBuilder);

        boolean lava;
        if (signatureBowlUserChoice == SignatureBowl.KILAUEA) {
            lava =
                    InputToolbox.promptYesNo("Kilauea comes with Make It Lava. Keep it? ");
        } else {
            lava =
                    InputToolbox.promptYesNo("Would you like to Make It Lava? (Spicy Mayo seared on top)");
        }
        signatureBowlBuilder.lava(lava);
        PokeBowl newSignatureBowl = signatureBowlBuilder.build();
        order.addItem(newSignatureBowl);
        if (signatureBowlUserChoice == SignatureBowl.ONO_GRINDZ || signatureBowlUserChoice == SignatureBowl.AHI_LOVER) {
            System.out.println(CrayonBox.GREEN + "You've added an " + newSignatureBowl.getName() + " to your order, which costs $" +
                    newSignatureBowl.getPrice() + "." + CrayonBox.RESET);
        } else {
            System.out.println(CrayonBox.GREEN + "You've added a " + newSignatureBowl.getName() + " to your order, which costs $" +
                    newSignatureBowl.getPrice() + "." + CrayonBox.RESET);
        }
        System.out.println(CrayonBox.YELLOW + "Your current total is: $" + order.calculateTotal() + CrayonBox.RESET);
    }

    //! A method to add a drink to the order, if requested by the user
    public void processAddDrinkRequest() {

        DrinkType[] drinkTypes = DrinkType.values();
        String[] drinkTypeNames = new String[drinkTypes.length];
        for (int i = 0; i < drinkTypes.length; i++) {
            drinkTypeNames[i] = drinkTypes[i].getDisplayName();
        }

        String drinkTypeChoice =
                InputToolbox.promptOptions("What kind of drink would you like? \n", drinkTypeNames);

        DrinkType userDrinkTypeChoice =
                Arrays.stream(drinkTypes)
                        .filter(type -> type.getDisplayName().equals(drinkTypeChoice))
                        .findFirst()
                        .orElseThrow();

        DrinkSize[] drinkSizes = DrinkSize.values();
        String[] drinkSizeNames = new String[drinkSizes.length];
        for (int i = 0; i < drinkSizes.length; i++) {
            drinkSizeNames[i] = drinkSizes[i].getDisplayName();
        }

        String drinkSizeChoice =
                InputToolbox.promptOptions("What size " + userDrinkTypeChoice.getDisplayName() +
                        "? \n", drinkSizeNames);

        DrinkSize userDrinkSizeChoice =
                Arrays.stream(drinkSizes)
                        .filter(size -> size.getDisplayName().equals(drinkSizeChoice))
                        .findFirst()
                        .orElseThrow();

        Drink newDrink;

        if (userDrinkTypeChoice == DrinkType.HAWAIIAN_MOON) {
            DrinkFlavor[] drinkFlavors = DrinkFlavor.values();
            String[] drinkFlavorNames = new String[drinkFlavors.length];
            for (int i = 0; i < drinkFlavors.length; i++) {
                drinkFlavorNames[i] = drinkFlavors[i].getDisplayName();
            }

            String drinkFlavorChoice =
                    InputToolbox.promptOptions("What flavor of Hawaiian Moon today? \n", drinkFlavorNames);
            DrinkFlavor userDrinkFlavorChoice =
                    Arrays.stream(drinkFlavors)
                            .filter(flavor -> flavor.getDisplayName().equals(drinkFlavorChoice))
                            .findFirst()
                            .orElseThrow();
            newDrink = new Drink(userDrinkSizeChoice, userDrinkTypeChoice, userDrinkFlavorChoice);
        } else {
            newDrink = new Drink(userDrinkSizeChoice, userDrinkTypeChoice);
        }
        order.addItem(newDrink);
        System.out.println(CrayonBox.GREEN + "You've added a " + newDrink.getName() + " to your order for $" + newDrink.getPrice() + CrayonBox.RESET);
        System.out.println(CrayonBox.YELLOW + "Your current total is: $" + order.calculateTotal() + CrayonBox.RESET);
    }

    public void processAddSpamMusubiRequest() {

        MusubiType[] musubiTypes = MusubiType.values();
        String[] musubiTypeNames = new String[musubiTypes.length];
        for (int i = 0; i < musubiTypes.length; i++) {
            musubiTypeNames[i] = musubiTypes[i].getDisplayName();
        }

        String musubiTypeChoice =
                InputToolbox.promptOptions("What kind of Musubi would you like? \n", musubiTypeNames);

        MusubiType userMusubiTypeChoice =
                Arrays.stream(musubiTypes)
                        .filter(musubiType -> musubiType.getDisplayName().equals(musubiTypeChoice))
                        .findFirst()
                        .orElseThrow();

        SpamMusubi newSpamMusubi = new SpamMusubi(userMusubiTypeChoice);
        order.addItem(newSpamMusubi);
        if (userMusubiTypeChoice == MusubiType.EGG) {
            System.out.println(CrayonBox.GREEN + "You've added an " + newSpamMusubi.getName() +
                    " to your order for $" + newSpamMusubi.getPrice() + CrayonBox.RESET);
        } else {
            System.out.println(CrayonBox.GREEN + "You've added a " + newSpamMusubi.getName() +
                    " to your order for $" + newSpamMusubi.getPrice() + CrayonBox.RESET);
        }
        System.out.println(CrayonBox.YELLOW + "Your current total is: $" + order.calculateTotal() + CrayonBox.RESET);

    }

    public void processCheckoutRequest() {

        if (!order.isValid()) {
            System.out.println(CrayonBox.RED + "There are no items in your order! You have to have at least one item to checkout." + CrayonBox.RESET);
            return;
        }

        System.out.println(CrayonBox.CYAN + "\nYour order: \n" + CrayonBox.RESET);
        printOrderItems();
        System.out.println(CrayonBox.CYAN + "---".repeat(10) + CrayonBox.RESET);
        System.out.println(CrayonBox.BOLD + CrayonBox.YELLOW + "Your total is: $" + order.calculateTotal() + CrayonBox.RESET);

        System.out.println(CrayonBox.CYAN + "Please choose one of the options below: " + CrayonBox.RESET);
        System.out.println("\n1) Confirm Order\n0) Cancel Order");
        int checkoutChoice = InputToolbox.promptInt("\nChoice: \n", 0, 1);

        switch (checkoutChoice) {
            case 1:
                System.out.println(CrayonBox.GREEN + "Order confirmed! Thank you for eating at Ahi Like It!\n" + CrayonBox.RESET);
                order.confirm();
                ReceiptWriter.saveReceipt(order);
                order = null;
                break;
            case 0:
                System.out.println(CrayonBox.RED + "Order cancelled! Thank you for eating at Ahi Like It!\n" + CrayonBox.RESET);
                order = null;
                break;
        }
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

    private void printOrderItems() {
        int itemCount = 1;
        for (MenuItem item : order.getItems()) {
            System.out.println(itemCount + ") $" + item.getPrice() + " " + item.getDescription());
            itemCount++;
        }
    }

    private BowlSize askForBowlSize() {

        //? This creates an Array containing each value from our BowlSize enum. We call it bowlSizes and set it to
        //? contain what BowlSize's built in values() method returns. The values() method returns a new array holding
        //? every constant we created in the enum, in the order we declared them. The Java Compiler writes every
        //? values() method.
        BowlSize[] bowlSizes = BowlSize.values();
        //? Creating a String Array called bowlSizeOptions, and we set the correct size of the Array by passing in
        //? the length of our bowlSizes Array, as bowlSizes.length holds an int. Before our loop, every index in this
        //? Array is equal to null.
        String[] bowlSizeOptions = new String[bowlSizes.length];

        //? for loop - start at 0, loop so long as 'i' is less than how many values are within the bowlSizes Array.
        for (int i = 0; i < bowlSizes.length; i++) {
            //? On every pass, set String Array's index (starting at 0) to hold the display name that exists at the same
            //? index within the enum value Array.
            bowlSizeOptions[i] = bowlSizes[i].getDisplayName();
        }
        //? Prompting the user, using a helper method, for the desired size of their Poke Bowl and providing our
        //? String Array that we just procured as the list of options. Storing their answer within String sizeChoice.
        String sizeChoice =
                InputToolbox.promptOptions("What size of Poke Bowl today? \n", bowlSizeOptions);


        //? We need the actual BowlSize value, not just a String. So we turn our bowlSizes Array into a stream, filter
        //? by grabbing each bowlSize display name, and find the first one that equals the user's answer. If we don't
        //? find a match, throw an exception.

        // ! BREAKING THIS DOWN FURTHER -
        // ! Arrays.stream(bowlSizes) is a stream of BowlSize constants.
        // ! filter() compares EACH constant's display name using the getter we created - BUT it keeps the WHOLE constant
        // ! not just the display name.
        // ! findFirst() returns an Optional <BowlSize>. This is just a box - it COULD hold one BowlSize, or nothing.
        // ! orElseThrow() opens the box. If a BowlSize is in it, I get it. If the box is empty, it throws.

        //! The lambda asks a yes or no - bowlSize -> bowlSize.getDisplayName().equals(sizeChoice) returns true or false
        //! for each constant. filter then lets through every constant that returned true, and discards the others.
        //! findFirst() takes the first one that got through and puts it in the Optional box.
        BowlSize userSizeChoice =
                Arrays.stream(bowlSizes)
                        .filter(bowlSize -> bowlSize.getDisplayName().equals(sizeChoice))
                        .findFirst()
                        .orElseThrow();
        return userSizeChoice;
    }

    private Base askForBase() {

        //! Creating a String Array that holds our multiple options, so that the promptOptions helper method
        //! has an Array to loop over and input validate cleanly.
        Base[] bowlBases = Base.values();
        String[] baseOptionStrings = new String[bowlBases.length];
        for (int i = 0; i < bowlBases.length; i++) {
            baseOptionStrings[i] = bowlBases[i].getDisplayName();
        }

        //! Storing user's choice of base for the PokeBowl so we can build the order later with this variable.
        String baseChoice =
                InputToolbox.promptOptions("What type of base for your Poke Bowl? \n", baseOptionStrings);

        //? Our InputToolbox method promptOptions translated the user's typed number into the matching option text
        //? from the array. We saved that text as a String called baseChoice, and are seeing which Constant from bowlBases
        //? matches. So we turn bowlBases (our Base[] array) into a Stream with Arrays.stream, filter every
        //? base value to compare each base value's display name and see if it equals the user's String input (baseChoice)
        //? if it does, we get the entire Constant back, not just the display name. We don't need to continue filtering
        //? after we find the first match so it's just findFirst() and see if our box contains a Base or does not and
        //? orElseThrow() throws if the box is empty.

        Base userBaseChoice =
                Arrays.stream(bowlBases)
                        .filter(base -> base.getDisplayName().equals(baseChoice))
                        .findFirst()
                        .orElseThrow();
        return userBaseChoice;
    }

    private void askToRemoveTopping(PokeBowlBuilder bowlBuilder) {
        boolean removeTopping =
                InputToolbox.promptYesNo("Would you like to remove a topping?");

        if (!removeTopping) {
            return;
        }

        boolean removeToppingLoop = true;

        do {
            List<Topping> currentToppings = bowlBuilder.getToppings();
            String[] currentToppingNames = new String[currentToppings.size() + 1];
            currentToppingNames[currentToppingNames.length - 1] = "Done";
            for (int i = 0; i < currentToppings.size(); i++) {
                currentToppingNames[i] = currentToppings.get(i).getToppingType().getDisplayName();
            }

            if (currentToppings.size() == 1) {
                System.out.println(CrayonBox.RED + "A Poke Bowl must have at least one topping. We can't remove any more! Sorry! " + CrayonBox.RESET);
                return;
            }

            String removeToppingUserChoice =
                    InputToolbox.promptOptions("Which topping would you like to remove?", currentToppingNames);

            if (removeToppingUserChoice.equals("Done")) {
                removeToppingLoop = false;
            } else {
                Topping toppingToRemove =
                        currentToppings.stream()
                                .filter(topping -> topping.getToppingType().getDisplayName().equalsIgnoreCase(removeToppingUserChoice))
                                .findFirst()
                                .orElseThrow();
                bowlBuilder.removeTopping(toppingToRemove.getToppingType());
                System.out.println(CrayonBox.GREEN + "Removed Topping: " + removeToppingUserChoice + "." + CrayonBox.RESET);
            }

        } while (removeToppingLoop);

    }

}
