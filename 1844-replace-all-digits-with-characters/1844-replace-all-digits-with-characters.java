class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (i % 2 == 1) {
                curr = (char) (s.charAt(i - 1) + curr - '0');
            }
            sb.append(curr);
        }

        return sb.toString();
    }
}