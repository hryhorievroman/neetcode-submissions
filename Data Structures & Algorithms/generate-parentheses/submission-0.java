class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", n, 0, 0);
        return result;
    }

    private void backtrack(List<String> result, String curr, int max, int open, int closed) {
        if (curr.length() == max * 2) {
            result.add(curr);
            return;
        }

        if (open < max)
            backtrack(result, curr + "(", max, open + 1, closed);
        if (closed < open)
            backtrack(result, curr + ")", max, open, closed + 1);
    }
}