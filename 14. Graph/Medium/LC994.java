import java.util.LinkedList;
import java.util.Queue;

public class LC994 {
    public int orangesRotting(int[][] grid) {
        int time = 0;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        int r = grid.length;
        int c = grid[0].length;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[] { i, j, 0 });
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.remove();
            int cr = curr[0];
            int cc = curr[1];
            int ct = curr[2];

            if (cr - 1 >= 0 && grid[cr - 1][cc] == 1) {
                q.add(new int[] { cr - 1, cc, ct + 1 });
                time = Math.max(time, ct + 1);
                grid[cr - 1][cc] = 2;
                fresh--;
            }

            if (cc + 1 < c && grid[cr][cc + 1] == 1) {
                q.add(new int[] { cr, cc + 1, ct + 1 });
                time = Math.max(time, ct + 1);
                grid[cr][cc + 1] = 2;
                fresh--;
            }

            if (cr + 1 < r && grid[cr + 1][cc] == 1) {
                q.add(new int[] { cr + 1, cc, ct + 1 });
                time = Math.max(time, ct + 1);
                grid[cr + 1][cc] = 2;
                fresh--;
            }

            if (cc - 1 >= 0 && grid[cr][cc - 1] == 1) {
                q.add(new int[] { cr, cc - 1, ct + 1 });
                time = Math.max(time, ct + 1);
                grid[cr][cc - 1] = 2;
                fresh--;
            }
        }

        return fresh == 0 ? time : -1;
    }
}