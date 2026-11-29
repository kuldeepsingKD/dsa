class Solution {
    long MOD = 1000000007;

    private long power(long a, long b) {
        long ans = 1L;
        a %= MOD;
        while(b > 0) {
            if(b%2 != 0) {
                ans = (ans*a)%MOD;
            }

            a = (a*a)%MOD;
            b /=2;
        }
        return ans;
    }

    public int countValidStrings(int n, int k) {
        long first = power(26L, k);
        long second = power(25L, n-k);
        long total = (first*second) % MOD;

        return (int) total;
    }
}