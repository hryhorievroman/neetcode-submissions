class Solution {
    String[] phoneValues = {"", "", "abc", "def", "ghi", "jkl", "mno", "qprs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() < 1) {
            return result;
        }
        backtrack(0, digits, "", result);
        return result;
    }

    private void backtrack(int index, String digits, String curr, List<String> result) {
        if (curr.length() == digits.length()) {
            result.add(curr);
            return;
        }

        String chars = phoneValues[digits.charAt(index) - '0'];
        for (char c : chars.toCharArray()) {
            backtrack(index + 1, digits, curr + c, result);
        }
    }
}
