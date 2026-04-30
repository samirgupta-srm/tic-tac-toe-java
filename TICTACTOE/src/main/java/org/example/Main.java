package org.example;

public class Main {

        // Method to check draw
        public static boolean isDraw(char[][] board) {

                // Traverse board
                for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                                if (board[i][j] == '-') {
                                        return false; // empty cell found → not draw
                                }
                        }
                }

                return true; // no empty cells → draw
        }

        public static void main(String[] args) {

                // Example full board
                char[][] board = {
                        {'X', 'O', 'X'},
                        {'X', 'O', 'O'},
                        {'O', 'X', 'X'}
                };

                if (isDraw(board)) {
                        System.out.println("Game is a Draw!");
                } else {
                        System.out.println("Game is not a Draw.");
                }
        }
}