class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String prefix : words) {
            sb.append(prefix);
            if (sb.toString().equals(s)) {
                return true;
            }
        }
        return false;
    }
}