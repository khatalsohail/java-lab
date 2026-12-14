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

    static void printForward(Node head) {
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.val + (temp.next != null ? " <-> " : ""));
        }
        System.out.println();
    }

    static void printBackward(Node head) {
        if (head == null) return;

        Node temp = head;
        while (temp.next != null) temp = temp.next;

        for (; temp != null; temp = temp.prev) {
            System.out.print(temp.val + (temp.prev != null ? " <-> " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = createDLL();

        System.out.print("Forward:  ");
        printForward(head);

        System.out.print("Backward: ");
        printBackward(head);
    }
}