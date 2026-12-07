class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        boolean[] food = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            char c = hamsters.charAt(i);
            if (c == 'H') {
                // if you are already fed, i.e. from the left then you can skip
                if (i - 1 >= 0 && food[i - 1]) {
                    continue;
                }
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    food[i + 1] = true;
                    count++;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    food[i - 1] = true;
                    count++;
                } else {
                    return - 1;
                }
            }
        }

        // for (boolean f : food) {
        //     if (f) {
        //         count++;
        //     }
        // }
        return count;
    }
}