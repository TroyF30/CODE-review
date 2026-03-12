public class MyPriorityQueue extends MaxHeap implements PriorityQueueInterface{

    @Override
    public void enqueue(Task task) {
       insert(task);
    }

    @Override
    public Task dequeue() {
        return extractMax();
    }

    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override
public void update(int timeToIncrementPriority, int maxPriority) {
    for (int i = 0; i < size; i++) {
        heap[i].incrementWaitingTime();

        if (heap[i].getWaitingTime() >= timeToIncrementPriority) {
            int newPriority = heap[i].getPriority() + 1;
            if (newPriority > maxPriority) {
                newPriority = maxPriority;
            }
            heap[i].setPriority(newPriority);
            heap[i].resetWaitingTime();
        }
    }
    
    buildMaxHeap(); 

    }
    
}
