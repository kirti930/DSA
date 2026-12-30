class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int ans[] = new int[2];
        Set<Integer> set = new HashSet<>();
        int ans1=0;
        int ans2=0;
        for(int x:nums2) set.add(x);
        for(int i=0;i<nums1.length;i++){
            if(set.contains(nums1[i])) ans1++;
        } 
        ans[0]= ans1;
        set.clear();
        for(int x:nums1) set.add(x);
        for(int i=0;i<nums2.length;i++){
            if(set.contains(nums2[i])) ans2++;
        }
        ans[1]=ans2;
        return ans;
    }
}