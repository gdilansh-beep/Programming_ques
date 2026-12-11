class Solution {
    public int waysToMakeFair(int[] nums) {
        int even = 0, odd = 0;
        int leftEven = 0, leftOdd = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) even += nums[i];
            else odd += nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) even -= nums[i];
            else odd -= nums[i];

            if (leftEven + odd == leftOdd + even) {
                count++;
            }

            if (i % 2 == 0) leftEven += nums[i];
            else leftOdd += nums[i];
        }

        return count;
    }
}