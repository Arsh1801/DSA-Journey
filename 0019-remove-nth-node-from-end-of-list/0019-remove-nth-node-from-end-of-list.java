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
        int count = 0;
        ListNode curr = head;
        while(curr != null){
            count++;
            curr = curr.next;
        }
        int jumps = count - n;
        ListNode traverse = new ListNode(0);
        traverse.next = head;
        ListNode previous = traverse;
        while(jumps>0){
            previous = previous.next;
            jumps--;
        }
        previous.next = previous.next.next;
        return traverse.next;
    }
}