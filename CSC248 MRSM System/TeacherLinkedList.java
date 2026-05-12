public class TeacherLinkedList {
    //a) Define LinkedList ADT with all the necessary methods
    private Node head;

    private class Node {
        Teacher data;
        Node next;

        public Node(Teacher data) {
            this.data = data;
            this.next = null;
        }
    }

    public TeacherLinkedList() {
        head = null;
    }

    public void insert(Teacher t) {
        Node newNode = new Node(t);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null)
            current = current.next;
        current.next = newNode;
    }

    public boolean remove(String teacherID) {
        if (head == null) return false;

        if (head.data.getTeacherID().equals(teacherID)) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.getTeacherID().equals(teacherID)) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Teacher search(String teacherID) {
        Node current = head;
        while (current != null) {
            if (current.data.getTeacherID().equals(teacherID))
                return current.data;
            current = current.next;
        }
        return null;
    }

    public void traverse() {
        if (head == null) {
            System.out.println("No teachers found.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}