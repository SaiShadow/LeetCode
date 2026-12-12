class Solution {
    public long maxProduct(int[] nums) {
        PriorityQueue<Integer> p = new PriorityQueue<>(
                (a, b) -> Integer.compare(Math.abs(b), Math.abs(a)));

        for (int n : nums) {
            p.add(n);
        }

        int one = p.poll();
        int two = p.poll();

        long product = (long) one * two * 100_000;

        return product < 0 ? -1 * product : product;
    }
}