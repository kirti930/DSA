class Solution {
    public String truncateSentence(String s, int k) {
        int d=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' ') d++;
            if(d==k) return s.substring(0,i);
        }
        return s;
    }
}