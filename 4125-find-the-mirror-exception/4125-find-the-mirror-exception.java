class Solution {
    private int reverseDigits(int x) {
        int rev = 0;
        while(x > 0) {
            rev = rev*10 + (x % 10);
            x /= 10;
        }
        return rev;
    }
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }

       for(int num : set) {
        int reversed = reverseDigits(num);
        if(!set.contains(reversed)) {
            return num;

        }
       }
       return -1;


    }
}