// LeetCode 424. Longest Repeating Character Replacement
//
// Given a string s and an integer k, you may choose any character of the string
// and change it to any other uppercase English letter, at most k times in total.
// Return the length of the longest substring containing the same letter you can
// get after performing these operations.
//
// Constraints: 1 <= s.length <= 10^5; s consists of only uppercase English letters;
// 0 <= k <= s.length.
//
// Approach: Sliding window that is valid while length - maxFreq <= k (the letters to
// replace fit in k); it never shrinks, so maxFreq can stay stale without losing the answer.
// Time: O(N) — single pass, O(1) work per step
// Space: O(1) — at most 26 letters in the map
import java.util.HashMap;

public class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> freqMap = new HashMap<>(); // char -> count in window
        int maxFreq = 0;
        int maxLength = 0;
        int start = 0;

        for (int end = 0; end < s.length(); end++) {
            Character rightChar = s.charAt(end);
            freqMap.put(rightChar, freqMap.getOrDefault(rightChar, 0) + 1);
            maxFreq = Math.max(maxFreq, freqMap.get(rightChar));

            if (k + maxFreq < (end - start + 1)) {
                Character leftChar = s.charAt(start);
                freqMap.put(leftChar, freqMap.get(leftChar) - 1);

                if (freqMap.get(leftChar) == 0) {
                    freqMap.remove(leftChar);
                }
                start++;
            }
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }
}
