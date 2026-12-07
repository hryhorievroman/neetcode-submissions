class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int stone : stones) {
            maxHeap.offer(stone);
        }

        while (maxHeap.size() > 1) {
            int heviest = maxHeap.poll();
            int secondHeviest = maxHeap.poll();
            if (heviest > secondHeviest) {
                maxHeap.offer(heviest - secondHeviest);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}
