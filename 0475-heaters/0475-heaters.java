import java.util.Arrays;

class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);

        int radius = 0;
        int i = 0;

        for (int house : houses) {
            while (i < heaters.length - 1 && heaters[i] + heaters[i + 1] <= house * 2) {
                i++;
            }
            int currentDistance = Math.abs(heaters[i] - house);
            radius = Math.max(radius, currentDistance);
        }

        return radius;
    }
}