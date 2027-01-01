// Horizontal scanning: start with the first string as the prefix and trim it until every string starts with it.
// n = number of strings, m = length of the first string (the prefix can never be longer than m).
// Time: O(n · m + m²) — two kinds of startsWith check, each costing up to O(m):
//       - passing checks: each of the n strings passes exactly once (that's what ends its while loop) -> O(n · m)
//       - failing checks: each one trims 1 char, and there are only m chars to trim, so at most m overall -> O(m²)
// Space: O(m) — substring creates a new, shorter prefix string on each trim
public class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            // prefix only shrinks: trim it until this string starts with it
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                // nothing left in common, and no later string can bring it back
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }
}
