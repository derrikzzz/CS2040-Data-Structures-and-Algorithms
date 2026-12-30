import java.util.HashMap;

public class Solution {

    // Sliding window over [start, end] with no repeated characters. charMap stores
    // each character's last index. On a repeat, jump start past that last index
    // (max keeps start from moving backwards on stale indices). One pass -> O(n).
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> charMap = new HashMap<>(); //char => index where it last appeared
        int start = 0;
        int maxLength = 0;

        for (int end = 0; end < s.length(); end++) {
            if (charMap.containsKey(s.charAt(end))) {
                start = Math.max(start, charMap.get(s.charAt(end)) + 1);
            }

            charMap.put(s.charAt(end), end);
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.lengthOfLongestSubstring("abcabcbb")); // 3 ("abc")
        System.out.println(solution.lengthOfLongestSubstring("bbbbb"));    // 1 ("b")
        System.out.println(solution.lengthOfLongestSubstring("pwwkew"));   // 3 ("wke")
        System.out.println(solution.lengthOfLongestSubstring(""));         // 0
    }
}
