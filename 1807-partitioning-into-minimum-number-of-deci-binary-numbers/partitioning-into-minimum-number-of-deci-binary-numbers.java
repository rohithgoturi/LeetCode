class Solution {
    public int minPartitions(String n) {
        int max = Integer.MIN_VALUE;

        for(char ch : n.toCharArray()){
            int digit = ch - '0';
            if(max < digit) max = digit;
        }

        return max;
    }
}