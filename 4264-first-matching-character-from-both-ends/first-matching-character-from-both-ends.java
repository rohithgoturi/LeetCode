class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length();

        for(int i=0; i<s.length(); i++){
            left = i;
            right = s.length()-i-1;

            if(s.charAt(left) == s.charAt(right)) return left;
            
        }

        return -1;
    }
}