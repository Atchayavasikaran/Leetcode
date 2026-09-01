class Solution {
    public String frequencySort(String s) {
        int[] count = new int[128];
        for (char c : s.toCharArray()) {
            count[c]++;
        }
        
        java.util.PriorityQueue<Character> pq = new java.util.PriorityQueue<>((a, b) -> count[b] - count[a]);
        for (int i = 0; i < 128; i++) {
            if (count[i] > 0) {
                pq.offer((char) i);
            }
        }
        
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            char c = pq.poll();
            for (int i = 0; i < count[c]; i++) {
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
}