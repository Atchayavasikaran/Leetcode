import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        double[] result = new double[nums.length - k + 1];
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        Map<Integer, Integer> delayedRemoval = new HashMap<>();

        for (int i = 0; i < k; i++) {
            maxHeap.offer(nums[i]);
        }
        for (int i = 0; i < k / 2; i++) {
            minHeap.offer(maxHeap.poll());
        }

        int idx = 0;
        result[idx++] = (k % 2 == 0) ? ((double) maxHeap.peek() + minHeap.peek()) / 2.0 : (double) maxHeap.peek();

        for (int i = k; i < nums.length; i++) {
            int outNum = nums[i - k];
            int inNum = nums[i];

            int balance = 0;
            if (outNum <= maxHeap.peek()) {
                balance--;
            } else {
                balance++;
            }
            delayedRemoval.put(outNum, delayedRemoval.getOrDefault(outNum, 0) + 1);

            if (!maxHeap.isEmpty() && inNum <= maxHeap.peek()) {
                maxHeap.offer(inNum);
                balance++;
            } else {
                minHeap.offer(inNum);
                balance--;
            }

            if (balance < 0) {
                maxHeap.offer(minHeap.poll());
                balance++;
            } else if (balance > 0) {
                minHeap.offer(maxHeap.poll());
                balance--;
            }

            while (!maxHeap.isEmpty() && delayedRemoval.getOrDefault(maxHeap.peek(), 0) > 0) {
                delayedRemoval.put(maxHeap.peek(), delayedRemoval.get(maxHeap.peek()) - 1);
                maxHeap.poll();
            }
            while (!minHeap.isEmpty() && delayedRemoval.getOrDefault(minHeap.peek(), 0) > 0) {
                delayedRemoval.put(minHeap.peek(), delayedRemoval.get(minHeap.peek()) - 1);
                minHeap.poll();
            }

            result[idx++] = (k % 2 == 0) ? ((double) maxHeap.peek() + minHeap.peek()) / 2.0 : (double) maxHeap.peek();
        }

        return result;
    }
}