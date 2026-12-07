class Solution {
    public int[][] kClosest(int[][] points, int k) {
      PriorityQueue<int[]> minheap = new PriorityQueue<>(
        (a, b) -> (b[0] * b[0] + b[1] * b[1]) - 
                  (a[0] * a[0] + a[1] * a[1]));  
    
    for(int[] point : points){
        minheap.offer(point);
        if(minheap.size() > k){
            minheap.poll();
        }
    }

    int[][] result = new int[k][2];
    while(k-- > 0){
        result[k] = minheap.poll();
    }
        return result;
    }


}
