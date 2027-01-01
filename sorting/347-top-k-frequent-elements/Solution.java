// Time: O(n) — count in one pass, bucket each distinct number once, scan n + 1 buckets
// Space: O(n) — the count map and the buckets
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: count each number
        Map<Integer, Integer> countByNumber = new HashMap<>();
        for (int num : nums) {
            int currentCount = countByNumber.getOrDefault(num, 0);
            countByNumber.put(num, currentCount + 1);
        }

        // Step 2: create empty buckets for frequencies 0 to n
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        // Step 3: put each number in the bucket for its frequency
        for (int num : countByNumber.keySet()) {
            int frequency = countByNumber.get(num);
            buckets.get(frequency).add(num);
        }

        // Step 4: collect from the highest frequency down
        int[] result = new int[k];
        int resultIndex = 0;
        for (int frequency = nums.length; frequency >= 1; frequency--) {
            for (int num : buckets.get(frequency)) {
                if (resultIndex == k) {
                    return result;
                }
                result[resultIndex] = num;
                resultIndex++;
            }
        }
        return result;
    }
}