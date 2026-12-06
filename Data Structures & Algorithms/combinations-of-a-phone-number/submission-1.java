class Solution {
    String[] phoneValues = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        backtrack(digits, 0, "", result);
        return result;
    }

    private void backtrack(String digits, int index, String curr, List<String> result) {
        if (index == digits.length()) {
            result.add(curr);
            return;
        }

        String value = phoneValues[digits.charAt(index) - '0'];
        for (char c : value.toCharArray()) {
            backtrack(digits, index + 1, curr + c, result);
        }
    }
}
