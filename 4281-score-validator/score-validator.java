class Solution {
    public int[] scoreValidator(String[] events) {
        int score = 0;
        int counter = 0;

        for(String event : events){
            
            if(event.equals("WD") || event.equals("NB")){
                score++;
            }
            else if(event.equals("W")) counter++;
            else{
                int sc = event.charAt(0) - '0';
                score += sc;
            }

            if(counter == 10) break;
        }

        return new int[] {score, counter};
    }
}