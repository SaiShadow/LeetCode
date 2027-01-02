class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();

        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') {
                set.add(c - '0');
            }
        }
        if (set.size() >= 2) {
            set.pollLast();
            return set.pollLast();
        }
        return -1;
    }
}