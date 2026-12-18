class Solution {
    public int longestArithmetic(int[] nums) {
       int n = nums.length;
        if (n <= 3) return n;

        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, 2);
        Arrays.fill(suff, 2);
        pref[0] = 1;
        suff[n - 1] = 1;

        int best = 2;

        // 1. Longest arithmetic subarray ending at each index i
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                pref[i] = pref[i - 1] + 1;
            }
            best = Math.max(best, pref[i]);
        }

        // 2. Longest arithmetic subarray starting at each index i
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            }
        }

        // 3. Evaluate replacing nums[k] at every index k
        for (int k = 0; k < n; k++) {
            // Extend from the left
            if (k > 0) {
                best = Math.max(best, pref[k - 1] + 1);
            }
            // Extend from the right
            if (k < n - 1) {
                best = Math.max(best, suff[k + 1] + 1);
            }
            // Bridge both sides if gap is even
            if (k > 0 && k < n - 1) {
                long gap = (long) nums[k + 1] - nums[k - 1];
                if ((gap & 1L) == 0L) {
                    long step = gap / 2L;
                    int merged = 3;
                    if (k >= 2 && (long) nums[k - 1] - nums[k - 2] == step) {
                        merged += pref[k - 1] - 1;
                    }
                    if (k + 2 < n && (long) nums[k + 2] - nums[k + 1] == step) {
                        merged += suff[k + 1] - 1;
                    }
                    best = Math.max(best, merged);
                }
            }
        }

        return best;
    }
}