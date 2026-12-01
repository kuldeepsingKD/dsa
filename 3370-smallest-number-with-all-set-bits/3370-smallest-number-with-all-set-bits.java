class Solution {
    public int smallestNumber(int n) {
        int bitLength = 32 - Integer.numberOfLeadingZeros(n);
        return (1 << bitLength) - 1;
    }
}