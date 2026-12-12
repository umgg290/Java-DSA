import java.util.*;

public class ReverseLinkedList {
    public static class Node {
        public int val;
        public Node next;
        public Node(int val) { this.val = val; }
    }

    public static Node solve(Node head) {
        Node prev=null;
        while(head!=null) {
            Node next=head.next;
            head.next=prev;
            prev=head;
            head=next;
        }
        return prev;
    }
}
