class Solution {
    public String mapWordWeights(String[] words, int[] weights) {

        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < words.length; i++) {
            char ch = (char) mapWordHelper(words[i], weights);
            ans.append(ch);
        }

        return ans.toString();
    }

    public int mapWordHelper(String word, int[] weights) {

        int weight = 0;
        for(int i = 0; i < word.length(); i++) {
            weight += weights[word.charAt(i) - 'a'];
        }

        return 'z' - (weight % 26);
    }
}