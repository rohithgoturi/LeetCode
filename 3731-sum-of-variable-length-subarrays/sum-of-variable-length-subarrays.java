class Solution {
    public int subarraySum(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for(int i=0; i<n; i++){
            int s = 0;
            int start = Math.max(0, i - nums[i]);

            for(int j = start; j <= i; j++){
                s += nums[j];
            }

            sum += s;
        }

        return sum;
    }
}