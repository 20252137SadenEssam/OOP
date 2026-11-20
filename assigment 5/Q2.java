import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char[][] board = new char[3][3];
        System.out.print("Enter 9 cells (X or O): ");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = in.next().charAt(0);
            }
        }
        int x = 0;
        int o = 0;
        boolean fullRow = false;
        for (int i = 0; i < 3; i++) {
            int rowX = 0;
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) {
                    System.out.print(" ");
                }
                if (board[i][j] == 'X') {
                    x++;
                    rowX++;
                } else {
                    o++;
                }
            }
            System.out.println();
            if (rowX == 3) {
                fullRow = true;
            }
        }
        System.out.println("X count: " + x);
        System.out.println("O count: " + o);
        if (fullRow) {
            System.out.println("X has a full row");
        } else {
            System.out.println("No full X row");
        }
    }
}