class Solution {
    public String kthDistinct(String[] arr, int k) {
        Set<String> set = new HashSet<>();
        List<String> list = new ArrayList<>();
        for (String s : arr) {
            if (!set.contains(s)) {
                // distinct
                set.add(s);
                list.add(s);
            } else {
                list.remove(s);
            }
        }

        if (list.size() >= k) {
            return list.get(k - 1);
        }
        return "";
    }
}