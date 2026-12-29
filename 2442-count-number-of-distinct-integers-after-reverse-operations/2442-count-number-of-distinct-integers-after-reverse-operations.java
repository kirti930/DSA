class Solution {
    public int countDistinctIntegers(int[] nums) {
        int n=nums.length;
        Set<Integer> set = new HashSet<>();
        for(int x:nums) set.add(x);
        for(int x:nums){
            int ndig = 0;
            while(x>0){
                ndig = ndig*10 + (x%10);
                x/=10;
            }
            set.add(ndig);
        }
        return set.size();
    }
}