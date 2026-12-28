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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int val = (l1.val + l2.val) / 10;
        int sum = (l1.val + l2.val) % 10;
        ListNode dummy = new ListNode(sum);
        ListNode temp = dummy;
        l1 = l1.next;
        l2 = l2.next;
        while(l1!=null && l2!=null){
            sum = (l1.val + l2.val + val) % 10;
            val = (l1.val + l2.val + val) / 10;
            temp.next = new ListNode(sum);
            l1 = l1.next;
            l2 = l2.next;
            temp = temp.next;
        }
        while(l1 != null){
            sum = (l1.val + val) % 10;
            val = (l1.val + val) / 10;
            temp.next = new ListNode(sum);
            l1 = l1.next;
            temp = temp.next;
        }
        while(l2 != null){
            sum = (l2.val + val) % 10;
            val = (l2.val + val) / 10;
            temp.next = new ListNode(sum);
            l2 = l2.next;
            temp = temp.next;
        }
        if(val != 0) temp.next = new ListNode(val);
        return dummy;
    }
}