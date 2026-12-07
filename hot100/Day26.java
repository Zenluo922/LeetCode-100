package hot100;

public class Day26 {
public class ListNode {
   int val;
   ListNode next;
   ListNode() {}
   ListNode(int val) { this.val = val; }
   ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

    class Solution {
        public ListNode sortList(ListNode head) {

            // 1. 递归终止条件
            // 如果链表为空，或者只有一个节点，就不需要排序
            if (head == null || head.next == null) {
                return head;
            }

            // 2. 使用快慢指针寻找链表中点
            ListNode slow = head;
            ListNode fast = head;
            ListNode pre = null;

            while (fast != null && fast.next != null) {

                // 保存 slow 的前一个节点
                pre = slow;

                // slow 每次走一步
                slow = slow.next;

                // fast 每次走两步
                fast = fast.next.next;
            }

            // 3. 从中间断开链表
            // pre 是左半部分的最后一个节点
            pre.next = null;

            // 4. 递归排序左半部分
            ListNode left = sortList(head);

            // 5. 递归排序右半部分
            ListNode right = sortList(slow);

            // 6. 合并两个已经排好序的链表
            return merge(left, right);
        }

        // 合并两个有序链表
        private ListNode merge(ListNode l1, ListNode l2) {

            // 创建虚拟头节点，方便操作
            ListNode dummy = new ListNode(-1);

            // cur 用来连接新链表
            ListNode cur = dummy;

            // 两个链表都不为空时，比较节点大小
            while (l1 != null && l2 != null) {

                if (l1.val <= l2.val) {

                    // l1 的值较小，接到新链表后面
                    cur.next = l1;

                    // l1 向后移动
                    l1 = l1.next;

                } else {

                    // l2 的值较小，接到新链表后面
                    cur.next = l2;

                    // l2 向后移动
                    l2 = l2.next;
                }

                // cur 向后移动，准备连接下一个节点
                cur = cur.next;
            }

            // 如果 l1 还有剩余节点，直接接到后面
            if (l1 != null) {
                cur.next = l1;
            }

            // 如果 l2 还有剩余节点，直接接到后面
            if (l2 != null) {
                cur.next = l2;
            }

            // 返回真正的头节点（跳过虚拟头节点）
            return dummy.next;
        }
    }

}
