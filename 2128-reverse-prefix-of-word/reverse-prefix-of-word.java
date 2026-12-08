class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for(i=0; i<word.length(); i++){
            char c = word.charAt(i);
            sb.append(c);
            if(c == ch ) {
                sb.reverse();
                break;
            }
        }

        if(i>=word.length()) return word;

        
        for(int j = i+1; j<word.length(); j++){
            char c = word.charAt(j);
            sb.append(c);
        }

        return sb.toString();

    }
}