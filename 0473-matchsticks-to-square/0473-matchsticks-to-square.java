class Solution {
    public boolean makesquare(int[] matchsticks) {
        if (matchsticks == null || matchsticks.length < 4) {
            return false;
        }

        int totalSum = 0;
        for (int stick : matchsticks) {
            totalSum += stick;
        }

        if (totalSum % 4 != 0) {
            return false;
        }

        int target = totalSum / 4;

        Integer[] sticks = new Integer[matchsticks.length];
        for (int i = 0; i < matchsticks.length; i++) {
            sticks[i] = matchsticks[i];
        }
        Arrays.sort(sticks, Collections.reverseOrder());

        if (sticks[0] > target) {
            return false;
        }

        int[] sides = new int[4];
        return backtrack(sticks, 0, sides, target);
    }

    private boolean backtrack(Integer[] sticks, int index, int[] sides, int target) {
        if (index == sticks.length) {
            return sides[0] == target && sides[1] == target && sides[2] == target && sides[3] == target;
        }

        int currentStick = sticks[index];

        for (int i = 0; i < 4; i++) {
            if (sides[i] + currentStick <= target) {
                sides[i] += currentStick;

                if (backtrack(sticks, index + 1, sides, target)) {
                    return true;
                }

                sides[i] -= currentStick;
            }

            if (sides[i] == 0) {
                break;
            }
        }

        return false;
    }
}