class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for (int n : nums) {
            sum += n;
        }
        int n = nums.length;

        long min = Integer.MAX_VALUE;
        int minIndex = 0;
        long leftSum = 0;
        long rightSum = sum;

        for (int i = 0; i < n; i++) {
            int value = nums[i];
            leftSum += value;
            rightSum -= value;
            long diff;
            if (n - i - 1 == 0) {
                diff = leftSum / n;
            } else {
                diff = Math.abs(leftSum / (i + 1) - rightSum / (n - i - 1));
            }

            if (diff < min) {
                min = diff;
                minIndex = i;
            }

        }

        return minIndex;
    }
}