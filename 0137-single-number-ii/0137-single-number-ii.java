class Solution {
    public int singleNumber(int[] nums) {
        // 2nd approach 
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i+=3){
            if(nums[i] != nums[i-1]){
                return nums[i-1];
            }
        }
        return nums[nums.length-1]; // TC can be , O(log N + N/3)
    }
}