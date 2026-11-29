package Day28;

import java.util.ArrayList;
import java.util.NoSuchElementException;

class MinHeap {

    private ArrayList<Integer> heap = new ArrayList<>();

    // Insert a new element
    public void insert(int data) {

        heap.add(data);//add the data in last position: O(1)

        heapifyUp(heap.size() - 1);//from the index where last data was inserted : log(n)
    }

    // Restore heap property from bottom to top
    private void heapifyUp(int index) {

        if (index == 0) {

            return;
        }

        int parent = (index - 1) / 2;

        if (heap.get(index) < heap.get(parent)) {

            swap(index, parent);

            heapifyUp(parent);
        }
    }

    // Delete the minimum element
    public int delete() {

        if (heap.isEmpty()) {

            throw new NoSuchElementException("Heap is empty");
        }

        int root = heap.get(0);//store the root data

        int lastValue = heap.remove(heap.size() - 1);//deleting the last node data from array list

        if (!heap.isEmpty()) {

            heap.set(0, lastValue);//last value is getting is replaced at the 0 position

            heapifyDown(0);
        }

        return root;
    }

    // Restore heap property from top to bottom
    private void heapifyDown(int index) {

        int smallest = index;

        int left = 2 * index + 1;

        int right = 2 * index + 2;

        if (left < heap.size() && heap.get(left) < heap.get(smallest)) {
            smallest = left;
        }
        if (right < heap.size() && heap.get(right) < heap.get(smallest)) {
            smallest = right;
        }

        if (smallest != index) {

            swap(index, smallest);

            heapifyDown(smallest);
        }
    }

    // Build heap from an unsorted array
    public void buildHeap(int[] arr) {

        heap.clear();

        for (int data : arr) {

            heap.add(data);
        }

        for (int i = heap.size() / 2 - 1; i >= 0; i--) {

            heapifyDown(i);
        }
    }

    // Return the minimum element
    public int peek() {

        if (heap.isEmpty()) {

            throw new NoSuchElementException("Heap is empty");
        }

        return heap.get(0);
    }

    // Return the number of elements
    public int size() {

        return heap.size();
    }

    // Check whether the heap is empty
    public boolean isEmpty() {

        return heap.isEmpty();
    }

    // Swap two elements
    private void swap(int i, int j) {

        int temp = heap.get(i);

        heap.set(i, heap.get(j));

        heap.set(j, temp);
    }

    // Display the heap
    public void display() {

        System.out.println(heap);
    }

    public static void main(String[] args) {

        MinHeap heap = new MinHeap();

        heap.insert(30);
        heap.insert(10);
        heap.insert(50);
        heap.insert(20);
        heap.insert(5);

        heap.display();

        System.out.println("Minimum: " + heap.peek());

        System.out.println("Deleted: " + heap.delete());

        heap.display();
    }
}

class CustomPriorityQueue {

    private MinHeap heap = new MinHeap();

    public void offer(int data) {

        heap.insert(data);
    }

    public int poll() {

        return heap.delete();
    }

    public int peek() {

        return heap.peek();
    }

    public int size() {

        return heap.size();
    }

    public boolean isEmpty() {

        return heap.isEmpty();
    }

    public static void main(String[] args) {

        CustomPriorityQueue pq = new CustomPriorityQueue();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());
        }
    }
}