class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;

        int ways = 0;
        long prefixSum = 0;
        long totalSum = 0;

        for(int num : nums){
            totalSum += num;
        }

        for(int i = 0; i < n-1; i++) {
            prefixSum += nums[i];

            long left = prefixSum;

            long right = (i == n-1) ? 0 : (totalSum - prefixSum);

            if(left >= right) {
                ways++;
            }
        }


        return ways ;


    }
}