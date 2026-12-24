class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int freq[] = new int[26];
        int n =limits.length;
        for(int i=0;i<n;i++){
            char c=chars.charAt(i);
            freq[c-'a']=limits[i];
        }
        int score=0;
        for(char c:word.toCharArray()){
            if(freq[c-'a']>0){
                score++;
                freq[c-'a']--;
            }
        }
        return score;
    }
}