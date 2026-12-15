class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0)
            return 0;

        int result = 0;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int[] prev = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            int[] curr = intervals[i];
            if (prev[1] > curr[0]) {
                result++;
                if (prev[1] > curr[1]) {
                    prev = curr;
                }
            } else {
                prev = curr;
            }
        }
        return result;
    }
}
