class Node {
    int val;
    Node prev, next;
}

public class java1 {
    static Node createDLL() {
        Node head = null, prev = null;
        for (int i = 1; i < 5; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;

            if (head == null) {
                head = newNode;
            } else {
                prev.next = newNode;
                newNode.prev = prev;
            }
            prev = newNode;
        }
        return head;
    }

    public static void main(String[] args) {
        for (Node cur = createDLL(); cur != null; cur = cur.next) {
            System.out.print(cur.val + " ");
        }
    }
}