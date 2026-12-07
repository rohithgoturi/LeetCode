class Solution {
    public boolean palindromeChecker(String str){
        int i=0;
        int j = str.length()-1;

        while(i<=j){
            if(str.charAt(i) != str.charAt(j)) return false;
            i++;
            j--;
        }

        return true;
    }

    public String firstPalindrome(String[] words) {
        for(String str : words){
            boolean isPalindrome = palindromeChecker(str);

            if(isPalindrome) return str;
        }

        return "";
    }
}