import java.util.Scanner;

public class java2 {
    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    static Node head, tail;

    static void insertAtBeginning(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
            return;
        }
        node.next = head;
        head.prev = node;
        head = node;
    }

    static void insertAtEnd(int value) {
        Node node = new Node(value);
        if (tail == null) {
            head = tail = node;
            return;
        }
        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            insertAtEnd(sc.nextInt());
        }
        int x = sc.nextInt();
        int y = sc.nextInt();

        insertAtBeginning(x);
        insertAtEnd(y);

        for (Node cur = head; cur != null; cur = cur.next) {
            System.out.print(cur.data + (cur.next != null ? " " : ""));
        }
        System.out.println();

        for (Node cur = tail; cur != null; cur = cur.prev) {
            System.out.print(cur.data + (cur.prev != null ? " " : ""));
        }
        System.out.println();
        sc.close();
    }
}