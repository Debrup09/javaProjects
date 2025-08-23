package ConverterApp;

import java.util.Scanner;

public class ConverterApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("--- Unit Converter Suite ---\n" +
                    "1. Temperature Converter (C, F, K)\n" +
                    "2. Length Converter (m, ft, in)\n" +
                    "3. Weight Converter (kg, lbs)\n" +
                    "4. Currency Converter (USD, EUR, INR)\n" +
                    "5. Time Converter (s, min, hr)\n" +
                    "6. View Conversion History\n" +
                    "0. Exit\n" +
                    "Please enter your choice:");
            int choice = sc.nextInt();

            switch(choice) {
                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                default:
                    System.out.println("Choose a valid option!");
                    break;
            }
        }
    }
}
