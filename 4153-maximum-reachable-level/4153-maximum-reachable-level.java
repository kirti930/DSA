class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100 && t>0){
            if(x<70){
            int d = Math.min(70-x,t/fastRate);
            if(d==0) break;
            t-=(d*fastRate);
            x+=d;
        }
        else if(t>=slowRate){
            t-=slowRate;
            x++;
        } 
        else break;
        }
        return x;
    }
}