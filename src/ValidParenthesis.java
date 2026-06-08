/*
Return true if all the brackets have been closed or false if there is an open or unclosed bracket ")((())[{}]"; // "(())[{}]" "([{}])"
 */
import java.util.Stack;

public class ValidParenthesis {
    public static void main(String args[]){
        String s = ")((())[{}]"; // "(())[{}]" "([{}])"
        System.out.println("result is:" + solution(s));
    }

    public static boolean solution(String s){
        Stack<Character> leftSymbols = new Stack<>();
        // Loop for each character of the string
        for (char c : s.toCharArray()) {
            // If left symbol is encountered
            if (c == '(' || c == '{' || c == '[') {
                leftSymbols.push(c);
            }
            // If right symbol is encountered
            else if (c == ')' && !leftSymbols.isEmpty() && leftSymbols.peek() == '(') {
                leftSymbols.pop();
            } else if (c == '}' && !leftSymbols.isEmpty() && leftSymbols.peek() == '{') {
                leftSymbols.pop();
            } else if (c == ']' && !leftSymbols.isEmpty() && leftSymbols.peek() == '[') {
                leftSymbols.pop();
            }
            // If none of the valid symbols is encountered
            else {
                return false;
            }
        }
        return leftSymbols.isEmpty();
    }
}
