class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen =0;
        int maxFreq=0;
        int freq[] = new int[26];
        int l=0;
        int r=0;
        while(r<s.length()){
            char ch= s.charAt(r);
            freq[ch-'A']++;
            maxFreq = Math.max(maxFreq,freq[ch-'A']);
            if((r-l+1)-maxFreq>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxLen = Math.max(maxLen,r-l+1);
            r++;
        }
        return maxLen;
    }
}