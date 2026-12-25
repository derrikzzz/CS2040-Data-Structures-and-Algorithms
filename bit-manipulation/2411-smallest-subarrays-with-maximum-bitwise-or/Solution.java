// LeetCode 2411. Smallest Subarrays With Maximum Bitwise OR
//
// Given an array nums of non-negative integers, for each index i find the length
// of the smallest non-empty subarray starting at i whose bitwise OR equals the
// maximum bitwise OR of any subarray starting at i. Return these lengths as an
// array answer.
//
// Constraints: n == nums.length; 1 <= n <= 10^5; 0 <= nums[i] <= 10^9.
//
// Approach: Walk right to left, tracking for each bit the nearest index at or after i
// where it is set; the subarray from i must reach the farthest of these.
// Time: O(30·N) = O(N) — 30 bits checked per index
// Space: O(1) extra — 30-slot last-seen array (excluding the output)
import java.util.Arrays;

public class Solution {
    public int[] smallestSubarrays(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        int[] last = new int[30];
        Arrays.fill(last, -1); // -1 means "none"

        for (int i = n - 1; i >= 0; i--) {
            // write i for each position where this number has a 1
            for (int bit = 0; bit < 30; bit++) {
                if ((nums[i] & (1 << bit)) != 0) {
                    last[bit] = i;
                }
            }

            // Find the largest index
            int largest = i;
            for (int bit = 0; bit < 30; bit++) {
                largest = Math.max(largest, last[bit]);
            }

            answer[i] = largest - i + 1;
        }

        return answer;
    }
}
