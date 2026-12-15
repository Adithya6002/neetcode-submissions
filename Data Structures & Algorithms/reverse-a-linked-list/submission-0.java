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
    public ListNode reverseList(ListNode head) {
        Stack<Integer> st=new Stack<>();
        ListNode f=head;
        while(f!=null){
            st.push(f.val);
            f=f.next;
        }
        f=head;
        while(f!=null){
            f.val=st.pop();
            f=f.next;
        }
        return head;
    }
}
