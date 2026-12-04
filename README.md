# Ahi Like It

## Summary
Ahi Like It (a pun on "I like it") is a Hawaiian poke bowl shop, and this is its terminal-based point-of-sale app. I came up with the idea and the name while brainstorming at my hungriest, and the food that sounded best to me is what I went with. I also have Hawaiian heritage. Customers build their own Poke Bowls step by step, in the flow of a store like Chipotle. There are also Hawaiian-themed drinks, and Spam Musubi as a side in three kinds: Classic, Teriyaki or Egg. When the order is done, the app shows a checkout summary with a total calculated from every item, including how each bowl was built (toppings, topping tiers and extras), and saves the order as a receipt file in a receipts folder.

## Features

### Home screen
- Start a **New Order** or **Exit** the app. The app keeps running until you choose Exit.

### Order screen
- **Build a Custom Poke Bowl**, **Add a Signature Poke Bowl**, **Add a Drink**, **Add a Spam Musubi**, **Checkout** or **Cancel Order**.
- Shows everything in your order every time the menu comes back, with the most recently added item last.
- Cancel Order throws the order away and goes back to the home screen.

### Building a Poke Bowl
- Choose the **size** first: Keiki, Regular or Big Makuahine.
- Choose your **base**: White Rice, Brown Rice, Mixed Greens, or Half Rice, Half Greens.
- Add **toppings** one category at a time: Proteins, Regular Toppings, Premium Toppings and Sauces (20 toppings in all). Each menu repeats until you pick **Done**, so you can add as many toppings as you like or skip a category.
- Every topping can be an **extra portion**.
- **Ahi Like It policy:** a bowl must have at least one topping. If you choose Done in every category, the app explains the policy and takes you back through the toppings.
- **Make It Lava** (optional): spicy mayo seared on top.
- Before Make It Lava, you can **remove toppings** you changed your mind about. A bowl always keeps at least one topping.
- After the bowl is added, the app shows its price and your running order total.

