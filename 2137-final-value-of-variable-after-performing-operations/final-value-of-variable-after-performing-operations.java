class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int x = 0;
        for(String operator : operations){
            if(operator.charAt(1) == '+') x++;
            else x--;
        }

        return x;
    }
}