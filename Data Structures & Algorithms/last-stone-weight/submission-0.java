class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int st : stones) {
            maxHeap.offer(st);
        }

        while (maxHeap.size() > 1) {
            int y = maxHeap.poll(); // largest
            int x = maxHeap.poll(); // 2nd largest
            int diff = y - x;
            if (diff > 0) {
                maxHeap.offer(diff); // smashed stone goes back into the pool
            }
            // if diff == 0, both destroyed, nothing to push
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}