class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            switch (token) {
                case "+" -> {
                    int first = stack.pop();
                    int second = stack.pop();
                    stack.push(first + second);
                }
                case "-" -> {
                    int first = stack.pop();
                    int second = stack.pop();
                    stack.push(second - first);
                }
                case "*" -> {
                    int first = stack.pop();
                    int second = stack.pop();
                    stack.push(first * second);
                }
                case "/" -> {
                    int first = stack.pop();
                    int second = stack.pop();
                    stack.push(second / first);
                }
                default -> stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
