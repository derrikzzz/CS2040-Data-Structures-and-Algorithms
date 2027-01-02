// Both arrays are sorted, so think of each nums1[nums1Index] as a row of pairs
// (nums1[nums1Index], nums2[0..]), each row sorted by sum. Like merging sorted lists: seed the
// heap with each row's first pair, pop the smallest, then push the next pair from the same row.
// Time: O((n1 + k) log n1) — n1 seeds, then k pops, each with at most one push; heap size <= n1
// Space: O(n1) — one heap entry per row (the k-pair result not counted)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        // entries are {sum, nums1Index, nums2Index}, ordered by sum
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        List<List<Integer>> result = new ArrayList<>();

        // the smallest pair in each row pairs nums1[nums1Index] with nums2[0]
        for (int nums1Index = 0; nums1Index < nums1.length; nums1Index++) {
            minHeap.offer(new int[]{nums1[nums1Index] + nums2[0], nums1Index, 0});
        }

        while (!minHeap.isEmpty() && result.size() < k) {
            int[] current = minHeap.poll();
            int nums1Index = current[1];
            int nums2Index = current[2];

            result.add(Arrays.asList(nums1[nums1Index], nums2[nums2Index]));

            // the only new candidate is the next pair in the same row
            if (nums2Index + 1 < nums2.length) {
                minHeap.offer(new int[]{nums1[nums1Index] + nums2[nums2Index + 1], nums1Index, nums2Index + 1});
            }
        }

        return result;
    }
}
