class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode left = dummy;
        ListNode right = head;

        // move right n steps ahead
        while (n > 0 && right != null) {
            right = right.next;
            n--;
        }

        // move both until right falls off the end
        while (right != null) {
            left = left.next;
            right = right.next;
        }

        // left is just before the node to remove
        left.next = left.next.next;
        return dummy.next;
    }
}