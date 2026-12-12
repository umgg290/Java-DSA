import java.util.*;

public class MiddleNode {
    public static class Node {
        public int val;
        public Node next;
        public Node(int val) { this.val = val; }
    }

    public static Node solve(Node head) {
        Node slow=head,fast=head;
        while(fast!=null && fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
