class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for(int i=0;i<nums.length;i++){
            xor  ^= nums[i]; 
        }
        int rightmost = (xor & (xor -1)) ^ xor;
        int bucket1 = 0, bucket2 = 0;
        for(int i=0;i<nums.length;i++){
            if((nums[i] & rightmost)!= 0){
                bucket1 ^= nums[i];
            }else{
                bucket2 ^= nums[i];
            }
        }
        return new int[]{bucket1,bucket2};
    }
}