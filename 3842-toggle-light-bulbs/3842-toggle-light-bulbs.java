class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] light = new boolean[101];

        for (int bulb : bulbs) {
            light[bulb] = !light[bulb];
        }

        bulbs.clear();
        for (int i = 1; i < 101; i++) {
            if (light[i]) {
                bulbs.add(i);
            }
        }
        return bulbs;
    }
}