class Solution {
    public int maximumWealth(int[][] accounts) {
        int wealth = 0;
        int maxWealth = Integer.MIN_VALUE;
        for(int i=0;i<accounts.length;i++){
            for(int j=0;j<accounts[0].length;j++){
                wealth += accounts[i][j];
            }
            maxWealth = Math.max(wealth,maxWealth);
            wealth = 0;
        }

            return maxWealth;
    }
}