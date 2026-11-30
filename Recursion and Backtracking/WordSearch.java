
import java.util.*;

public class WordSearch {

    static int n = 4, m = 4;

    static int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

    static boolean[][] visited = new boolean[n][m];

    static ArrayList<String> paths = new ArrayList<>();

    static void search(char[][] grid, String word,
                       int row, int col, int index,
                       String path) {

        if (index == word.length()) {
            paths.add(path);
            return;
        }

        if (row < 0 || col < 0 || row >= n || col >= m)
            return;

        if (visited[row][col] || grid[row][col] != word.charAt(index))
            return;

        visited[row][col] = true;

        path = path + "(" + row + "," + col + ") ";

        for (int i = 0; i < 8; i++) {

            int nr = row + dr[i];
            int nc = col + dc[i];

            search(grid, word, nr, nc, index + 1, path);
        }

        visited[row][col] = false;
    }

    public static void main(String[] args) {

        char[][] grid = {
            {'C', 'A', 'T', 'S'},
            {'O', 'R', 'E', 'A'},
            {'D', 'E', 'A', 'M'},
            {'E', 'L', 'L', 'S'}
        };

        String word = "DREAM";

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                search(grid, word, i, j, 0, "");
            }
        }

        if (paths.size() > 0) {
            System.out.println("Word Found!");

            for (String p : paths) {
                System.out.println(p);
            }
        } else {
            System.out.println("Word Not Found!");
        }
    }
}