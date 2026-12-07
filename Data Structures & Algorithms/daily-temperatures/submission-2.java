class Solution {
    public int[] dailyTemperatures(int[] t) {
        int[] result = new int[t.length];
        for (int i = 0; i < t.length; i++) {
            int currMax = 0;
            for (int j = i + 1; j < t.length; j++) {
                currMax++;
                if (t[j] > t[i]) {
                    result[i] = currMax;
                    break;
                }
            }
        }
        return result;
    }
}
