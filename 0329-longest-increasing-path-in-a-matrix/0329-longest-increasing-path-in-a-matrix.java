class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix[0].length;
        int n = matrix.length;
        int[][] dp = new int[n][m];
        int i,j;
        int best = 1;
        for(i = 0; i<n; i++){
            for(j = 0; j<m; j++)
        best = Math.max(best, solve(matrix, dp, i,j));
        }
        return best;
    }
    public int solve(int[][] matrix, int[][]dp, int i, int j){
        int m = matrix[0].length;
        int n = matrix.length;
        if(i == n || j == m || i == -1 || j == -1)
        return 0;
        if(dp[i][j]!=0)
        return dp[i][j];
        int max = 1;
        if(i < n-1 &&matrix[i+1][j] > matrix[i][j]){
            max = Math.max(max, 1+ solve(matrix, dp, i+1, j));
        }
        if( i> 0 && matrix[i-1][j] > matrix[i][j]){
            max = Math.max(max, 1+ solve(matrix, dp, i-1, j));
        }
        if(j<m-1 && matrix[i][j+1] > matrix[i][j]){
            max = Math.max(max, 1+ solve(matrix, dp, i, j+1));
        }
        if(j>0 && matrix[i][j-1] > matrix[i][j]){
            max = Math.max(max, 1+ solve(matrix, dp, i, j-1));
        }
        return dp[i][j] = max;
    }
}
