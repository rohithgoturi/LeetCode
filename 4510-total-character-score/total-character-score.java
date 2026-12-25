class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        int m = chars.length();

        for(char ch : word.toCharArray()){
            freq[ch - 'a']++;
        }

        int ans = 0;
        for(int i=0; i<m; i++){
            int curr = chars.charAt(i) - 'a';
            ans += Math.min(limits[i], freq[curr]);
        }

        return ans;
    }
}