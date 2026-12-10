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
    public ListNode partition(ListNode head, int x) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode temp = head;
        ListNode small = new ListNode(-1);
        ListNode starting = small;
        ListNode large = new ListNode(-1);
        ListNode attachement = large;
        while(temp != null){
            if(temp.val < x){
                small.next = temp;
                small = small.next;
            }
            else{
                large.next = temp;
                large = large.next;
            }
            temp = temp.next;
        }
        large.next = null;
        small.next = attachement.next;
        return starting.next;
    }
}