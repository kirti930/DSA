class Solution {
    public int findCenter(int[][] edges) {
        int r = edges.length;
        int x = edges[0][0];
        int y = edges[0][1];
        int x1 = edges[1][0];
        int y1 = edges[1][1];
        if(x==x1 || x==y1) return x;
        return y;
    }
}