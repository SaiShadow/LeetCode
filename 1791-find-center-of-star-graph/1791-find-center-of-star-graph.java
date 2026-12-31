class Solution {
    public int findCenter(int[][] edges) {

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            map.computeIfAbsent(u, k -> new ArrayList<Integer>()).add(v);
            map.computeIfAbsent(v, k -> new ArrayList<Integer>()).add(u);
        }

        for (int key : map.keySet()) {
            if (map.get(key).size() == edges.length) {
                return key;
            }
        }

        return 0;
    }
}