class Solution {
    public ListNode detectCycle(ListNode head) {

        if (head == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;          // moves 1 step
            fast = fast.next.next;     // moves 2 steps

            if (slow == fast) {        // cycle detected
                break;
            }
        }

        // If no cycle
        if (fast == null || fast.next == null) {
            return null;
        }

        // Step 2: Find cycle start
        slow = head;                  // move slow to head

        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        // Both pointers meet at cycle start
        return slow;
    }
}
