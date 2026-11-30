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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null || head.next == null)return head;
        ListNode dummy = new ListNode(1, head);
        ListNode temp = dummy;
        int position = 0;
        for(int i = 0; i < left-1; i++) {
            temp = temp.next;
        }
        ListNode fronttail = temp;
        ListNode midhead = temp.next;
        for(int i = left-1; i < right; i++) {
            temp = temp.next;
        }
        ListNode midtail = temp;
        ListNode tailhead = temp.next;


        fronttail.next = null;
        midtail.next = null;

        ListNode prev = null;
        ListNode cur = midhead;
        while(cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        fronttail.next = prev;
        midhead.next = tailhead;
        return dummy.next;
    }
}