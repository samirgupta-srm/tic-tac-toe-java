package org.example;

import java.util.Scanner;

public class Main {

        // Method to print board
        public static void printBoard(char[][] board) {
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                System.out.print(board[i][j] + " ");
                        }
                        System.out.println();
                }
        }

        public static void main(String[] args) {

                char[][] board = {
                        {'-', '-', '-'},
                        {'-', '-', '-'},
                        {'-', '-', '-'}
                };

                Scanner sc = new Scanner(System.in);

                char currentPlayer = 'X';
                boolean gameRunning = true;
                int moves = 0;

                // UC8: Game loop
                while (gameRunning) {

                        printBoard(board);

                        System.out.print("Player " + currentPlayer + ", enter position (1-9): ");
                        int pos = sc.nextInt();

                        // Convert
                        int row = (pos - 1) / 3;
                        int col = (pos - 1) % 3;

                        // Simple validation
                        if (pos < 1 || pos > 9 || board[row][col] != '-') {
                                System.out.println("Invalid move, try again!");
                                continue;
                        }

                        // Place move
                        board[row][col] = currentPlayer;
                        moves++;

                        // --- Stop Conditions (basic for UC8) ---
                        if (moves == 9) {
                                System.out.println("Game Draw!");
                                gameRunning = false;
                        }

                        // Switch player
                        if (currentPlayer == 'X') {
                                currentPlayer = 'O';
                        } else {
                                currentPlayer = 'X';
                        }
                }

                printBoard(board);
                System.out.println("Game Over");
        }
}