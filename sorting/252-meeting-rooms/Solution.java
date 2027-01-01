// Sort by start time; then any overlap must show up between neighbours, so compare each
// meeting's start with the previous meeting's end.
// Time: O(n log n) — the sort dominates; the overlap scan is O(n)
// Space: O(n) worst case — Java sorts object arrays like int[][] with TimSort, which can use a merge buffer
import java.util.Arrays;

public class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        // Integer.compare instead of a[0] - b[0]: subtraction can overflow on large or negative values
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 0 or 1 meetings: the loop doesn't run and we return true
        for (int i = 1; i < intervals.length; i++) {
            // strict <: a meeting may start exactly when the previous one ends
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }

        return true;
    }
}
