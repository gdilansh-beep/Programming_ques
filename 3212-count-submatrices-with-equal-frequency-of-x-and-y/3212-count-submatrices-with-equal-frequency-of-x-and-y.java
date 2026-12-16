
class Solution {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[] x = new int[n];
        int[] y = new int[n];

        int ans = 0;

        for (int i = 0; i < m; i++) {
            int cx = 0;
            int cy = 0;

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 'X') {
                    cx++;
                } else if (grid[i][j] == 'Y') {
                    cy++;
                }

                x[j] += cx;
                y[j] += cy;

                if (x[j] == y[j] && x[j] > 0) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
