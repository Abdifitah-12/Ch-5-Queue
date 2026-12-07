public class LinkedQueue<T> {
    private int count;
    private LinearNode<T> head, tail;

    public LinkedQueue() {
        count = 0;
        head = tail = null;
    }

    // Add an element at the rear
    public void enqueue(T element) {
        LinearNode<T> node = new LinearNode<>(element);
        if (isEmpty())
            head = node;
        else
            tail.setNext(node);
        tail = node;
        count++;
    }

    // Remove and return the element at the front
    public T dequeue() {
        if (isEmpty())
            throw new RuntimeException("Queue is empty");
        T result = head.getElement();
        head = head.getNext();
        count--;
        if (isEmpty())
            tail = null;
        return result;
    }

    // Look at the front element (does not remove it)
    public T first() {
        if (isEmpty())
            throw new RuntimeException("Queue is empty");
        return head.getElement();
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        LinearNode<T> current = head;
        while (current != null) {
            System.out.print(current.getElement() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}
