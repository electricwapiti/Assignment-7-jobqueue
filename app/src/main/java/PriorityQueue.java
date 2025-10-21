
public class PriorityQueue<T extends Comparable<T>> {
    private MaxHeap<T> heap;

    public PriorityQueue() {
        heap = new MaxHeap<>();
    }

    public void enqueue(T element) {
        heap.insert(element);
    }

    public T dequeue() {
        return heap.remove();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }
}
