class Solution {
    public int sumOfUnique(int[] nums) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> dup = new HashSet<>();
        int sum=0;
        for(int x:nums){
            if(!set.add(x)){
                dup.add(x);
            }
        }
        for(int x:set){
            if(!dup.contains(x)) sum+=x;
        }
        return sum<0 ? 0 :sum;
    }
}