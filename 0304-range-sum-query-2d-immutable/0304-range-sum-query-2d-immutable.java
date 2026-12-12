class NumMatrix {
    int[][] arr;

    public NumMatrix(int[][] matrix) {
        int r = matrix.length;
        int c = matrix[0].length;

        arr = new int[r + 1][c + 1];

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                arr[i][j] = matrix[i-1][j-1]
                        + arr[i-1][j]
                        + arr[i][j-1]
                        - arr[i-1][j-1];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return arr[row2+1][col2+1]
                - arr[row1][col2+1]
                - arr[row2+1][col1]
                + arr[row1][col1];
    }
}