package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner scannerTheater = new Scanner(System.in);

        System.out.print("Please enter your name: ");
        String fullName = scannerTheater.nextLine();

        int spacePosition = fullName.indexOf(" ");
        String lastName = fullName.substring(spacePosition + 1);
        String firstName = fullName.substring(0, spacePosition);

        System.out.print("What date will you be coming (MM/dd/yyyy): ");
        String userInput = scannerTheater.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");;
        LocalDate visitDate = LocalDate.parse(userInput, formatter);

        System.out.print("How many tickets would you like? ");
        Integer tickets = scannerTheater.nextInt();

        if (tickets > 1) {
            System.out.println(tickets + " tickets reserved for " + visitDate + " under " + lastName + ", " + firstName);
        } else {
            System.out.println(tickets + " ticket reserved for " + visitDate + " under " + lastName + ", " + firstName);
        }
    }
}
