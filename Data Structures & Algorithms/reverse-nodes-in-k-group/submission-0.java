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
    public ListNode reverse(ListNode head, ListNode breakpoint) {
        ListNode cur = head;
        ListNode p = breakpoint;

        while (cur != null && cur != breakpoint) {
            ListNode temp = cur.next;
            cur.next = p;
            p = cur;
            cur = temp;
        }

        return p; // Returns the new head of the reversed group
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1)
            return head;
        ListNode start = new ListNode(-1);
        start.next = head;

        ListNode prevGroupTail = start;
        ListNode groupHead = head;
        ListNode cur = head;

        int count = 0;
        while (cur != null) {
            count++;
            ListNode nextNode = cur.next; // Save next node before cur.next gets reversed
            if (count % k == 0) {
                // Reverse from groupHead up to nextNode; returns new head of this group
                ListNode newGroupHead = reverse(groupHead, nextNode);

                // Connect previous group's tail to this group's new head
                prevGroupTail.next = newGroupHead;
                // groupHead is now the tail of this reversed group
                prevGroupTail = groupHead;
                groupHead = nextNode;
            }
            cur = nextNode;
        }

        return start.next;
    }
}
