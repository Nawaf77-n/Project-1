import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("############\n" +
                "Welcome to our game!\n" +
                "#-------------------#");

        System.out.println(" 1  |  2  | 3");  // three spaces
        System.out.println("----|-----|----");
        System.out.println(" 4  |  5  | 6");
        System.out.println("----|-----|----");
        System.out.println(" 7  |  8  | 9");

        int[][] game = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    }

}