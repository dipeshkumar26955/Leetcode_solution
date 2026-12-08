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
    public ListNode oddEvenList(ListNode head) {
        // if(head == null){
        //     return null;
        // }
        // if(head.next == null){
        //     return head;
        // }
        // ListNode odd = head;
        // ListNode even = head.next;
        // ListNode evenhead = even;
        // ListNode temp = head.next;
        // while(temp != null && temp.next != null && temp.next.next != null){
        //     odd.next = temp.next;
        //     even.next = temp.next.next;
        //     temp = temp.next.next;
        //     odd = odd.next;
        //     even = even.next;
        // }
        // even.next = odd;
        // return evenhead;

        if (head == null || head.next == null) {
            return head;
        }
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}