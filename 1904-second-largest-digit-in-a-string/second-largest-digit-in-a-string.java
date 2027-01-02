class Solution {
    public int secondHighest(String s) {
        int max = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                max = Math.max(max, digit);
            }
        }

        int secondMax = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            
            if(Character.isDigit(ch)){
                int digit = ch - '0';
                if(digit>secondMax && max != digit) secondMax = digit;
            }
        }

        return secondMax;
    }
}