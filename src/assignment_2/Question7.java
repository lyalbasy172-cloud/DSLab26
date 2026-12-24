package assignment_2;

// Question 7: Write a function to search for element in singly linked list and return its position
public class Question7 {

    public static int search(Node head, int key) {
        Node temp = head;
        int position = 0;
        while (temp != null) {
            if (temp.data == key) {
                return position;
            }
            temp = temp.next;
            position++;
        }
        return -1;
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);

        System.out.print("List: ");
        Node.printList(head);
        System.out.println("Position of 20 is: " + search(head, 20));
        System.out.println("Position of 50 is: " + search(head, 50));
    }
}