import java.util.Random;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        char[][] game = {
                {'1', '2', '3'},
                {'4', '5', '6'},
                {'7', '8', '9'}
        };

        System.out.println("############\n" +
                "Welcome to our game!\n" +
                "#-------------------#");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                System.out.print(" " + game[i][j] + " ");

                if (j < 2) {
                    System.out.print("|");
                }
            }

            System.out.println();

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        int moves = 0;

        while (moves < 9) {

            System.out.println("choose a position from 1-9: ");
            int position = input.nextInt();

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (position >= 1 && position <= 9 && game[row][col] != 'X') {
                game[row][col] = 'X';
                moves++;
            } else {
                System.out.println("invalid or occupied position. try again.");
            }

            System.out.println(" " + game[0][0] + " | " + game[0][1] + " | " + game[0][2]);
            System.out.println("---|---|---");
            System.out.println(" " + game[1][0] + " | " + game[1][1] + " | " + game[1][2]);
            System.out.println("---|---|---");
            System.out.println(" " + game[2][0] + " | " + game[2][1] + " | " + game[2][2]);
        }

    }
}