package com.rontoration.ui;

import java.util.Scanner;

public class ConsoleHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static void homeScreenMenu(){
        String headerTitle = "Mos Eisley Ronto & Ration";
        System.out.printf("""
                
                %s
                1) View Full Menu
                2) New Order
                0) Exit Terminal
                %s
                """,header(headerTitle), footer(headerTitle));
    }

    public static void fullMenu(){
        String headerTitle = " Full Menu";
        System.out.printf("""
                
                %s
                WIP
                %S
                """, header(headerTitle), footer(headerTitle));
    }

    public static void newOrderMenu(){
        String headerTitle = "New Order Menu";
        System.out.printf("""
                
                %s
                WIP
                %S
                """, header(headerTitle), footer(headerTitle));
    }


    private static String header(String headerTitle){
        int headerLength = headerTitle.length();
        String formate = "-".repeat(10);

        return formate + headerTitle + formate;
    }


    private static String footer(String headerTitle) {
        int headerLength = headerTitle.length();
        String footerFiller = "-".repeat(headerLength);
        String formate = "-".repeat(10);
        return formate + footerFiller + formate;
    }

    public static String getValidUserInput(String promptMessage, String regex, String errorMessage) {
        while (true) {
            System.out.println(promptMessage);

            String userInput = scanner.nextLine().trim();

            if (userInput.isEmpty()) {
                System.err.println("Error: Input can not be empty.");
                continue;
            }

            if  (!userInput.matches(regex)) {
                System.err.println(errorMessage);
                continue;
            }

            return userInput;
        }
    }
}
