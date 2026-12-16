import java.util.Scanner;

public class java3 {
    static class Node {
        int data;
        Node prev, next;
        Node(int data) { this.data = data; }
    }

    static Node head, tail;

    static void insertAtEnd(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
            return;
        }
        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    static void insertAfter(int index, int value) {
        Node cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }

        Node node = new Node(value);
        node.prev = cur;
        node.next = cur.next;

        if (cur.next != null) {
            cur.next.prev = node;
        } else {
            tail = node;
        }
        cur.next = node;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            insertAtEnd(sc.nextInt());
        }
        int x = sc.nextInt();
        int p = sc.nextInt();

        insertAfter(p, x);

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