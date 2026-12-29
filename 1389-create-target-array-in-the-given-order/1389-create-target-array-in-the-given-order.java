class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int n =nums.length;
        int ans[] = new int[n];
        for(int i=0;i<n;i++){
            shift(ans,index[i]);
            ans[index[i]]=nums[i];
        }
        return ans;
    }
    private void shift(int arr[],int pos){
        for(int j=arr.length-1;j>pos;j--){
            arr[j]=arr[j-1];
        }
    }
}