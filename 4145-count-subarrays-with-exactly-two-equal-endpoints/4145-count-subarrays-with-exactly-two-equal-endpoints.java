class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int c=0;
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])) c++;
            else{
                set.add(nums[i]);
            }
        }
        return c;
    }
}