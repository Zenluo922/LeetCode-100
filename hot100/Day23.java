package hot100;

public class Day23 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast!= null && fast.next != null){
            slow =slow.next;
            fast = fast.next.next;
            if(slow == fast){
                ListNode index = head;
                while(index!=slow){
                    index = index.next;//a=c+(n−1)(b+c),b+c为一圈，从相遇点到入环点的距离加上 n−1 圈的环长，恰好等于从链表头部到入环点的距离。
                    slow = slow.next;
                }
                return index;
            }
        }
        return null;
    }
}
