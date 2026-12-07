class Solution {
    Map<String, String> values = Map.of("2", "abc", "3", "def", "4", "ghi", "5", "jkl", "6", "mno",
        "7", "pqrs", "8", "tuv", "9", "wxyz");

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        backtrack(0, "", digits, result);
        return result;
    }

    private void backtrack(int index, String curr, String word, List<String> result) {
        if (index == word.length()) {
            result.add(curr);
            return;
        }

        String value = values.get("" + word.charAt(index));
        for (char c : value.toCharArray()) {
            backtrack(index + 1, curr + c, word, result);
        }
    }
}