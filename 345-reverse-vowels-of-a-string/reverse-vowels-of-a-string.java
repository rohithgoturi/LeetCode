class Solution {
    public boolean isVowel(char ch){
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') return true;
        if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch=='U') return true;

        return false;
    }

    public String reverseVowels(String s) {
        int i=0;
        int j=s.length()-1;
        char[] ans = s.toCharArray();

        while(i<=j){
            char left = s.charAt(i);
            char right = s.charAt(j);
            if(isVowel(left) && isVowel(right)){
                ans[i] = right;
                ans[j] = left;

                left++;
                right--;
            }

            if(!isVowel(left)) i++;
            if(!isVowel(right)) j--;
        }

        return new String(ans);
    }
}