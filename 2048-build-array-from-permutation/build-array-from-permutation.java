class Solution {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        for(int i=0; i<n; i++){
            int curr = nums[i];
            ans[i] = nums[curr];
        }

        return ans;
    }
}