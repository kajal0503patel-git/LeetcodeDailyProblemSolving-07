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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);  // placeholder start
        ListNode tail = dummy;              // last node of merged list

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;          // attach smaller node
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;               // move tail forward
        }

        // At most one list still has nodes; attach the rest directly
        tail.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }
}