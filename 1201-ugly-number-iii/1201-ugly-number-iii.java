class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long min = Math.min(Math.min(a, b), c); // find min(a,b,c)

        long low = 1; // binary search space from 1 to (min * n)
        long high = (min * n);

        long ab = (long) a/gcd(a, b) * b;
        long ac = (long) a/gcd(a, c) * c;
        long bc = (long) b/gcd(b, c) * c;
        
        long factor = (ab /gcd(ab, c));
        boolean tryDivide = (factor <= high / c);
        long abc = tryDivide? (factor * c): 0;

        while(low < high) {
            long mid = low + (high - low) / 2;
            long yes = (mid / a) + (mid / b) + (mid / c) - (mid/ab) - (mid/ac) - (mid/bc); // avoid counting the same num again.
            
            if(tryDivide) {         // try now?
                yes += mid / abc;
            }
            if(yes >=n) {
                high = mid;         
            } 
            else {
                low = mid + 1;
            }
        }

        return (int)low;
    }

    private long gcd(long x, long y) { // standard gcd to find LCM ahead!
        while(y != 0) {
            long t = y;
            y = (x % y);
            x = t;
        }
        return x;
    }
}