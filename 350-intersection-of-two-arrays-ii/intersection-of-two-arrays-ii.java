class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int n : nums1){
            map.put(n, map.getOrDefault(n, 0)+1);
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0; i<nums2.length; i++){
            int n  = nums2[i];
            if(map.containsKey(n) && map.get(n)>0){
                ans.add(n);
                map.put(n, map.get(n)-1);
            }
        }

        int arr[] = new int[ans.size()];

        for(int i=0; i<ans.size(); i++){
            arr[i] = ans.get(i);
        }

        return arr;
    }
}