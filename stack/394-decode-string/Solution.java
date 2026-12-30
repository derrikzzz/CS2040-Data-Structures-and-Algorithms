// Time: O(n + L * d) — L = decoded length, d = max nesting depth; each ']' copies its
//       level's text into the level above, so a char is copied once per enclosing level
// Space: O(L) — the stacks hold prefix strings that together are at most the output length
import java.util.Stack;

public class Solution {
    public String decodeString(String s) {
        Stack<Integer> numberStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        int currNumber = 0;
        String currString = "";

        for (char ch : s.toCharArray()) {
            if (ch == '[') {
                // '[' means pause: save the outer level's work (its count and text so far)
                // on the stacks and start the inner level with a clean workspace
                numberStack.push(currNumber);
                stringStack.push(currString);
                currNumber = 0;
                currString = "";
            } else if (ch == ']') {
                // ']' means resume: finish the inner level by repeating it, then restore
                // the outer level's text and attach the result to it
                int num = numberStack.pop();
                String prevString = stringStack.pop();
                currString = prevString + currString.repeat(num);
            } else if (Character.isDigit(ch)) {
                // ch - '0' turns a digit char into its value (digit codes are consecutive: '7' - '0' = 7);
                // * 10 shifts earlier digits left, so "12" builds as 0 -> 1 -> 12
                currNumber = currNumber * 10 + (ch - '0');
            } else {
                currString += ch;
            }
        }

        return currString;
    }
}
