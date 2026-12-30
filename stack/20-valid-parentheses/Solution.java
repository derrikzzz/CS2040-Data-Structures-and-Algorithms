// Time: O(n) — single pass; each push / pop / map lookup is O(1)
// Space: O(n) — stack holds up to n opening brackets (e.g. "(((("); the map is O(1), fixed at 3 pairs
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        // HashMap on mapping closing brackets to respective opening brackets
        Map<Character, Character> map = new HashMap<>();

        map.put(')', '('); map.put('}', '{'); map.put(']', '[');

        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                if (stack.isEmpty() || !stack.peek().equals(map.get(c))) {
                    return false;
                }
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();
    }
}
