package hot100;

public class Day25_1 {
public class ListNode {
   int val;
   ListNode next;
   ListNode() {}
   ListNode(int val) { this.val = val; }
   ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);// 创建虚拟头节点
        ListNode cur = dummy; // cur 用来操作结果链表

        int carry = 0;// 记录进位
        while(l1!=null||l2!=null||carry!=0){
            int x = (l1!=null)? l1.val:0;
            int y = (l2!=null)? l2.val:0;

            int sum = x+y+carry;
            carry = sum/10;
            cur.next = new ListNode(sum%10);// 创建新节点，存储当前位
            cur = cur.next;
            if(l1!=null){
                l1 = l1.next;
            }
            if(l2!=null){
                l2 = l2.next;
            }
        }
        return dummy.next;
    }
}
