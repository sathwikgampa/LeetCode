class Solution {
    public int singleNumber(int[] nums) {
        // intial brute force acc to me is , get a map , iterate it and we could get frequency for it 
        // second approach is 
        int ans = 0;
        for(int bitIndex=0;bitIndex<32;bitIndex++){
            int count = 0;
            for(int i=0;i<nums.length;i++){
                if((nums[i] & (1<<bitIndex)) != 0){
                    count++;
                }
            }
            if(count % 3 == 1 ){
                ans = ans | (1<<bitIndex);
            }
        }
        return ans; //  as we can see here , the TC can be O(32 * N)
    }
}