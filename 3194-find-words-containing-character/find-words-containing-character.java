class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<words.length; i++) {
            String word = words[i];
            if(checker(word,x)) ans.add(i);
        }

        return ans;
    }

    public boolean checker(String str, char x){
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch == x) return true;
        }

        return false;

    }
}