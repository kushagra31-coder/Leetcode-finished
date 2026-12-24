// 25. Reverse Nodes in k-Group (Hard)
// Pattern: linked list pointers — walk ahead k nodes to confirm a full group
//          exists, reverse that group in place, then stitch it between the
//          previous group's tail and the next group's head. A leftover group
//          shorter than k is left as-is.
// Time: O(n)   Space: O(1)
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0, head);
        ListNode groupPrev = dummy; // tail of the already-processed part

        while (true) {
            // Find the kth node of the next group; stop if fewer than k remain.
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null) {
                break;
            }
            ListNode groupNext = kth.next; // first node after this group

            // Reverse the group [groupPrev.next .. kth] in place.
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            // kth is now the group head, the old head is its tail.
            ListNode oldHead = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = oldHead;
        }
        return dummy.next;
    }
}
