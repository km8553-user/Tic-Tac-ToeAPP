package org.example;

public class TicTacToe {

    // Initialize board with empty spaces
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    // Method to validate user move
    public static boolean isValidMove(int row, int col) {

        // Check boundary (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Row and Column must be between 0 and 2.");
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            System.out.println("Cell already occupied! Choose another slot.");
            return false;
        }

        return true; // Move is valid
    }

    // Utility method to place a move (for testing)
    public static void makeMove(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
            System.out.println("Move placed successfully.");
        } else {
            System.out.println("Move rejected.");
        }
    }

    public static void main(String[] args) {

        // Test cases
        makeMove(1, 1, 'X'); // Valid
        makeMove(1, 1, 'O'); // Invalid (already occupied)
        makeMove(3, 0, 'X'); // Invalid (out of bounds)
    }
}