/*
 * 160. Intersection of Two Linked Lists (Easy)
 * Pattern: two pointers length sync (switch heads to equalise path length)
 * Time: O(m + n)  Space: O(1) extra
 */
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        ListNode a = headA;
        ListNode b = headB;
        // Each pointer walks its own list, then the other list.
        // Both cover m + n nodes, so they meet at the intersection
        // node if one exists, otherwise both reach null together.
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }
}
