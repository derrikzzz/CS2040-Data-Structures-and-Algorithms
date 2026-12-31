// Time: O(n log m) — n = number of piles, m = largest pile; log m binary-search steps, each an O(n) canFinish
// Space: O(1) — a few counters
public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canFinish(piles, h, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    // Can Koko finish every pile within h hours eating `speed` bananas per hour?
    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int pile : piles) {
            // ceil(pile / speed) without floating point: adding speed - 1 rounds any remainder up.
            // Done in long because pile + speed - 1 can pass Integer.MAX_VALUE (both up to 1e9).
            hours += ((long) pile + speed - 1) / speed;
            if (hours > h) {
                return false;
            }
        }
        return true;
    }
}
