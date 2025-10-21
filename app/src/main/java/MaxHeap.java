
public class MaxHeap<T extends Comparable<T>> {
    private T[] heap;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public MaxHeap() {
        heap = (T[]) new Comparable[DEFAULT_CAPACITY];
        size = 0;
    }

    private void ensureCapacity() {
        if (size == heap.length) {
            @SuppressWarnings("unchecked")
            T[] newHeap = (T[]) new Comparable[heap.length * 2];
            System.arraycopy(heap, 0, newHeap, 0, heap.length);
            heap = newHeap;
        }
    }

    public void insert(T element) {
        ensureCapacity();
        heap[size] = element;
        siftUp(size++);
    }

    public T remove() {
        if (size == 0) return null;
        T max = heap[0];
        heap[0] = heap[--size];
        heap[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return max;
    }

    private void siftUp(int index) {
        T temp = heap[index];
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent].compareTo(temp) >= 0) break;
            heap[index] = heap[parent];
            index = parent;
        }
        heap[index] = temp;
    }

    private void siftDown(int index) {
        int half = size >>> 1;
        T element = heap[index];
        while (index < half) {
            int child = (index << 1) + 1;
            T c = heap[child];
            int right = child + 1;
            if (right < size && heap[right].compareTo(c) > 0) {
                child = right;
                c = heap[child];
            }
            if (element.compareTo(c) >= 0) break;
            heap[index] = c;
            index = child;
        }
        heap[index] = element;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
