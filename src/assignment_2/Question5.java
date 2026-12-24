package assignment_2;

// Question 5: Write a function to concatenate two linked lists
public class Question5 {

    public static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;
        Node temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head2;
        return head1;
    }

    public static void main(String[] args) {
        Node list1 = new Node(1);
        list1.next = new Node(2);
        list1.next.next = new Node(3);

        Node list2 = new Node(4);
        list2.next = new Node(5);

        Node result = concatenate(list1, list2);
        System.out.print("Concatenated List: ");
        Node.printList(result);
    }
}