### Signature Poke Bowls
- Four ready-made bowls: **Ono Grindz**, **Ahi Lover**, **Haole** and **Kilauea**. See [Signature bowls](#signature-bowls) for what's in each one.
- You still choose the **size** and **base**, like at Subway, where a signature sandwich comes on whatever bread you want.
- The bowl starts with its signature toppings, and you can **remove** any you don't want ("this bowl, but no green onion").
- **Kilauea** is named after a volcano, so it comes with Make It Lava. You can still say no.
- A signature bowl is priced the same way as a custom bowl: its size plus its toppings.

### Pricing
- The bowl's price depends on its size.
- **Proteins and premium toppings cost more on bigger bowls**, and so do their extra portions. Regular toppings and sauces are always included.
- See [Menu and prices](#menu-and-prices) for the full table.

### Drinks
- Choose a size: Small, Medium or Large.
- **Hawaiian Moon** comes in 8 flavors. The **Pineapple Whip Float** has no flavor choice and costs $2.00 more.

### Spam Musubi (side)
- Three kinds: **Classic**, **Teriyaki** or **Egg**, each with its own price.

### Checkout
- Shows every item in your order with its price, including each Poke Bowl's full breakdown (base, toppings, extras, Lava), and the order total.
- Checkout won't let you continue with an empty order.
- **Confirm** saves a receipt and goes back to the home screen. **Cancel** throws the order away and goes back to the home screen.

### Receipts
- Each confirmed order is saved as its own file, named by the date and time it was placed: `receipts/yyyyMMdd-HHmmss.txt` (e.g. `20261202-140137.txt`).
- The `receipts` folder is created automatically if it doesn't exist.
- The receipt shows the same details and total as the checkout screen.

### Behind the scenes
- **Bad input never crashes the app.** Every prompt goes through one input helper class that asks again until it gets a valid answer.
- **Exact money math:** all prices use `BigDecimal` created from Strings, so there are no rounding errors like you can get with `double`.
- **Prices live in enums:** sizes, bases, topping categories, drinks and musubi types carry their own display names and prices.
- **Polymorphism:** the order total and the item descriptions loop over every item and let each one answer for itself (`getPrice()`, `getDescription()`).
- **Builder pattern:** Poke Bowls are built step by step with a `PokeBowlBuilder`, which refuses to build a bowl without a size, base or topping.
- **Immutable Poke Bowls:** once built, a bowl can't be changed.
- **14 JUnit 5 unit tests** check topping prices by size, extras, bowl totals, Make It Lava, the builder's rules, removing toppings, immutability and order totals.
- **Inheritance:** each signature bowl is its own class that extends `PokeBowl`. It passes its own name up with `super(...)` and keeps its recipe in a `static final` list, so all four share `PokeBowl`'s pricing and description code.

## Menu and prices

### Poke Bowls

| | Keiki | Regular | Big Makuahine |
|---|---|---|---|
| **Bowl** | $10.00 | $13.00 | $16.00 |
| **Proteins** | $1.00 | $2.00 | $3.00 |
| Extra protein | $0.50 | $1.00 | $1.50 |
| **Premium toppings** | $0.75 | $1.50 | $2.25 |
| Extra premium | $0.30 | $0.60 | $0.90 |
| **Regular toppings** (and extra) | included | included | included |
| **Sauces** (and extra) | included | included | included |
| **Make It Lava** | free | free | free |

**Bases** (no extra charge): White Rice, Brown Rice, Mixed Greens, Half Rice, Half Greens

**Toppings**
- **Proteins:** Ahi (Tuna), Spicy Ahi (Spicy Tuna), Salmon, Shoyu Tako (Octopus), Garlic Shrimp, Huli Huli Chicken
- **Premium toppings:** Avocado, Crab Salad, Masago (Orange Roe), Macadamia Crunch
- **Regular toppings:** Green Onion, Cucumber, Edamame, Pineapple, Furikake, Wasabi, Roasted Nori
- **Sauces:** Shoyu, Spicy Mayo, Ponzu

**Example:** a Big Makuahine bowl with Ahi (extra) and Avocado (extra) costs
$16.00 + $3.00 + $1.50 + $2.25 + $0.90 = **$23.65**.

### Signature bowls

| Bowl | Toppings | Keiki | Regular | Big Makuahine |
|---|---|---|---|---|
| **Ono Grindz** | Ahi, Salmon, Green Onion, Edamame, Cucumber, Ponzu, Avocado, Crab Salad | $13.50 | $20.00 | $26.50 |
| **Ahi Lover** | Ahi, Spicy Ahi, Cucumber, Green Onion, Ponzu, Crab Salad, Avocado, Roasted Nori | $13.50 | $20.00 | $26.50 |
| **Haole** | Huli Huli Chicken, Garlic Shrimp, Edamame, Pineapple, Shoyu, Avocado, Macadamia Crunch | $13.50 | $20.00 | $26.50 |
| **Kilauea** | Salmon, Spicy Ahi, Cucumber, Furikake, Spicy Mayo, Crab Salad, plus Make It Lava | $12.75 | $18.50 | $24.25 |

Prices are before removing toppings. Removing a protein or premium topping lowers the price.

### Drinks

| | Small | Medium | Large |
|---|---|---|---|
| **Hawaiian Moon** | $2.50 | $4.50 | $6.50 |
| **Pineapple Whip Float** | $4.50 | $6.50 | $8.50 |

**Hawaiian Moon flavors:** Guava, Lilikoi, Iced Tea, Green Tea, Pineapple, Orange, Mango, Fruit Punch.
The Pineapple Whip Float has no flavor choice.

### Spam Musubi (side)

| Classic | Teriyaki | Egg |
|---|---|---|
| $3.00 | $4.50 | $2.00 |

Topping prices follow the brief's price table. The bowl, drink and musubi prices are my own, and my instructor approved them.

## How to run

### What you need
- **Java 17** (I used Amazon Corretto 17)
- **IntelliJ IDEA** from JetBrains (the free Community Edition works)
- **Git**

### Steps
1. Clone the repository:
   ```
   git clone https://github.com/Kay37/ahi-like-it.git
   ```
2. Open the `ahi-like-it` folder in IntelliJ. It's a Maven project, so IntelliJ loads it from `pom.xml`.
3. If IntelliJ asks for a JDK, choose Java 17 (**File → Project Structure → SDK**).
4. Open `src/main/java/com/pluralsight/AhiLikeItApp.java` and click the green ▶ Run button next to `main`.
5. The app runs in IntelliJ's Run window. Type your answers there.

### Run the tests
Right-click the `src/test/java` folder in IntelliJ and choose **Run 'All Tests'**. All 14 should pass with green checks.

### Where to find receipts
After you confirm an order at checkout, its receipt is saved in the `receipts/` folder in the project's main folder, next to `pom.xml`. The folder is created the first time you confirm an order.

## Screenshots

What the app looks like in IntelliJ's console. Headings are cyan, prices and totals are yellow, warnings are red, and success messages are green.

### Start screen

The Kilauea volcano banner, the welcome message and the home menu.

![Start screen with the Kilauea volcano banner and the home menu](screenshots/home-screen.png)

### Order screen

The order menu for a new order:

![Order screen menu for a new, empty order](screenshots/order-screen.png)

After adding items, each one is confirmed in green with the running total in yellow, and the whole order is listed above the menu every time it comes back, newest last:

![Order screen listing a signature bowl, a drink and a musubi, with the running total](screenshots/order-screen-with-items.png)

### Building a custom Poke Bowl

Size and base first, then one menu per topping category. Each menu repeats until **Done**, and every topping asks about an extra portion.

![Building a custom bowl: picking the size, the base, a protein and the regular toppings menu](screenshots/custom-bowl-1.png)

Then premium toppings and sauces, the chance to remove a topping, and Make It Lava. The finished Big Makuahine bowl (Ahi, Avocado, Shoyu and Lava) costs $21.25:

![Building a custom bowl: premium toppings, sauces, remove a topping, Make It Lava, and the price](screenshots/custom-bowl-2.png)

### Adding a signature Poke Bowl

Pick a signature bowl, then its size and base. The bowl starts with its own recipe, and the customer can still remove toppings and choose Make It Lava. A Regular Ono Grindz costs $20.00:

![Adding a Regular Ono Grindz signature bowl, with its recipe listed in the order](screenshots/signature-bowl.png)

### Checkout

Checkout lists every item with its price, including how each bowl was built, then the total. Confirm saves a receipt, and Cancel throws the order away:

![Checkout showing the order, the total, and the confirm or cancel menu](screenshots/checkout.png)

### Receipt file

Confirming that order saved `receipts/20261203-231833.txt`, named by the date and time it was placed. Here it is opened in IntelliJ:

![The saved receipt file for the Ono Grindz order, total $20.00](screenshots/receipt.png)

## Sample receipt

Confirming an order saves a file like `receipts/20261202-164919.txt`:

```text
Ahi Like It - Hawaiian Poke Bowls
12/02/2026 - 04:49:19 PM
Items:
----------------------
1) $26.65 Big Makuahine Poke Bowl
     Base: Brown Rice
     Proteins: Ahi (Tuna) (extra)
     Proteins: Salmon
     Regular Toppings: Cucumber
     Regular Toppings: Furikake
     Premium Toppings: Avocado (extra)
     Sauces: Spicy Mayo
     Make It Lava
2) $4.50 Medium Lilikoi Hawaiian Moon
3) $4.50 Teriyaki Musubi
----------------------
Total: $35.65
```

The Big Makuahine bowl's price shows the size-based pricing: $16.00 for the bowl, $3.00 + $1.50 for Ahi with extra, $3.00 for Salmon, and $2.25 + $0.90 for Avocado with extra. Regular toppings, sauces and Make It Lava are included.

## Project structure

```
ahi-like-it
├── diagrams/
│   ├── class-diagram.png
│   └── demo-day-map.png
├── pom.xml
├── README.md
├── screenshots/
│   └── (pictures of each screen)
├── src/main/java/com/pluralsight
│   ├── AhiLikeItApp.java
│   ├── models/
│   │   ├── Priceable.java
│   │   ├── MenuItem.java
│   │   ├── PokeBowl.java
│   │   ├── OnoGrindz.java, AhiLover.java, Haole.java, Kilauea.java
│   │   ├── PokeBowlBuilder.java
│   │   ├── Topping.java
│   │   ├── Drink.java
│   │   ├── SpamMusubi.java
│   │   ├── Order.java
│   │   └── enums/
│   │       ├── BowlSize.java, Base.java, Category.java, ToppingType.java
│   │       ├── DrinkSize.java, DrinkType.java, DrinkFlavor.java, MusubiType.java
│   │       └── SignatureBowl.java
│   ├── userinterface/
│   │   └── UserInterface.java
│   └── utility/
│       ├── AsciiArt.java
│       ├── CrayonBox.java
│       ├── InputToolbox.java
│       └── ReceiptWriter.java
└── src/test/java/com/pluralsight/models
    ├── ToppingTest.java
    ├── PokeBowlTest.java
    ├── PokeBowlBuilderTest.java
    └── OrderTest.java
```

- **`com.pluralsight`**: home of the main class, `AhiLikeItApp`. All it does is create a `UserInterface` object and call `display()` on it to start the app.
- **`models`**: the real things in the shop.
  - `Priceable` is an interface for anything in the shop that has a price.
  - `MenuItem` is the abstract parent class of `PokeBowl`, `Drink` and `SpamMusubi`, the things a customer can order.
  - `OnoGrindz`, `AhiLover`, `Haole` and `Kilauea` are the signature bowls. Each one extends `PokeBowl` and holds its own recipe.
  - `PokeBowlBuilder` builds a Poke Bowl one step at a time. It can start from a signature recipe, remove toppings, and builds the right kind of bowl at the end.
  - `Topping` has a price but isn't a menu item, since it can't be ordered on its own.
  - `Order` holds the customer's menu items and calculates the total.
- **`models.enums`**: the menu's fixed choices, such as sizes, bases, toppings, signature bowls, drinks and musubi types. Each one holds its display name and, where it has one, its price. `Category` also has methods that pick a topping's price based on the bowl's size.
- **`userinterface`**: `UserInterface` is everything the user sees: the menus, and how they loop, continue or end. It asks the models for prices and totals but never calculates them itself.
- **`utility`**: helpers that keep the rest of the code simple. `AsciiArt` holds the volcano banner shown when the app starts. `CrayonBox` holds the color codes for headings, totals, warnings and success messages. `InputToolbox` keeps asking until it gets a valid answer, so bad input never crashes the app. `ReceiptWriter` saves each confirmed order as a receipt file.
- **`src/test/java`**: the JUnit 5 unit tests, one test class per model they check.
- **`diagrams`**: two views of how the classes connect (shown in [Diagrams](#diagrams) below).
- **`screenshots`**: pictures of each screen, shown in [Screenshots](#screenshots).

## Diagrams

### Standard UML class diagram

Every field, and every method with its parameters and return type. Best for programmers who want every detail. I kept it in sync with the code using a drift log, so it matches the final code.

![Standard UML class diagram](diagrams/class-diagram.png)

### Demo Day map

A guided tour of how the classes work together, color-coded with a key. Best for an audience watching a demo, or anyone who does not know Java.

![Demo Day map showing how the classes work together](diagrams/demo-day-map.png)

## Interesting code

`build()` is a method in `PokeBowlBuilder` that takes the customer's choices for their poke bowl, which we recorded one by one, and builds an immutable `PokeBowl` from them.

```java
public PokeBowl build() {
    if (bowlSize == null) {
        throw new IllegalStateException("The bowl size must be chosen.");
    }
    if (bowlBase == null) {
        throw new IllegalStateException("The bowl base must be chosen.");
    }
    if (toppings.isEmpty()) {
        throw new IllegalStateException("A poke bowl must have at least one topping.");
    }

    if (signatureBowl == null) {
        return new PokeBowl(bowlSize, bowlBase, toppings, lava);
    } else {
        switch (signatureBowl) {
            case ONO_GRINDZ -> { return new OnoGrindz(bowlSize, bowlBase, toppings, lava); }
            case AHI_LOVER -> { return new AhiLover(bowlSize, bowlBase, toppings, lava); }
            case HAOLE -> { return new Haole(bowlSize, bowlBase, toppings, lava); }
            case KILAUEA -> { return new Kilauea(bowlSize, bowlBase, toppings, lava); }
        }
        throw new IllegalStateException("You must choose a valid signature bowl.");
    }
}
```

- **Guard clauses come first:** if the size, the base or the toppings are missing, `build()` throws an `IllegalStateException` instead of making a broken bowl. Every Ahi Like It bowl needs at least one topping.
- **Custom or signature:** if `signatureBowl` is `null`, the customer built their own bowl, so it returns a plain `PokeBowl`. Otherwise a `switch` on the `SignatureBowl` enum picks the right subclass, and each one passes its name and size up with `super(...)`, so the receipt says "Regular Ono Grindz".
- **The result can't change:** every `PokeBowl` field is `private final`, there are no setters, and the constructor stores a `List.copyOf` the toppings. Once the bowl is built, it stays the way the customer ordered it.
- **Why it matters:** whichever bowl comes out, the rest of the app (the order total, checkout and the receipt) just sees a `PokeBowl` and calls `getPrice()` and `getDescription()`. That's polymorphism.

## Future improvements

- **Edit the order:** remove a single item from the order, instead of only being able to cancel the whole order.
- **Cleaner `UserInterface`:** break the screens into smaller helper methods, especially the repeated "list the options, ask, find the match" steps in each menu.
- **More unit tests:** cover drinks, Spam musubi and the signature bowls too.
- **Safer order list:** `Order.getItems()` returns the real list, so other code could change an order without `addItem()`. Returning `List.copyOf(items)` would fix it, the same way `PokeBowl` protects its toppings.
- **Unique receipt names:** two orders confirmed in the same second get the same file name, so the second overwrites the first. Adding milliseconds to the name would fix it.

## How I used AI

I wrote the Java code myself. I used Claude (an AI assistant) as a coach, not as a code writer:
- **Theory lessons:** it walked me through Java ideas as I needed them, like constructor chaining with `this(...)` and `super(...)`, `static`, `List.of` and `List.copyOf`, enums, streams and lambdas. I kept these lessons as notes to study for Demo Day.
- **Hints, not answers:** when I was stuck, it explained the error message and asked questions to point me toward the fix, instead of handing me the code.
- **Code reviews:** it reviewed code I had already written and ran test orders to catch bugs, like a bowl losing its last topping.
- **README:** I wrote the content, and Claude refined the grammar and wording so it reads clearly in my own voice.
- **Diagrams:** Claude helped draw and update the class diagram and the Demo Day map in Lucidchart, and kept a drift log so they match the final code.
