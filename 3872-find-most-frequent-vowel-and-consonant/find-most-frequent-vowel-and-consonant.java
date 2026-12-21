class Solution {
    public int maxFreqSum(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int maxVowel = 0;
        int maxConsonant = 0;

        for (char ch : map.keySet()) {
            if ("aeiou".indexOf(ch) != -1) {
                maxVowel = Math.max(maxVowel, map.get(ch));
            } 
            else {
                maxConsonant = Math.max(maxConsonant, map.get(ch));
            }

        }

        return maxVowel + maxConsonant;
    }
}