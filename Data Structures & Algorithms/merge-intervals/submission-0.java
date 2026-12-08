class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();

        Arrays.sort(intervals, (arr1, arr2) -> Integer.compare(arr1[0], arr2[0]));

        int[] newInterval = intervals[0];
        result.add(newInterval);

        for (int[] currInterval : intervals) {
            if (currInterval[0] <= newInterval[1]) {
                newInterval[1] = Math.max(newInterval[1], currInterval[1]);
            } else {
                newInterval = currInterval;
                result.add(newInterval);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}

/*

1,3
1,5
6,7

*/