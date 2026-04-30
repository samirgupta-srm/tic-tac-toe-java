package org.example;

import java.util.Random;

public class Main {

        // Method to place move
        public static void placeMove(char[][] board, int row, int col, char symbol) {
                board[row][col] = symbol;
        }

        public static void main(String[] args) {

                char[][] board = {
                        {'-', '-', '-'},
                        {'-', '-', '-'},
                        {'-', '-', '-'}
                };

                char computerSymbol = 'O';
                Random rand = new Random();

                int position, row, col;

                // UC7: Loop until valid move found
                while (true) {
                        position = rand.nextInt(9) + 1; // 1 to 9

                        row = (position - 1) / 3;
                        col = (position - 1) % 3;

                        if (board[row][col] == '-') {
                                break; // valid move
                        }
                }

                // Place move
                placeMove(board, row, col, computerSymbol);

                System.out.println("Computer chose position: " + position);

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