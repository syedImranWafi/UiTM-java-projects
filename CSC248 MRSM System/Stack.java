public class Stack<Teacher> {
    private Node<Teacher> top;

    public Stack() {
        top = null;
    }

    public void push(Teacher data) {
        Node<Teacher> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
    }

    public Teacher pop() {
        if (isEmpty()) {
            return null;
        }
        Teacher data = top.data;
        top = top.next;
        return data;
    }

    public Teacher peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }
}