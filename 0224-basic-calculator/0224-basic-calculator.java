import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        int number = 0;
        int sign = 1; // 1 represents '+', -1 represents '-'

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                // Build multi-digit numbers (e.g., "42" -> 4 * 10 + 2)
                number = (number * 10) + (c - '0');
            } else if (c == '+') {
                result += sign * number;
                number = 0;
                sign = 1;
            } else if (c == '-') {
                result += sign * number;
                number = 0;
                sign = -1;
            } else if (c == '(') {
                // Save current state before entering parentheses
                stack.push(result);
                stack.push(sign);
                // Reset state for the expression inside parentheses
                result = 0;
                sign = 1;
            } else if (c == ')') {
                // Finish evaluating the last number inside parentheses
                result += sign * number;
                number = 0;
                
                // Pop sign before '(' and previous result before '('
                int prevSign = stack.pop();
                int prevResult = stack.pop();
                result = prevResult + (prevSign * result);
            }
            // Ignore spaces (' ') automatically
        }

        // Add any remaining number at the end of the string
        if (number != 0) {
            result += sign * number;
        }

        return result;
    }
}