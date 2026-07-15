public class Solution {
    public int leastInterval(char[] tasks, int n) {
        // 1. Frequency counter
        Map<Character, Integer> freq = new HashMap<>();
        for (char t : tasks) freq.merge(t, 1, Integer::sum);

        // 2. Max-heap by remaining count
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        heap.addAll(freq.values());

        // 3. Cooldown queue: {remainingCount, cycleWhenEligibleAgain}
        Queue<int[]> cooldown = new LinkedList<>();

        int time = 0;

        while (!heap.isEmpty() || !cooldown.isEmpty()) {
            time++;

            // bring back anything whose cooldown just expired
            if (!cooldown.isEmpty() && cooldown.peek()[1] == time) {
                heap.offer(cooldown.poll()[0]);
            }

            if (!heap.isEmpty()) {
                int remaining = heap.poll() - 1;
                if (remaining > 0) {
                    cooldown.offer(new int[]{remaining, time + n + 1});
                }
            }
            // else: heap empty, this cycle is forced idle time
        }

        return time;
    }
}
