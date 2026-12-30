class Solution {
    public int earliestTime(int[][] tasks) {
        int min = Integer.MAX_VALUE;
        for(int t[]:tasks){
            int s=t[0];
            int p=t[1];
            min = Math.min(s+p,min);
        }
        return min;
    }
}