import java.util.Scanner;

public class Main {

    /*
        Scanner name is userInput for getting the input
        of the user.
    */
    static final private Scanner userInput = new Scanner(System.in);

    /*
        initialize Math.random for randomized ticket numbers.
    */
    static int ticketNumber;

    /*
        Declared private and final variable for vip pricing and student pricing.
        Using final as unchangeable value and private.
    */
    static private int RegularPrice = 0; // declare and store the regular pricing of each bus routes.
    static final private int VipPrice = 50; // additional price for vip tickets.
    static final private int StudentPrice = 20; // discounts for students.

    /*
        Variables for selected destination and ticket and also for the placeholder of the value
        for destination.
    */
    static private int inputFromDestination;
    static private String selectDestination;
    static private String selectedDestination;
    static private String selectedTicket;
    static private String destination = "";
    static private String fromDestination = "";

    /*
        Placeholder for the total pricing for regular, vip, and student
        And final price for calculation and finalization of price.
    */
    static private int totalPrice;
    static private int finalPrice;

    /*
        Label or identifier for which ticket or method is used for the transaction.
    */
    static final private String regular = "REGULAR";
    static final private String vip = "VIP";
    static final private String student = "STUDENT";

    /*
        ANSI Escape Codes for color formatting and readability.
    */
    static final String RESET = "\u001B[0m";
    static final String GREEN = "\u001B[32m";
    static final String RED = "\u001B[31m";
    static final String YELLOW = "\u001B[33m";
    static final String BRIGHT_YELLOW = "\u001B[93m";
    static final String BLUE = "\u001B[34m";
    static final String PURPLE = "\u001B[35m";
    static final String CYAN = "\u001B[36m";
    static final String WHITE = "\u001B[37m";
    static final String BRIGHT_MAGENTA = "\u001B[95m";
    static final String TEXT_DIM = "\u001B[2m";
    static final String TEXT_RESET = "\u001B[0m";

    /*
        Destinations

        Mustaon will explain this
    */
    static final private String DIGOS = "DIGOS";
    static final private String DAVAO = "DAVAO";
    static final private String TORIL = "TORIL";
    static final private String PANABO = "PANABO";
    static final private String CARMEN = "CARMEN";
    static final private String TAGUM = "TAGUM";


    /*
        A list of methods used in the project.
        such as printOrderSummary for the receipt of the purchase.

        Gabb will explain this part
    */
    static void printOrderSummary(String ticketType, String destination, int finalPrice, int RegularPrice, String from) {

        ticketNumber = (int)(Math.random() * 9000) + 1000; // automatically generates number when the method is called.

        System.out.println("\n" + CYAN + "=========== ORDER SUMMARY ===========" + RESET);
        System.out.printf(BLUE + "Ticket Number     : " + RESET + TEXT_DIM + "%d%n" + TEXT_RESET, ticketNumber);
        System.out.printf(BLUE + "Ticket Type       : " + RESET + TEXT_DIM + "%S%n" + TEXT_RESET, ticketType);
        System.out.printf(BLUE + "From              : " + RESET + TEXT_DIM + "%S%n" + TEXT_RESET, from);
        System.out.printf(BLUE + "Destination       : " + RESET + TEXT_DIM + "%S%n" + TEXT_RESET, destination);
        System.out.printf(YELLOW + "Regular Price     : " + RESET + TEXT_DIM + "%d%n" + TEXT_RESET, RegularPrice); // 150

        if(ticketType.equals(vip)) {
            System.out.printf(GREEN + "Additional        : " + RESET + "%d%n", VipPrice); // Example VipPrice 200 + 50 = 250
        }
        if(ticketType.equals(student)) {
            System.out.printf(GREEN + "Discount          : " + RESET + "%d%n", StudentPrice); // Example StudentPrice 20 150 - 20 = 130
        }

        System.out.println(BRIGHT_YELLOW + "Total Price (PHP) : " + RESET + finalPrice);
        System.out.println(CYAN + "=====================================" + RESET);
    }

