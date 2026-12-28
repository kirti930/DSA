class Solution {
    public int findPermutationDifference(String s, String t) {
        HashMap<Character,Integer> mp = new HashMap<>();
        int ans=0;
        for(int i=0;i<t.length();i++){
            mp.put(t.charAt(i),i);
        }
        for(int i=0;i<s.length();i++){
            ans+=Math.abs(i-mp.get(s.charAt(i)));
        }
        return ans;
    }
}