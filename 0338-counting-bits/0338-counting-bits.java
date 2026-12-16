class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];
        int val = 1;
        while(val <= n){
            ans[val] = ans[val>>1] + (val&1);
            val++;
        }
        return ans;
    }
}