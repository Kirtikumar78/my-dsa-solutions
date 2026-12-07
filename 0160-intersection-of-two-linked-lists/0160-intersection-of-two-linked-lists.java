/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a=headA;
        ListNode b=headB;
        while(a!=null && b!=null){
            a=a.next;
            b=b.next;
        }
        if(a==null){
            int bExtra=0;
            while(b!=null){
                bExtra++;
                b=b.next;
            }
            while(bExtra>0){
                headB=headB.next;
                bExtra--;
            }
        }
        else{
            int aExtra=0;
            while(a!=null){
                aExtra++;
                a=a.next;
            }
           while(aExtra>0){
                headA=headA.next;
                aExtra--;
            }
        }

        while(headA !=null && headB!=null){
            if(headA== headB){
                return headA;
            }
            else{
                headA=headA.next;
                headB=headB.next;

            }
        }
        return null;
    }
}