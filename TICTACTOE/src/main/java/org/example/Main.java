package org.example;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

                // Sample board
                char[][] board = {
                        {'-', '-', '-'},
                        {'-', '-', '-'},
                        {'-', '-', '-'}
                };

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter position (1-9): ");
                int position = sc.nextInt();

                // Convert position → row & column
                int row = (position - 1) / 3;
                int col = (position - 1) % 3;

                // UC5: Validation
                if (position < 1 || position > 9) {
                        System.out.println("Invalid position! Enter 1 to 9.");
                }
                else if (board[row][col] != '-') {
                        System.out.println("Cell already occupied!");
                }
                else {
                        board[row][col] = 'X';
                        System.out.println("Move accepted!");
                }

                // Print board
                System.out.println("Board:");
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                System.out.print(board[i][j] + " ");
                        }
                        System.out.println();
                }
        }
}