class Solution {
    public int countSubstrings(String s) {
        int c = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            c += expand(s, i, i);     
            c += expand(s, i, i + 1); 
        }
        return c;
    }

    private int expand(String s, int l, int r) {
        int count = 0;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            count++;
            l--;
            r++;
        }
        return count;
    }
}