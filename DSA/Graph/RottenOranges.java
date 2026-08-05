import java.util.ArrayList;
import java.util.List;

class RottenOranges {
    static int[][] moves = {
            { -1, 0 }, { 1,0 }, { 0, -1 }, { 0, 1 }
    };

    public static int orangesRotting(int[][] grid) {
        List<int[]> pos = new ArrayList<>();
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    vis[i][j] = true;
                    pos.add(new int[] { i, j });
                }
            }
        }
        int min = bfs(pos, grid, vis);

        return min>0 ? min-1 : min;
    }

    private static int bfs(List<int[]> pos, int[][] grid, boolean[][] vis) {
        if (pos.isEmpty() && noFreshOrange(grid)) {
            return 0;
        } else if (pos.isEmpty())
            return -1;

        List<int[]> newPos = new ArrayList<>();
        for (int[] curr : pos) {
            for (int[] move : moves) {
                int x = curr[0] + move[0];
                int y = curr[1] + move[1];
                if (isValid(x, y, grid) && !vis[x][y] && grid[x][y] == 1) {
                    vis[x][y] = true;
                    grid[x][y]=2;
                    newPos.add(new int[] { x, y });
                }
            }
        }

        int ans = bfs(newPos, grid, vis);
        if (ans == -1)
            return ans;
        return ans + 1;

    }

    private static boolean isValid(int x, int y, int[][] grid) {
        if (x >= 0 && y >= 0 && x < grid.length && y < grid[0].length) {
            return true;
        }
        return false;
    }

    private static boolean noFreshOrange(int[][] grid) {
        for (int[] xx : grid) {
            for (int x : xx) {
                if (x == 1)
                    return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(
            orangesRotting(new int[][]{
                {2,1,1},{1,1,0},{0,1,1}
            })
        );
    }
}