class Solution {
    public double extremumRatioSum(int[] nums) {
        double sum=0.0;
       for(int l=0;l<nums.length;l++){
            int mn =nums[l];
            int mx = nums[l];
        for(int r=l;r<nums.length;r++){
            mn = Math.min(mn,nums[r]);
            mx = Math.max(mx,nums[r]);
            sum+=(double)mx/mn;
        }
        }
        return sum;
    }
    }
