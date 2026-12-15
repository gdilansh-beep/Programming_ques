
class Solution {
    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        int[] arr = new int[n];
        int count = 0;

        for (int i = 0; i < m; i++) {
            int sum = 0;

            for (int j = 0; j < n; j++) {
                arr[j] += grid[i][j];
                sum += arr[j];

                if (sum <= k) {
                    count++;
                }
            }
        }

        return count;
    }
}
