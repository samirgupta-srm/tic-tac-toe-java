package org.example;

import java.util.Scanner;

public class Main {
        public static void main(String[] args) {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter slot number (1-9): ");
                int position = sc.nextInt();

                // UC4: Convert to row & column
                int row = (position - 1) / 3;
                int col = (position - 1) % 3;

                System.out.println("Row: " + row);
                System.out.println("Column: " + col);
        }
}