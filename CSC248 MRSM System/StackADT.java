
public class StackADT<T> {

    private class Node {
        T data;
        Node next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; // top of stack

    // Constructor
    public StackADT() {
        top = null;
    }

    // Push: add element to top
    public void push(T data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    // Pop: remove and return top element
    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        T data = top.data;
        top = top.next;
        return data;
    }

    // Peek: view top element without removing
    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return top.data;
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == null;
    }

    // Traverse: display all elements in stack
    public void traverse() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        Node current = top;
        System.out.println("\nStack Contents:");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    // Get size of stack
    public int size() {
        int count = 0;
        Node current = top;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Clear stack
    public void clear() {
        top = null;
    }
}