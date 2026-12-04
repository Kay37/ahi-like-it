package com.pluralsight.utility;

// Holds the ASCII art printed by the app.
// Every backslash in the art is written as \\ because a single \ starts an escape in a Java text block.
public class AsciiArt {

    // Home screen banner: Kilauea volcano over the shop name (68 characters wide).
    public static final String BANNER = """
                                          (   )  (
                                        (    )    )
                                          )  (   (
                                         /\\/\\/\\/\\/\\
                                        /   LAVA   \\
                                       /            \\
            __________________________/              \\__________________________
                      _    _ _____    _      _____ _  ________    _____ _______
                /\\   | |  | |_   _|  | |    |_   _| |/ /  ____|  |_   _|__   __|
               /  \\  | |__| | | |    | |      | | | ' /| |__       | |    | |
              / /\\ \\ |  __  | | |    | |      | | |  < |  __|      | |    | |
             / ____ \\| |  | |_| |_   | |____ _| |_| . \\| |____    _| |_   | |
            /_/    \\_\\_|  |_|_____|  |______|_____|_|\\_\\______|  |_____|  |_|
                           Hawaiian Poke Bowls  ~  Make It Lava!
            """;

    // Smaller version of the same banner (56 characters wide), for narrow windows.
    public static final String BANNER_SMALL = """
                                    (   )  (
                                  (    )    )
                                    )  (   (
                                   /\\/\\/\\/\\/\\
                                  /   LAVA   \\
                                 /            \\
            ____________________/              \\____________________
                _    _   _ ___    _     ___ _  _______    ___ _____
               / \\  | | | |_ _|  | |   |_ _| |/ / ____|  |_ _|_   _|
              / _ \\ | |_| || |   | |    | || ' /|  _|     | |  | |
             / ___ \\|  _  || |   | |___ | || . \\| |___    | |  | |
            /_/   \\_\\_| |_|___|  |_____|___|_|\\_\\_____|  |___| |_|
                     Hawaiian Poke Bowls  ~  Make It Lava!
            """;
}
