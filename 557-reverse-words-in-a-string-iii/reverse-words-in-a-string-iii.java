class Solution {
    public String reverseWord(String word){
        char[] str = word.toCharArray();
        int i = 0;
        int j = str.length-1;

        while(i<=j){
            char ch = str[i];
            str[i] = str[j];
            str[j] = ch;
            i++;
            j--;
        }

        return new String(str);
    }

    public String reverseWords(String s) {
        String[] strs = s.split(" ");
        StringBuilder ans = new StringBuilder();

        for(String str : strs){
            String revStr = reverseWord(str);
            ans.append(revStr);
            ans.append(" ");
        }

        return ans.toString().trim();
    }
}