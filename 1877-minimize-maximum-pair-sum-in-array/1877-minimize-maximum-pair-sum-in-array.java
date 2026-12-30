class Solution {
    public int minPairSum(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int l=0;
        int r=n-1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        while(l<r){
            max = Math.max(nums[l++]+nums[r--],max);
        }
        return max;
    }
}