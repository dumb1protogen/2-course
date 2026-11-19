
//I found it funny that something we neet during ОГЭ/ЕГЭ and then we deal with same but in unversity
public class PathFinder { //DnD better :D

    public record Result(long maxCoins, String path) {
    }
    public static Result solve(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        long[][] dp = new long[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 && j == 0) {
                    dp[i][j] = grid[i][j];
                } else if (i == 0) {
                    dp[i][j] = dp[i][j - 1] + grid[i][j];
                } else if (j == 0) {
                    dp[i][j] = dp[i - 1][j] + grid[i][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
                }
            }
        }
        
        StringBuilder sb = new StringBuilder();
        int i = n - 1;
        int j = m - 1;
        while (i > 0 || j > 0) {
            boolean fromUp;
            if (i == 0) {
                fromUp = false;
            } else if (j == 0) {
                fromUp = true;
            } else {
                fromUp = dp[i - 1][j] >= dp[i][j - 1];
            }

            if (fromUp) {
                sb.append('D');
                i--;
            } else {
                sb.append('R');
                j--;
            }
        }

        return new Result(dp[n - 1][m - 1], sb.reverse().toString());
    }
}