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

        Random random = new Random();

        char player_input;
        char computer_input;

        if (random.nextBoolean()) {
            player_input = 'X';
            computer_input = 'O';
        } else {
            player_input = 'O';
            computer_input = 'X';
        }

        System.out.println("You are: " + player_input);
        System.out.println("Computer is: " + computer_input);

        while (moves < 9) {

            System.out.println("choose a position from 1-9: ");
            int position = input.nextInt();

            int row = (position - 1) / 3;
            int col = (position - 1) % 3;

            if (position >= 1 && position <= 9 && game[row][col] != 'X' && game[row][col] != 'O') {
                game[row][col] = player_input;
                moves++;


                if (checkWinner(game, player_input)) {
                    System.out.println("You won!");
                    break;
                }

                if (moves == 9) {
                    break;
                }

                int computer_position;

                do {
                    computer_position = random.nextInt(9) + 1;

                } while (game[(computer_position - 1) / 3][(computer_position - 1) % 3] == 'X' ||
                        game[(computer_position - 1) / 3][(computer_position - 1) % 3] == 'O');

                int computer_row = (computer_position - 1) / 3;
                int computer_col = (computer_position - 1) % 3;

                game[computer_row][computer_col] = computer_input;

                moves++;

                System.out.println("Computer chose: " + computer_position);

                if (checkWinner(game, player_input)) {
                    System.out.println("You won!");
                    break;
                }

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

    public static boolean checkWinner(char[][] game, char symbol) {

        for (int i = 0; i < 3; i++) {
            if (game[i][0] == symbol &&
                    game[i][1] == symbol &&
                    game[i][2] == symbol) {

                return true;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (game[0][i] == symbol &&
                    game[1][i] == symbol &&
                    game[2][i] == symbol) {

                return true;
            }
        }

        if (game[0][0] == symbol &&
                game[1][1] == symbol &&
                game[2][2] == symbol) {

            return true;
        }

        if (game[0][2] == symbol &&
                game[1][1] == symbol &&
                game[2][0] == symbol) {

            return true;
        }

        return false;
    }
}