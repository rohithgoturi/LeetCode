class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            if(nums[i] >= 0) pos.add(nums[i]);
            else neg.add(nums[i]);
        }

        int j = 0, k = 0;
        for(int i=0; i<nums.length; i++){
            if(i%2 == 0){
                arr.add(pos.get(j));
                j++;
            }
            else{
                arr.add(neg.get(k));
                k++;
            }
        }

        for(int i=0; i<arr.size(); i++){
            nums[i] = arr.get(i);
        }

        return nums;
    }
}