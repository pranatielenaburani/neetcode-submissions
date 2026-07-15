class KthLargest {
    private int k;
    private PriorityQueue<Integer> minHeap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minHeap = new PriorityQueue<Integer>();
        for (int num : nums) {
            add(num);
        }



        
    }
    
    public int add(int val) {
    minHeap.offer(val);          // insert new value
    if (minHeap.size() > k) {
        minHeap.poll();          // REMOVES the smallest (heap shrinks back to k)
    }
    return minHeap.peek();       // just LOOKS at the top, doesn't remove it
}
}
