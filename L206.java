import java.util.List;

public class L206 {
    /**
     * 206. Reverse Linked List
     * Given the head of a singly linked list, reverse the list, and return the reversed list.
     *
     *
     *
     * Example 1:
     *
     *
     * Input: head = [1,2,3,4,5]
     * Output: [5,4,3,2,1]
     * Example 2:
     *
     *
     * Input: head = [1,2]
     * Output: [2,1]
     * Example 3:
     *
     * Input: head = []
     * Output: []
     *
     *
     * Constraints:
     *
     * The number of nodes in the list is the range [0, 5000].
     * -5000 <= Node.val <= 5000
     *
     * Follow up: A linked list can be reversed either iteratively or recursively. Could you implement both?
     * */

    static void main() {
        ListNode head = new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(4,new ListNode(5)))));
        System.out.println(reverseList(head));
    }

    public static ListNode reverseList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode dmp = null;
        ListNode cur = head;
        while(cur != null){
            ListNode tmp= cur.next;
            cur.next = dmp;
            dmp = cur;
            cur = tmp;
        }
        cur= dmp;
        return  cur;
    }
}
