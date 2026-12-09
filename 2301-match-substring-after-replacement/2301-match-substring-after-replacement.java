class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int N = s.length();
        int n = sub.length();
        Map<Character, Set<Character>> map = new HashMap<>();

        for (char[] m : mappings) {
            map.computeIfAbsent(m[0], k -> new HashSet<Character>()).add(m[1]);
        }

        for (int i = 0; i < N - n + 1; i++) {
            for (int j = 0; j < n; j++) {
                char sC = s.charAt(i + j);
                char subC = sub.charAt(j);
                boolean charSame = sC == subC;
                boolean subExists = map.containsKey(subC);

                if (!charSame && (!subExists || !map.get(subC).contains(sC))) {
                    // both are not same and there doesn't exist a mapping for sub or if it exists then it doesnt map to s
                    break;
                }

                if (j == n - 1) {
                    return true;
                }
            }
        }

        return false;
    }
}