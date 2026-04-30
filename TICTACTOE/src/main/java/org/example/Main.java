package org.example;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

                // Create board (minimal for UC3)
                char[][] board = {
                        {'-', '-', '-'},
                        {'-', '-', '-'},
                        {'-', '-', '-'}
                };

                char currentPlayerSymbol = 'X';

                // UC3: User Input
                Scanner sc = new Scanner(System.in);

                System.out.print("Enter position (1-9): ");
                int position = sc.nextInt();

                // Convert to row & column
                int row = (position - 1) / 3;
                int col = (position - 1) % 3;

                // Place symbol
                board[row][col] = currentPlayerSymbol;

                // Print updated board
                System.out.println("Updated Board:");
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                System.out.print(board[i][j] + " ");
                        }
                        System.out.println();
                }
        }
}