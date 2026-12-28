class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] illuminated = new boolean[n];

        int illuminateRight = 0;
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v != 0) {
                illuminateRight = Math.max(v + 1, illuminateRight);
            }

            if (illuminateRight > 0) {
                illuminated[i] = true;
                illuminateRight--;
            }
        }

        int illuminateLeft = 0;
        for (int i = n - 1; i >= 0; i--) {
            int v = lights[i];
            if (v != 0) {
                illuminateLeft = Math.max(v + 1, illuminateLeft);
            }

            if (illuminateLeft > 0) {
                illuminated[i] = true;
                illuminateLeft--;
            }
        }

        int sol = 0;
        for (int i = 0; i < n; i++) {
            if (!illuminated[i]) {
                sol++;
                if (i + 1 < n && !illuminated[i + 1]) {
                    i++;
                }
                if (i + 1 < n && !illuminated[i + 1]) {
                    i++;
                }
            }
        }

        return sol;
    }
}