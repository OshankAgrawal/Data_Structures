import java.util.Stack;
public class infixToPostfix {
    public static void main(String[] args) {
        
    }
}
class Solution {
    private int priority(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;  // Default priority for non-operators
    }

    // Function to convert an infix expression to a postfix expression.
    public String infixToPostfix(String s) {
        int i = 0;

        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();

        while (i < s.length()) {
            char currentChar = s.charAt(i);
            if ((currentChar >= 'A' && currentChar <= 'Z') || 
                (currentChar >= 'a' && currentChar <= 'z') || 
                (currentChar >= '0' && currentChar <= '9')) {
                str.append(currentChar);
            } else if (currentChar == '(') {
                st.push(currentChar);
            } else if (currentChar == ')') {
                while (!st.empty() && st.peek() != '(') {
                    str.append(st.pop());
                }
                st.pop();
            } else {
                while (!st.empty() && priority(currentChar) <= priority(st.peek())) {
                    str.append(st.pop());
                }
                st.push(currentChar);
            }

            i++;
        }

        while (!st.empty()) {
            str.append(st.pop());
        }

        return str.toString();
    }
}

