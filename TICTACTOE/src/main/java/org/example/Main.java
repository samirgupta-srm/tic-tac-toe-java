package org.example;

public class Main {

        // Reusable method
        public static void placeMove(char[][] board, int row, int col, char symbol) {
                board[row][col] = symbol;
        }

        public static void main(String[] args) {

                // Board
                char[][] board = {
                        {'-', '-', '-'},
                        {'-', '-', '-'},
                        {'-', '-', '-'}
                };

                int row = 1;   // example
                int col = 1;   // example
                char currentPlayerSymbol = 'X';

                // UC6: Place move
                placeMove(board, row, col, currentPlayerSymbol);

                // Print board
                System.out.println("Updated Board:");
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                System.out.print(board[i][j] + " ");
                        }
                        System.out.println();
                }
        }
}