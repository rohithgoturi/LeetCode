class Solution {
    public int minimumOperations(int[] nums) {
        int ans = 0;

        for(int n : nums){
            int ops = n % 3;
            ans += Math.min(ops, Math.abs(3-ops));
        }

        return ans;
    }
}