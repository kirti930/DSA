class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int c=0;
       for(int r=nums.length-1;r>=2;r--) {
        int l=0;
         int i=r-1;
        while(l<i){
            if(nums[l]+nums[i]>nums[r]){
                c+=i-l;
                i--;
            }
            else{
                l++;
            }
        }
        }
        return c;
    }
}