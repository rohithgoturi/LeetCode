class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secondMax = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int digit = ch - '0';

                if(max < digit){
                    secondMax = max;
                    max = digit;
                }
                else if(digit > secondMax && digit != max){
                    secondMax = digit;
                }
            }
        }

        return secondMax;
    }
}