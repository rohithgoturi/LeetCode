class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int x = s.length();
        int y = p.length();

        List<Integer> res = new ArrayList<>();

        if(x<y) return res;

        int[] freq = new int[26];
        for(char ch : p.toCharArray()){
            freq[ch - 'a']++;
        }

        int[] window = new int[26];
        for(int i=0; i<y; i++){
            window[s.charAt(i) - 'a']++;
        }

        if(Arrays.equals(freq, window)){
            res.add(0);
        }

        for(int i=y; i<x; i++){
            window[s.charAt(i)-'a']++;
            window[s.charAt(i-y) - 'a']--;

            if(Arrays.equals(freq, window)) res.add(i-y+1);
        }

        return res;
    }
}