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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int length = 0;
        ListNode temp = head;
        ListNode curr = head;
        ListNode curr1 = head;
        while(temp != null){
            temp = temp.next;
            length++;
        }
        if(length == n) return head.next;
        int val = length - n;
        if(n == 1){
            while( curr1.next.next != null){
                curr1 = curr1.next;
            }
            curr1.next = null;
            return head;
        }
        while(curr != null){
            val--;
            if(val==0){
                curr.next = curr.next.next;
            }
            curr = curr.next;
        }
        return head;
    }
}