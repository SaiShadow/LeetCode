class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;

        for (int l = 0; l < n; l++) {
            TreeSet<Integer> set = new TreeSet<>();
            for (int r = l; r < n; r++) {
                set.add(nums[r]);
                if (set.size() > 1) {
                    int range = set.last() - set.first();
                    sum += range;
                }
            }
        }

        return sum;
    }
}