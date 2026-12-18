package smarttaskmanager;

public class TaskLinkedList {

    private Node head;

    // Add
    public void add(Task task) {

        Node newNode = new Node(task);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // Display
    public void display() {

        if (head == null) {
            System.out.println("No tasks found.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Search
    public Task search(int id) {

        Node current = head;

        while (current != null) {

            if (current.data.getId() == id) {
                return current.data;
            }

            current = current.next;
        }

        return null;
    }

    // Update
    public boolean update(int id, String title,
                          String description,
                          String priority, String status) {

        Task task = search(id);

        if (task == null) {
            return false;
        }

        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setStatus(status);

        return true;
    }

    // Delete
    public boolean delete(int id) {

        if (head == null) {
            return false;
        }

        if (head.data.getId() == id) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {

            if (current.next.data.getId() == id) {
                current.next = current.next.next;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Sort by priority
    public void sortByPriority() {

        if (head == null) {
            return;
        }

        for (Node i = head; i != null; i = i.next) {

            for (Node j = i.next; j != null; j = j.next) {

                if (priorityValue(i.data.getPriority())
                        > priorityValue(j.data.getPriority())) {

                    Task temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }
            }
        }
    }

    private int priorityValue(String priority) {

        if (priority.equalsIgnoreCase("High")) {
            return 1;
        }

        if (priority.equalsIgnoreCase("Medium")) {
            return 2;
        }

        return 3;
    }
}