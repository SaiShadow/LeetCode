class Solution {
    boolean[][] seen;
    int rows;
    int columns;
    List<int[]> sol = new ArrayList<>();
    int[][] land;

    public int[][] findFarmland(int[][] land) {
        this.rows = land.length;
        this.columns = land[0].length;
        this.seen = new boolean[rows][columns];
        this.land = land;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < columns; c++) {
                int curr = land[r][c];
                if (curr == 1 && !seen[r][c]) {
                    int[] bottomRight = explore(r, c);
                    sol.add(new int[] { r, c, bottomRight[0], bottomRight[1] });
                }
            }
        }

        return sol.toArray(new int[sol.size()][]);
    }

    private int[] explore(int r, int c) {
        if (r >= rows || c >= columns || land[r][c] != 1 || seen[r][c]) {
            return new int[] { -1, -1 };
        }

        seen[r][c] = true;

        // go right
        int right = Math.max(explore(r, c + 1)[1], c);

        // go down
        int down = Math.max(explore(r + 1, c)[0], r);

        return new int[] { down, right };
    }
}