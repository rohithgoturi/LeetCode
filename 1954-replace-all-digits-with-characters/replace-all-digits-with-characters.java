class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] res = s.toCharArray();

        for(int i=1; i<n; i+=2){
            int ch = res[i] - '0';
            res[i] = (char) (ch + res[i-1]);
        }

        return new String(res);
    }
}