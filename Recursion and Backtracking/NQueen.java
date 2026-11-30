
import java.util.Scanner;

public class NQueen {

    static int n;
    static int[] board;
    static boolean[] column;
    static boolean[] diag1;
    static boolean[] diag2;

    static boolean solve(int row) {

        if (row == n) {
            return true;
        }

        for (int col = 0; col < n; col++) {

            int d1 = row - col + n - 1;
            int d2 = row + col;

            if (!column[col] && !diag1[d1] && !diag2[d2]) {

                board[row] = col;

                column[col] = true;
                diag1[d1] = true;
                diag2[d2] = true;

                if (solve(row + 1)) {
                    return true;
                }

                board[row] = -1;

                column[col] = false;
                diag1[d1] = false;
                diag2[d2] = false;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter board size: ");
        n = sc.nextInt();

        board = new int[n];

        column = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];

        for (int i = 0; i < n; i++) {
            board[i] = -1;
        }

        if (solve(0)) {

            System.out.println("Solution Found:");

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {

                    if (board[i] == j) {
                        System.out.print(" Q ");
                    } else {
                        System.out.print(" . ");
                    }
                }

                System.out.println();
            }

        } else {
            System.out.println("No Solution Exists");
        }

        sc.close();
    }
}
