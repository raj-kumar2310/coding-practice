class NumMatrix {
    int[][] arr;

    public NumMatrix(int[][] matrix) {
        arr = matrix;
        int n = arr.length, m = arr[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int t = (i > 0) ? arr[i - 1][j] : 0;
                int l = (j > 0) ? arr[i][j - 1] : 0;
                int d = (i > 0 && j > 0) ? arr[i - 1][j - 1] : 0;

                arr[i][j] = arr[i][j] + t + l - d;
            }
        }

        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < m; j++) {

        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }

    }

    public int sumRegion(int row1, int col1, int row2, int col2) {

        int t = (row1 > 0) ? arr[row1-1][col2] : 0;
        int l = (col1 > 0) ? arr[row2][col1-1] : 0;
        int d = (row1 > 0 && col1 > 0) ? arr[row1 - 1][col1 - 1] : 0;

        int ans=arr[row2][col2]-t-l+d;

        return ans;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */