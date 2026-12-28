class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int c=0;
       Set<Integer> set = new HashSet<>();
       for(int x:nums){
        set.add(x);
       }
       for(int i=0;i<nums.length-2;i++){
        if(set.contains(nums[i]+diff) && set.contains(nums[i]+2*diff)) c++;
       }
       return c;
    }
}