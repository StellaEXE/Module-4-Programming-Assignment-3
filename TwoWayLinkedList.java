import java.util.ListIterator;
import java.util.NoSuchElementException;

public class TwoWayLinkedList<E> implements MyList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    public TwoWayLinkedList() {
        // Constructor
    }

    // Implement all methods from MyList (add, remove, get, size, etc.)
    // ensuring proper handling of 'previous' pointers for all operations.
    // For example, in addFirst:
    public void addFirst(E e) {
        Node<E> newNode = new Node<>(e);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.previous = newNode; // Link previous
            head = newNode;
        }
        size++;
    }

    // ... other MyList methods ...

    @Override
    public ListIterator<E> listIterator() {
        return new TwoWayLinkedListIterator(0);
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return new TwoWayLinkedListIterator(index);
    }

    // Inner class for ListIterator implementation
    private class TwoWayLinkedListIterator implements ListIterator<E> {
        private Node<E> current;
        private int currentIndex;

        public TwoWayLinkedListIterator(int index) {
            if (index == 0) {
                current = head;
            } else if (index == size) {
                current = null; // Cursor at the end
            } else {
                current = head;
                for (int i = 0; i < index; i++) {
                    current = current.next;
                }
            }
            currentIndex = index;
        }

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E element = current.element;
            current = current.next;
            currentIndex++;
            return element;
        }

        @Override
        public boolean hasPrevious() {
            return currentIndex > 0;
        }

        @Override
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            if (current == null) { // If at the end, move from tail
                current = tail;
            } else {
                current = current.previous;
            }
            currentIndex--;
            return current.element;
        }

        // ... implement other ListIterator methods (nextIndex, previousIndex, remove,
        // set, add) ...
        // These methods will require careful handling of 'previous' and 'next'
        // pointers.
    }
}