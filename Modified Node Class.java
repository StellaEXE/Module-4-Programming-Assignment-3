public class Node<E> {
    E element;
    Node<E> next;
    Node<E> previous; // New field for previous node

    public Node(E e) {
        element = e;
    }
}