public class MaxHeap {

    protected Task[] heap;
    protected int size;
    private int capacity;

    private static final int START_CAPACITY = 10;

    // Constructor (makes an empty array)
    public MaxHeap() {
        capacity = START_CAPACITY;
        heap = new Task[capacity];
        size = 0;

    }

    // OVERLOADED Constructor (makes an array with objects inside)
    public MaxHeap(Task[] tasks) {
        size = tasks.length;
        capacity = Math.max(START_CAPACITY, tasks.length);
        heap = new Task[capacity];

        for (int i = 0; i < size; i++) {
            heap[i] = tasks[i];
        }

        buildMaxHeap();
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Task max() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }
        return heap[0]; // heap at 0 is the max number, think about the example in class
    }

    public Task extractMax() {
        if (isEmpty()) {
            throw new IllegalStateException();
        }
        Task max = heap[0];
        heap[0] = heap[size - 1]; // sets the new heap max to the second max
        size--;

        heapify(0);

        return max;
    }

    public void insert(Task task) {
        if (size == capacity) {
            resize();
        }

        heap[size] = task;
        size++;

        int i = size - 1;

        // Move the inserted task up
        while (i > 0 && heap[i].compareTo(heap[parent(i)]) > 0) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public void increaseKey(int index, int newPriority) {

        if (newPriority < heap[index].getPriority()) {
            throw new IllegalArgumentException();
        }

        heap[index].setPriority(newPriority);

        while (index > 0 && heap[index].compareTo(heap[parent(index)]) > 0) {
            swap(index, parent(index));
            index = parent(index);
        }

    }

    // PRIVATE METHODS

    protected void buildMaxHeap() {
        for (int i = parent(size - 1); i >= 0; i--) {
            heapify(i);
        }
    }

    private void heapify(int i) {
        int left = left(i);
        int right = right(i);
        int largest = i;

        if (left < size &&
                heap[left].compareTo(heap[largest]) > 0) {
            largest = left;
        }

        if (right < size &&
                heap[right].compareTo(heap[largest]) > 0) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            heapify(largest);
        }

    }

    private void resize() { // make a new heap with double capacity
        capacity = capacity * 2;
        Task[] newHeap = new Task[capacity];

        for (int i = 0; i < size; i++) {
            newHeap[i] = heap[i];
        }

        heap = newHeap;
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int right(int i) {
        return 2 * i + 2;
    }

    private int left(int i) {
        return 2 * i + 1;
    }

    private void swap(int i, int j) {
        Task temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
}
