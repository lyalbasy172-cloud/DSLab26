package assignment_2;

// Question 9: Write a function to remove at specific position from singly linked list
public class Question9 {

    public static Node removeAtPosition(Node head, int position) {
        if (head == null) return null;
        if (position == 0) return head.next;

        Node temp = head;
        for (int i = 0; i < position - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        if (temp.next != null) {
            temp.next = temp.next.next;
        }
        return head;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);

        System.out.print("Before: ");
        Node.printList(head);

        head = removeAtPosition(head, 1); // remove 20

        System.out.print("After removing position 1: ");
        Node.printList(head);
    }
}