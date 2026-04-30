import java.util.Random;

public class Main {
    public static void main(String[] args) {

        // UC2: Toss
        Random rand = new Random();
        int toss = rand.nextInt(2); // 0 or 1

        char player1Symbol;
        char player2Symbol;
        char currentPlayerSymbol;

        if (toss == 0) {
            System.out.println("Player 1 starts first");

            player1Symbol = 'X';
            player2Symbol = 'O';
            currentPlayerSymbol = player1Symbol;

        } else {
            System.out.println("Player 2 starts first");

            player2Symbol = 'X';
            player1Symbol = 'O';
            currentPlayerSymbol = player2Symbol;
        }

        System.out.println("Player 1 symbol: " + player1Symbol);
        System.out.println("Player 2 symbol: " + player2Symbol);
        System.out.println("Current player symbol: " + currentPlayerSymbol);
    }
}