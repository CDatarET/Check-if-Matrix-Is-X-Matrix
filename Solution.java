class Solution {
    public boolean checkXMatrix(int[][] grid) {
        int r = grid.length - 1;
        double n = r + 1;
        for(int i = 0; i < Math.ceil(n / 2); i++){
            for(int j = 0; j < n; j++){
                if(i == j || j == r){
                    if(grid[i][j] == 0 || grid[r][j] == 0){
                        return false;
                    }
                }
                else{
                    if(grid[i][j] != 0 || grid[r][j] != 0){
                        return false;
                    }
                }
            }

            r--;
        }

        return true;
    }
}
