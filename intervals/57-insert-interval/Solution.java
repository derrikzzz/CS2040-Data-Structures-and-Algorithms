// intervals is sorted and non-overlapping, so it splits into 3 runs:
// ends before newInterval | overlaps newInterval | starts after newInterval.
// Time: O(n) — one pass over the intervals
// Space: O(n) — the output list
import java.util.ArrayList;
import java.util.List;

public class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> merged = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        // 1. ends before newInterval starts: no overlap, copy as is
        while (i < n && intervals[i][1] < newInterval[0]) {
            merged.add(intervals[i]);
            i++;
        }

        // 2. starts before newInterval ends: overlaps, so absorb it (earliest start, latest end)
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }

        merged.add(newInterval);

        // 3. the rest start after newInterval ends: copy as is
        for (int j = i; j < n; j++) {
            merged.add(intervals[j]);
        }

        return merged.toArray(new int[merged.size()][]);
    }
}
