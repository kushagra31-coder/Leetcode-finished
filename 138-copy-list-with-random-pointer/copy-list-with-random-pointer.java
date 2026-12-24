// 138. Copy List with Random Pointer (Medium)
// Pattern: interleaving (hashmap-free deep copy) — insert each copy directly
//          after its original, so a node's copy is always node.next. Then the
//          copy's random pointer is original.random.next, and finally the two
//          lists are unzipped apart.
// Time: O(n)   Space: O(1) extra (besides the copied list)
/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/
class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // 1) Interleave: A -> A' -> B -> B' -> ...
        for (Node curr = head; curr != null; ) {
            Node copy = new Node(curr.val);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }

        // 2) Wire each copy's random pointer via the original's random copy.
        for (Node curr = head; curr != null; curr = curr.next.next) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
        }

        // 3) Unzip the original and copied lists.
        Node copyHead = head.next;
        for (Node curr = head; curr != null; ) {
            Node copy = curr.next;
            curr.next = copy.next;
            copy.next = (copy.next != null) ? copy.next.next : null;
            curr = curr.next;
        }
        return copyHead;
    }
}
