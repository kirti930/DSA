class Solution {
    public int minSwaps(String s) {
        int max=0;
        int op=0;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c=='[') op++;
            else {
                op--;
                if(op<0){
                    max = Math.max(max,-op);
                }
             }
        }
        return (max+1)/2;
    }
}