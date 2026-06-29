//https://leetcode.com/problems/kth-smallest-instructions/description/?q=kth
// Todo : Bad code , need to optimize . Built on UniqPaths.java solution

package DSA.DP;

public class kthSmallestInst {
     public String kthSmallestPath(int[] d, int k) {
        int[][] dp = uniquePaths(d[0]+1, d[1]+1);

        return calPath(dp, k, 0, 0).toString();
    }

    private StringBuilder calPath(int[][] dp, int k, int i, int j) {
        if (i == dp.length - 1 && j == dp[0].length - 1)
            return new StringBuilder("");
        else if (i == dp.length - 1) {
            StringBuilder str = new StringBuilder("");
            while (j != dp[0].length - 1) {
                str.append("H");
                j++;
            }
            return str;
        } else if (j == dp[0].length - 1) {
            StringBuilder str = new StringBuilder("");
            while (i != dp.length - 1) {
                str.append("V");
                i++;
            }
            return str;
        }

        if (dp[i][j + 1] >= k) {
            return new StringBuilder("H").append(calPath(dp, k, i, j + 1));
        }
        return new StringBuilder("V").append(calPath(dp, k-dp[i][j+1], i + 1, j));

    }

    public int[][] uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        fill(dp, 0, 0);

        return dp;
    }

    private int fill(int[][] dp, int i, int j) {
        if (i == dp.length || j == dp[0].length)
            return 0;
        if (i == dp.length - 1 && j == dp[0].length - 1)
            return 1;

        if (dp[i][j] != 0)
            return dp[i][j];

        return dp[i][j] = fill(dp, i + 1, j) + fill(dp, i, j + 1);
    }
}
