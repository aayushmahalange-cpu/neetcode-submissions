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
    
    public void reorderList(ListNode head) {
        // lets find mid 
        ListNode slow=head;
        ListNode fast=head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode prev=null;
        ListNode curr=slow.next;
        slow.next=null;
        ListNode next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode head2=prev;
        ListNode temp1=head;
        ListNode temp2=head2;
        while(temp1!=null && temp2!=null){
            next=temp1.next;
            temp1.next=temp2;
            temp1=next;
            next=temp2.next;
            temp2.next=temp1;
            temp2=next;
        }
    }
}
