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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null || k==1){
            return head;

        }
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode prev=dummy;
        while(true){
            ListNode kth = prev;

            for(int i = 0; i < k; i++) {
                kth = kth.next;

                if(kth == null)
                    return dummy.next;
            }

            ListNode curr = prev.next;
            ListNode nextGroup = kth.next;

            // Reverse k nodes
            ListNode p = nextGroup;

            while(curr != nextGroup) {
                ListNode next = curr.next;
                curr.next = p;
                p = curr;
                curr = next;
            }

            // Connect
            ListNode temp = prev.next;
            prev.next = kth;
            prev = temp;
        }
    }
}