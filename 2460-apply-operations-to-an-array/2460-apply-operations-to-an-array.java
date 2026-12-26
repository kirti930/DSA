class Solution {
    public int[] applyOperations(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            if(nums[i]==nums[i+1]){
                nums[i]=nums[i]*2;
                nums[i+1]=0;
            }
        }
        int l=0;
        int r=n-1;
        int ans[]= new int[n];
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                ans[l++]=nums[i];
            }
            else if(nums[i]==0){
                ans[r--]=0;
            }
        }
        return ans;
    }
}