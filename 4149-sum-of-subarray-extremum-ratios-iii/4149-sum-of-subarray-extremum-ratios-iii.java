class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum = 0;
        int n = nums.length;
        int l = 0;

        while (l < n) {
            int r = l;
            while (r < n && nums[r] == nums[l]) {
                r++;
            }
            long len = r - l;
            sum += len * (len + 1) / 2;
            l = r;
        }

        return sum;
    }
}