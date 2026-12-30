class Solution {
    public int removeAlmostEqualCharacters(String word) {
        int op=0;
        int n=word.length();
            for(int i=1;i<n;i++){
                if(Math.abs(word.charAt(i)-word.charAt(i-1))<=1){
                     op++;
                i++;
                }
            }
        return op;
    }
}