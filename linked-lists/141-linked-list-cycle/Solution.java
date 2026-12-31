// Floyd's tortoise and hare: slow moves 1 step, fast moves 2. With no cycle, fast reaches
// the end. With a cycle, both end up looping inside it, and fast closes the gap to slow by
// 1 node per step, so it can't jump past slow and they must land on the same node.
// Time: O(n) — slow enters the cycle within n steps, and fast catches it within one lap
// Space: O(1) — two pointers, no visited set
public class Solution {
    class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
    boolean hasCycle(ListNode head) {

        ListNode fast = head;
        ListNode slow = head;

        // fast is the only pointer that can hit null; check fast.next too, since fast jumps 2
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            // compare node references, not values: different nodes can hold the same val
            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}