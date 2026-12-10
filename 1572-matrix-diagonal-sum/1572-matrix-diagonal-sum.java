class Solution {
    public int diagonalSum(int[][] mat) {
        int sum = 0;
        for(int i=0;i<mat.length;i++){
            sum += mat[i][i]; // primary diagonal
            if(i != mat.length-i-1){ // cond because we dont the overlapping ele to count twice 
                sum += mat[i][mat.length-i-1]; // secondary diagonal
            }
        }
        return sum;
    }
}