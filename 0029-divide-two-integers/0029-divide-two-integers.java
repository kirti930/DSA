class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == divisor) return 1;

        boolean sign = true;
        if(dividend >= 0 && divisor < 0) sign = false;
        else if(dividend <= 0 && divisor > 0) sign = false;

        long n = Math.abs((long) dividend), r = Math.abs((long) divisor);
        long ans = 0;

        while(n >= r) {
            int count = 0;
            while(n >= (r << (count + 1))) {
                count++;
            }
            n -= (r << count);
            ans += (1 << count);
        }

        if(ans == (1 << 31) && sign) return Integer.MAX_VALUE;
        if(ans == (1 << 31) && !sign) return Integer.MIN_VALUE;

        return (int) (sign ? ans : (-ans));
    }
}