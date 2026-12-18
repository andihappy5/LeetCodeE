public class ListNode {
    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }

    ListNode(int x,ListNode a) {
        val = x;
        next = a;
    }
}
