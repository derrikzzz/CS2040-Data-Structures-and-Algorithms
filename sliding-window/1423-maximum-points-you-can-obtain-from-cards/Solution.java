// LeetCode 1423. Maximum Points You Can Obtain from Cards
//
// Cards are arranged in a row, each with points given by cardPoints. In one step
// you take one card from either the beginning or the end of the row, and you must
// take exactly k cards. Your score is the sum of the points of the cards taken.
// Return the maximum score you can obtain.
//
// Constraints: 1 <= cardPoints.length <= 10^5; 1 <= cardPoints[i] <= 10^4;
// 1 <= k <= cardPoints.length.
//
// Approach: Taking k cards from the ends leaves a contiguous block of n - k cards in
// the middle; slide a fixed-size window to find the minimum-sum block and subtract it
// from the total.
// Time: O(N) — one pass for the total, one pass for the sliding window
// Space: O(1) — a few running sums and pointers

public class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int total = 0;

        for (int card : cardPoints) {
            total += card;
        }

        if (cardPoints.length == k) {
            return total;
        }

        int window = cardPoints.length - k;  // cards left behind in the middle
        int state = 0;                       // sum of the CURRENT window (changes every step)
        int minWindow = Integer.MAX_VALUE;   // smallest window sum seen so far
        int start = 0;

        for (int end = 0; end < cardPoints.length; end++) {
            state += cardPoints[end];

            if (end - start + 1 == window) {
                minWindow = Math.min(minWindow, state);
                state -= cardPoints[start];
                start++;
            }
        }

        // Score = everything minus the smallest block we leave behind.
        return total - minWindow;
    }
}
