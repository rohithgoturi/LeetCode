class Solution {
    public int[] transformArray(int[] nums) {
        int zeros = 0;
        for(int num : nums) {
            if(num%2==0) zeros++;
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