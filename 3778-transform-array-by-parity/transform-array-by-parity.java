class Solution {
    public int[] transformArray(int[] nums) {
        int zeros = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]%2==0){
                zeros++;
                nums[i] = 0;
            }
            else nums[i] = 1;
        }

        for(int i=0; i<nums.length; i++){
            if(zeros != 0){
                nums[i] = 0;
                zeros--;
            }
            else nums[i] = 1;
        }

        return nums;
    }
}