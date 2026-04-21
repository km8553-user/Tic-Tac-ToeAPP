package org.example;

import java.util.Scanner;

public class TicTacToe{

    public static int getUserMove() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");

        int slot = scanner.nextInt();

        return slot;
    }

    public static void main(String[] args) {

        int userChoice = getUserMove();

        System.out.println("You selected slot: " + userChoice);
    }
}