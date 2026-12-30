class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=names.length;
        String ans[] = new String[n];
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(heights[i],i);
        }
        Arrays.sort(heights);
        int idx=0;
        for(int i=n-1;i>=0;i--){
            ans[idx++]=names[mp.get(heights[i])];
        }
        return ans;
    }
}