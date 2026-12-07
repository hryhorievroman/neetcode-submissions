class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int a = maxHeap.poll();
            int b = maxHeap.poll();
            if (a > b) {
                maxHeap.offer(a - b);
            } else if (a < b) {
                maxHeap.offer(b - a);
            } else {
                maxHeap.offer(0);
            }
        }

        return maxHeap.peek();
    }
}