    // regularTicket method for Regular option of the ticket, with default pricing.
    // magcantara will explain this part
    static void regularTicket() {

        System.out.println(GREEN + "\n========================================" + RESET);
        System.out.printf(BRIGHT_YELLOW + "Ticket name: " + GREEN + "%S%n" + RESET, regular);
        System.out.println(WHITE + "Regular fare per bus terminal distance" + RESET);
        System.out.println(CYAN + "Davao region bus route. Please select where you came from." + RESET);
        System.out.println(PURPLE + "1"+ RESET + BRIGHT_MAGENTA + " - Digos City");
        System.out.println(PURPLE + "2"+ RESET + BRIGHT_MAGENTA + " - Toril City" + RESET );
        System.out.println(PURPLE + "3"+ RESET + BRIGHT_MAGENTA + " - Davao City" + RESET);
        System.out.println(PURPLE + "4"+ RESET + BRIGHT_MAGENTA + " - Panabo City" + RESET);
        System.out.println(PURPLE + "5"+ RESET + BRIGHT_MAGENTA + " - Carmen Municipality" + RESET);
        System.out.println(PURPLE + "6"+ RESET + BRIGHT_MAGENTA + " - Tagum City" + RESET);
        System.out.println(PURPLE + "0"+ RESET + BRIGHT_MAGENTA + " - Return" + RESET);
        System.out.println(GREEN + "==========================================" + RESET);
        System.out.print(WHITE + "From: " + RESET);
        inputFromDestination = userInput.nextInt(); // 3
        userInput.nextLine(); // To stop or avoid the nextInt skipping the next line of String input.

        // inputFromDestination = 3 "DAVAO"
        /*
            Checks the input of the user if they want to return or not.
            And if the input is invalid it returns to the menu.
        */
        if(inputFromDestination == 0) {
            System.out.println(RED + "Returning..." + RESET);
            return;
        } else if(inputFromDestination > 6) {
            System.out.println(RED + "Invalid input!! Returning..." + RESET);
            return;
        }

        selectDestination = Integer.toString(inputFromDestination); // 3 = "3"

        switch (selectDestination) {
            case "1" -> { // Digos City
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Toril - 120" + RESET);
                System.out.println(WHITE + "Davao - 150" + RESET);
                System.out.println(WHITE + "Panabo - 220" + RESET);
                System.out.println(WHITE + "Carmen - 250" + RESET);
                System.out.println(WHITE + "Tagum - 270" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine(); // Tagum
                selectDestination = DIGOS;

                if(destination.equalsIgnoreCase("Toril")) {

                    System.out.println("Price : 120");
                    RegularPrice = 120;

                } else if(destination.equalsIgnoreCase("Davao")) {

                    System.out.println("Price : 150");
                    RegularPrice = 150;

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    System.out.println("Price : 220");
                    RegularPrice = 220;

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    System.out.println("Price : 250");
                    RegularPrice = 250;

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    System.out.println("Price : 270");
                    RegularPrice = 270;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "2" -> { // Toril City
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Digos - 120" + RESET);
                System.out.println(WHITE + "Davao - 30" + RESET);
                System.out.println(WHITE + "Panabo - 100" + RESET);
                System.out.println(WHITE + "Carmen - 130" + RESET);
                System.out.println(WHITE + "Tagum - 180" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = TORIL;

                if(destination.equalsIgnoreCase("Digos")) {

                    System.out.println("Price : 120");
                    RegularPrice = 120;

                } else if(destination.equalsIgnoreCase("Davao")) {

                    System.out.println("Price : 30");
                    RegularPrice = 30;

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    System.out.println("Price : 100");
                    RegularPrice = 100;

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    System.out.println("Price : 130");
                    RegularPrice = 130;

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    System.out.println("Price : 180");
                    RegularPrice = 180;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "3" -> { // Davao City
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Digos - 150" + RESET);
                System.out.println(WHITE + "Toril - 30" + RESET);
                System.out.println(WHITE + "Panabo - 80" + RESET);
                System.out.println(WHITE + "Carmen - 100" + RESET);
                System.out.println(WHITE + "Tagum - 120" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine(); // Panabo destination
                selectDestination = DAVAO;

                if(destination.equalsIgnoreCase("Digos")) {

                    System.out.println("Price : 150");
                    RegularPrice = 150;

                } else if(destination.equalsIgnoreCase("Toril")) {

                    System.out.println("Price : 30");
                    RegularPrice = 30;

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    System.out.println("Price : 80");
                    RegularPrice = 80;

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    System.out.println("Price : 100");
                    RegularPrice = 100;

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    System.out.println("Price : 120");
                    RegularPrice = 120;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "4" -> { // Panabo City
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Digos - 170" + RESET);
                System.out.println(WHITE + "Toril - 110" + RESET);
                System.out.println(WHITE + "Davao - 70" + RESET);
                System.out.println(WHITE + "Carmen - 20" + RESET);
                System.out.println(WHITE + "Tagum - 50" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                selectDestination = PANABO;
                if(destination.equalsIgnoreCase("Digos")) {

                    System.out.println("Price : 170");
                    RegularPrice = 170;

                } else if(destination.equalsIgnoreCase("Toril")) {

                    System.out.println("Price : 110");
                    RegularPrice = 110;

                } else if(destination.equalsIgnoreCase("Davao")) {

                    System.out.println("Price : 70");
                    RegularPrice = 70;

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    System.out.println("Price : 20");
                    RegularPrice = 20;

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    System.out.println("Price : 50");
                    RegularPrice = 50;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "5" -> { // Carmen Municipality
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Digos - 200" + RESET);
                System.out.println(WHITE + "Toril - 120" + RESET);
                System.out.println(WHITE + "Davao - 90" + RESET);
                System.out.println(WHITE + "Panabo - 20" + RESET);
                System.out.println(WHITE + "Tagum - 30" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = CARMEN;

                if(destination.equalsIgnoreCase("Digos")) {

                    System.out.println("Price : 200");
                    RegularPrice = 200;

                } else if(destination.equalsIgnoreCase("Toril")) {

                    System.out.println("Price : 120");
                    RegularPrice = 120;

                } else if(destination.equalsIgnoreCase("Davao")) {

                    System.out.println("Price : 90");
                    RegularPrice = 90;

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    System.out.println("Price : 20");
                    RegularPrice = 20;

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    System.out.println("Price : 30");
                    RegularPrice = 30;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "6" -> { // Tagum City
                System.out.println("--------------------");
                System.out.println(BRIGHT_YELLOW + "Rates:" + RESET);
                System.out.println(WHITE + "Digos - 230" + RESET);
                System.out.println(WHITE + "Toril - 150" + RESET);
                System.out.println(WHITE + "Davao - 120" + RESET);
                System.out.println(WHITE + "Panabo - 50" + RESET);
                System.out.println(WHITE + "Carmen - 30" + RESET);
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = TAGUM;

                if(destination.equalsIgnoreCase("Digos")) {

                    System.out.println("Price : 230");
                    RegularPrice = 230;

                } else if(destination.equalsIgnoreCase("Toril")) {

                    System.out.println("Price : 150");
                    RegularPrice = 150;

                } else if(destination.equalsIgnoreCase("Davao")) {

                    System.out.println("Price : 120");
                    RegularPrice = 120;

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    System.out.println("Price : 50");
                    RegularPrice = 50;

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    System.out.println("Price : 30");
                    RegularPrice = 30;

                } else {
                    System.out.println("Not a valid option.");
                }
            }
        }

//        int ticketNumber, String ticketType, String destination, int finalPrice, int RegularPrice, String from
        selectedTicket = regular;
        selectedDestination = destination; /* "Tagum" */
        finalPrice = RegularPrice;
        fromDestination = selectDestination; // destination entered by user "3" = "DAVAO"
        printOrderSummary(selectedTicket /* "REGULAR" */, selectedDestination, finalPrice, RegularPrice, fromDestination);

    }

    // vipTicket method for Vip option of the ticket, with additional 50 peso.
    // magcantara will explain this part
    static void vipTicket() {

        System.out.println(GREEN + "\n========================================" + RESET);
        System.out.printf(BRIGHT_YELLOW + "Ticket name: " + GREEN + "%S%n" + RESET, regular);
        System.out.println(WHITE + "Regular fare per bus terminal distance" + RESET);
        System.out.println(CYAN + "Davao region bus route." + RESET);
        System.out.println(PURPLE + "1"+ RESET + BRIGHT_MAGENTA + " - Digos City");
        System.out.println(PURPLE + "2"+ RESET + BRIGHT_MAGENTA + " - Toril City" + RESET );
        System.out.println(PURPLE + "3"+ RESET + BRIGHT_MAGENTA + " - Davao City" + RESET);
        System.out.println(PURPLE + "4"+ RESET + BRIGHT_MAGENTA + " - Panabo City" + RESET);
        System.out.println(PURPLE + "5"+ RESET + BRIGHT_MAGENTA + " - Carmen Municipality" + RESET);
        System.out.println(PURPLE + "6"+ RESET + BRIGHT_MAGENTA + " - Tagum City" + RESET);
        System.out.println(PURPLE + "0"+ RESET + BRIGHT_MAGENTA + " - Return" + RESET);
        System.out.println(GREEN + "========================================" + RESET);
        System.out.print(WHITE + "From: " + RESET);
        inputFromDestination = userInput.nextInt();
        userInput.nextLine(); // To stop or avoid the nextInt skipping the next line of String input.

        /*
            Checks the input of the user if they want to return or not.
            And if the input is invalid it returns to the menu.
        */
        if(inputFromDestination == 0) {
            System.out.println(RED + "Returning..." + RESET);
            return;
        } else if(inputFromDestination > 6) {
            System.out.println(RED + "Invalid input!! Returning..." + RESET);
            return;
        }
        selectDestination = Integer.toString(inputFromDestination);

        switch (selectDestination) {
            case "1" -> { // Digos City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Toril - 120");
                System.out.println("Davao - 150");
                System.out.println("Panabo - 220");
                System.out.println("Carmen - 250");
                System.out.println("Tagum - 270");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = DAVAO;

                if(destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice + VipPrice; // 120 + 50 170. totalPrice = 170
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 150;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);


                } else if(destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 220;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 250;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 270;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "2" -> { // Toril City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 120");
                System.out.println("Davao - 30");
                System.out.println("Panabo - 100");
                System.out.println("Carmen - 130");
                System.out.println("Tagum - 180");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = TORIL;

                if(destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Panabo")) {


                    RegularPrice = 100;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Carmen")) {


                    RegularPrice = 130;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Tagum")) {


                    RegularPrice = 180;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "3" -> { // Davao City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 150");
                System.out.println("Toril - 30");
                System.out.println("Panabo - 80");
                System.out.println("Carmen - 100");
                System.out.println("Tagum - 120");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = DAVAO;

                if(destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 150;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 80;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Carmen")) {


                    RegularPrice = 100;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Tagum")) {


                    RegularPrice = 120;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "4" -> { // Panabo City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 170");
                System.out.println("Toril - 110");
                System.out.println("Davao - 70");
                System.out.println("Carmen - 20");
                System.out.println("Tagum - 50");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = PANABO;

                if(destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 170;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 110;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 70;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 20;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 50;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "5" -> { // Carmen Municipality
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 200");
                System.out.println("Toril - 120");
                System.out.println("Davao - 90");
                System.out.println("Panabo - 20");
                System.out.println("Tagum - 30");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = CARMEN;

                if(destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 200;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Toril")) {


                    RegularPrice = 120;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 90;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 20;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "6" -> { // Tagum City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 230");
                System.out.println("Toril - 150");
                System.out.println("Davao - 120");
                System.out.println("Panabo - 50");
                System.out.println("Carmen - 30");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();
                selectDestination = TAGUM;

                if(destination.equalsIgnoreCase("Digos")) {


                    RegularPrice = 230;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Toril")) {


                    RegularPrice = 150;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Davao")) {


                    RegularPrice = 120;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 50;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if(destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice + VipPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
        }

        selectedTicket = vip;
        selectedDestination = destination;
        finalPrice = totalPrice; // the value of total price will become the value of final price.
        fromDestination = selectDestination;
        printOrderSummary(selectedTicket, selectedDestination, finalPrice, RegularPrice, fromDestination);
    }

    // studentTicket method for Students option of the ticket, with 20 peso discount.
    // mustaon will explain this
    static void studentTicket() {

        System.out.println(GREEN + "\n========================================" + RESET);
        System.out.printf(BRIGHT_YELLOW + "Ticket name: " + GREEN + "%S%n" + RESET, regular);
        System.out.println(WHITE + "Regular fare per bus terminal distance" + RESET);
        System.out.println(CYAN + "Davao region bus route." + RESET);
        System.out.println(PURPLE + "1"+ RESET + BRIGHT_MAGENTA + " - Digos City");
        System.out.println(PURPLE + "2"+ RESET + BRIGHT_MAGENTA + " - Toril City" + RESET );
        System.out.println(PURPLE + "3"+ RESET + BRIGHT_MAGENTA + " - Davao City" + RESET);
        System.out.println(PURPLE + "4"+ RESET + BRIGHT_MAGENTA + " - Panabo City" + RESET);
        System.out.println(PURPLE + "5"+ RESET + BRIGHT_MAGENTA + " - Carmen Municipality" + RESET);
        System.out.println(PURPLE + "6"+ RESET + BRIGHT_MAGENTA + " - Tagum City" + RESET);
        System.out.println(PURPLE + "0"+ RESET + BRIGHT_MAGENTA + " - Return" + RESET);
        System.out.println(GREEN + "========================================" + RESET);
        System.out.print(WHITE + "From: " + RESET);
        inputFromDestination = userInput.nextInt();
        userInput.nextLine(); // To stop or avoid the nextInt skipping the next line of String input.

        /*
            Checks the input of the user if they want to return or not.
            And if the input is invalid it returns to the menu.
        */
        if(inputFromDestination == 0) {
            System.out.println(RED + "Returning..." + RESET);
            return;
        } else if(inputFromDestination > 6) {
            System.out.println(RED + "Invalid input!! Returning..." + RESET);
            return;
        }
        selectDestination = Integer.toString(inputFromDestination);
        switch (selectDestination) {
            case "1" -> { // Digos City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Toril - 120");
                System.out.println("Davao - 150");
                System.out.println("Panabo - 220");
                System.out.println("Carmen - 250");
                System.out.println("Tagum - 270");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice - StudentPrice; // 120 - 20 = 100
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 150;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);


                } else if (destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 220;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 250;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 270;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "2" -> { // Toril City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 120");
                System.out.println("Davao - 30");
                System.out.println("Panabo - 100");
                System.out.println("Carmen - 130");
                System.out.println("Tagum - 180");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Panabo")) {


                    RegularPrice = 100;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Carmen")) {


                    RegularPrice = 130;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Tagum")) {


                    RegularPrice = 180;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "3" -> { // Davao City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 150");
                System.out.println("Toril - 30");
                System.out.println("Panabo - 80");
                System.out.println("Carmen - 100");
                System.out.println("Tagum - 120");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 150;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 80;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Carmen")) {


                    RegularPrice = 100;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Tagum")) {


                    RegularPrice = 120;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "4" -> { // Panabo City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 170");
                System.out.println("Toril - 110");
                System.out.println("Davao - 70");
                System.out.println("Carmen - 20");
                System.out.println("Tagum - 50");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 170;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 110;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 70;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 20;
                    totalPrice = RegularPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 50;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "5" -> { // Carmen Municipality
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 200");
                System.out.println("Toril - 120");
                System.out.println("Davao - 90");
                System.out.println("Panabo - 20");
                System.out.println("Tagum - 30");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                String destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 200;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 90;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 20;
                    totalPrice = RegularPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Tagum")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
            case "6" -> { // Tagum City
                System.out.println("--------------------");
                System.out.println("Rates:");
                System.out.println("Digos - 230");
                System.out.println("Toril - 150");
                System.out.println("Davao - 120");
                System.out.println("Panabo - 50");
                System.out.println("Carmen - 30");
                System.out.println("--------------------");
                System.out.print("Select Destination: ");
                destination = userInput.nextLine();

                if (destination.equalsIgnoreCase("Digos")) {

                    RegularPrice = 230;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Toril")) {

                    RegularPrice = 150;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Davao")) {

                    RegularPrice = 120;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Panabo")) {

                    RegularPrice = 50;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else if (destination.equalsIgnoreCase("Carmen")) {

                    RegularPrice = 30;
                    totalPrice = RegularPrice - StudentPrice;
                    System.out.printf("Price : %d%n", totalPrice);

                } else {
                    System.out.println("Not a valid option.");
                }
            }
        }

        selectedTicket = student;
        selectedDestination = destination;
        finalPrice = totalPrice; // the value of totalprice will become the value of finalprice.
        selectDestination = fromDestination;
        printOrderSummary(selectedTicket, selectedDestination, finalPrice, RegularPrice, fromDestination);

    }

    //  Main method.
    public static void main(String[] args) {

        int option;
        do {
            /*
                Repeating menu of ticketing system.
            */
            System.out.println(PURPLE + "\n******************* " + BRIGHT_YELLOW + "BUS TICKETING SYSTEM" + PURPLE + " **********************" + RESET);
            System.out.println(GREEN + ">> " + WHITE + "WELCOME USER PLEASE SELECT A TICKET TYPE" + RESET);
            System.out.println(CYAN + " #1 - " + WHITE + "Regular Ticket. " + TEXT_DIM + "(Regular PRICING)" + RESET);
            System.out.println(CYAN + " #2 - " + WHITE + "VIP Ticket. " + TEXT_DIM + "(Additional PRICING)" + RESET);
            System.out.println(CYAN + " #3 - " + WHITE + "Student Ticket. " + TEXT_DIM + "(Student PRICING)" + RESET);
            System.out.println(RED + " #4 - " + WHITE + "Exit." + RESET);
            System.out.println(PURPLE + "***************************************************************" + RESET);
            System.out.print(BLUE + "\nPlease Select (1, 2, 3, 4) : " + RESET);
            option = userInput.nextInt();
            userInput.nextLine();

            /*
                checks if user wants to exit.
                And break the loop.
            */
            if(option == 4) {
                System.out.println(RED + "Program Ended. " + YELLOW + "Have a good day!" + RESET);
                break;
            }

            /*
                Checks if the user inputted invalid that exceeded 4 and below 0.
                Displays "Invalid Input!" and proceeds to repeat the menu.
            */
            if(option > 4 || option <= 0) {
                System.out.println(RED + "Invalid Input!" + RESET);
            }

            /*
                Call or display the specific menu selected by the user.
            */
            switch(option) {
                case 1 -> regularTicket();
                case 2 -> vipTicket();
                case 3 -> studentTicket();
            }
        } while(true);
    }
}