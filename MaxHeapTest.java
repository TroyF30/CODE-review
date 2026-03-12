import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class MaxHeapTest {

    // Checks if array is reverse sorted (largest → smallest)
    private boolean checkIfReverseSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

    @Test
    public void testIsEmptyTrue() {
        MaxHeap heap = new MaxHeap();
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testOneElementHeap() {
        MaxHeap heap = new MaxHeap();
        heap.insert(new Task(5, TaskInterface.TaskType.FEEDING, 0, "task"));
        assertFalse(heap.isEmpty());
    }

    @Test
    public void testMax() {
        MaxHeap heap = new MaxHeap();
        heap.insert(new Task(5, TaskInterface.TaskType.FEEDING, 0, "task1"));
        heap.insert(new Task(10, TaskInterface.TaskType.FARM_MAINTENANCE, 0, "task2"));

        assertEquals(10, heap.max().getPriority());
    }

    @Test
    public void testMaxOnEmpty() {
        MaxHeap heap = new MaxHeap();
        assertThrows(IllegalStateException.class, heap::max);
    }

    @Test
    public void testInsert() {
        MaxHeap heap = new MaxHeap();

        heap.insert(new Task(5, TaskInterface.TaskType.FEEDING, 0, "task1"));
        heap.insert(new Task(10, TaskInterface.TaskType.FARM_MAINTENANCE, 0, "task2"));

        assertEquals(10, heap.extractMax().getPriority());
        assertEquals(5, heap.extractMax().getPriority());
    }

    @Test
    public void testExtractOnEmpty() {
        MaxHeap heap = new MaxHeap();
        assertThrows(IllegalStateException.class, heap::extractMax);
    }

    @Test
    public void testExtractThreeElements() {
        MaxHeap heap = new MaxHeap();

        heap.insert(new Task(5, TaskInterface.TaskType.FEEDING, 0, "task1"));
        heap.insert(new Task(20, TaskInterface.TaskType.FORAGING, 0, "task2"));
        heap.insert(new Task(10, TaskInterface.TaskType.MINING, 0, "task3"));

        assertEquals(20, heap.extractMax().getPriority());
        assertEquals(10, heap.extractMax().getPriority());
        assertEquals(5, heap.extractMax().getPriority());
    }

    @Test
    public void testIncreaseKey() {
        MaxHeap heap = new MaxHeap();

        heap.insert(new Task(5, TaskInterface.TaskType.FEEDING, 0, "task1"));
        heap.insert(new Task(10, TaskInterface.TaskType.MINING, 0, "task2"));

        heap.increaseKey(1, 15);

        assertEquals(15, heap.extractMax().getPriority());
    }

    @Test
    public void testIncreaseKeyInvalid() {
        MaxHeap heap = new MaxHeap();

        heap.insert(new Task(10, TaskInterface.TaskType.FEEDING, 0, "task1"));

        assertThrows(IllegalArgumentException.class,
                () -> heap.increaseKey(0, 5));
    }

    @Test
    public void testInsertAscending() {
        int n = 50;
        MaxHeap heap = new MaxHeap();

        for (int i = 1; i <= n; i++) {
            heap.insert(new Task(i, TaskInterface.TaskType.FEEDING, 0, "task"));
        }

        int[] extracted = new int[n];
        for (int i = 0; i < n; i++) {
            extracted[i] = heap.extractMax().getPriority();
        }

        assertTrue(checkIfReverseSorted(extracted));
    }

    @Test
    public void testInsertDescending() {
        int n = 50;
        MaxHeap heap = new MaxHeap();

        for (int i = n; i >= 1; i--) {
            heap.insert(new Task(i, TaskInterface.TaskType.FEEDING, 0, "task"));
        }

        int[] extracted = new int[n];
        for (int i = 0; i < n; i++) {
            extracted[i] = heap.extractMax().getPriority();
        }

        assertTrue(checkIfReverseSorted(extracted));
    }

    @Test
    public void testInsertRandom() {
        int n = 50;
        MaxHeap heap = new MaxHeap();
        Random rand = new Random();

        for (int i = 0; i < n; i++) {
            heap.insert(new Task(rand.nextInt(100), TaskInterface.TaskType.FEEDING, 0, "task"));
        }

        int[] extracted = new int[n];
        for (int i = 0; i < n; i++) {
            extracted[i] = heap.extractMax().getPriority();
        }

        assertTrue(checkIfReverseSorted(extracted));
    }

    // Constructor (buildMaxHeap) Test

    @Test
    public void testConstructorBuildHeap() {
        Task[] tasks = {
                new Task(5, TaskInterface.TaskType.FEEDING, 0, "t1"),
                new Task(20, TaskInterface.TaskType.MINING, 0, "t2"),
                new Task(10, TaskInterface.TaskType.FISHING, 0, "t3")
        };

        MaxHeap heap = new MaxHeap(tasks);

        assertEquals(20, heap.extractMax().getPriority());
        assertEquals(10, heap.extractMax().getPriority());
        assertEquals(5, heap.extractMax().getPriority());
    }
}