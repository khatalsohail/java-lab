import java.util.Scanner;

public class java8 {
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

    static boolean isPalindrome() {
        if (head == null) {
            return true;
        }
        Node left = head;
        Node right = tail;
        while (left != right && right.next != left) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.prev;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            insertAtEnd(sc.nextInt());
        }
        System.out.println(isPalindrome() ? "Yes" : "No");
        sc.close();
    }
}