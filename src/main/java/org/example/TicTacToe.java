package org.example;

import java.util.Random;

public class TicTacToe {

    static String player = "User";
    static String computer = "Computer";

    static char playerSymbol;
    static char computerSymbol;
    static String currentPlayer;

    public static void main(String[] args) {

        tossToDecideFirstPlayer();

        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }
    public static void tossToDecideFirstPlayer() {
        Random random = new Random();

        int toss = random.nextInt(2);

        if (toss == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = player;

            System.out.println("User won the toss!");
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = computer;

            System.out.println("Computer won the toss!");
        }
    }
}