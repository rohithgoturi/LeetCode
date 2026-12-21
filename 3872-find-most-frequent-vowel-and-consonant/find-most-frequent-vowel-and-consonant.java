class Solution {
    public int maxFreqSum(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int maxV = 0;
        int maxC = 0;

        for (char ch : map.keySet()) {
            if ("aeiou".indexOf(ch) != -1) {
                maxV = Math.max(maxV, map.get(ch));
            } 
            else {
                maxC = Math.max(maxC, map.get(ch));
            }

        }

        return maxV + maxC;
    }
}