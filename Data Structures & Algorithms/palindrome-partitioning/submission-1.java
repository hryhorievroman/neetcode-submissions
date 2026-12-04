class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<String>(), result);
        return result;
    }

    private void backtrack(String word, int index, List<String> curr, List<List<String>> result) {
        if (index == word.length()) {
            result.add(new ArrayList<>(curr));
            return;
        }

        for (int i = index + 1; i <= word.length(); i++) {
            String currString = word.substring(index, i);
            if (isPalindrome(currString)) {
                curr.add(currString);
                backtrack(word, i, curr, result);
                curr.remove(curr.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s) {
        for (int left = 0, right = s.length() - 1; left < right; left++, right--) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
        }
        return true;
    }
}
