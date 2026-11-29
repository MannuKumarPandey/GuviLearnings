package Day28;

import java.util.ArrayList;
import java.util.NoSuchElementException;

class MaxHeap {

    private ArrayList<Integer> heap = new ArrayList<>();

    // Insert a new element
    public void insert(int data) {

        heap.add(data);

        heapifyUp(heap.size() - 1);
    }

    // Restore heap property from bottom to top
    private void heapifyUp(int index) {

        if (index == 0) {

            return;
        }

        int parent = (index - 1) / 2;

        if (heap.get(index) > heap.get(parent)) {

            swap(index, parent);

            heapifyUp(parent);
        }
    }

    // Delete the maximum element
    public int delete() {

        if (heap.isEmpty()) {

            throw new NoSuchElementException("Heap is empty");
        }

        int root = heap.get(0);

        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, last);

            heapifyDown(0);
        }

        return root;
    }

    // Restore heap property from top to bottom
    private void heapifyDown(int index) {

        int largest = index;

        int left = 2 * index + 1;

        int right = 2 * index + 2;

        if (left < heap.size() &&
                heap.get(left) > heap.get(largest)) {

            largest = left;
        }

        if (right < heap.size() &&
                heap.get(right) > heap.get(largest)) {

            largest = right;
        }

        if (largest != index) {

            swap(index, largest);

            heapifyDown(largest);
        }
    }

    // Build Max Heap
    public void buildHeap(int[] arr) {

        heap.clear();

        for (int data : arr) {

            heap.add(data);
        }

        for (int i = heap.size() / 2 - 1; i >= 0; i--) {

            heapifyDown(i);
        }
    }

    // Return maximum element
    public int peek() {

        if (heap.isEmpty()) {

            throw new NoSuchElementException("Heap is empty");
        }

        return heap.get(0);
    }

    public int size() {

        return heap.size();
    }

    public boolean isEmpty() {

        return heap.isEmpty();
    }

    private void swap(int i, int j) {

        int temp = heap.get(i);

        heap.set(i, heap.get(j));

        heap.set(j, temp);
    }

    public void display() {

        System.out.println(heap);
    }

    public static void main(String[] args) {

        MaxHeap heap = new MaxHeap();

        heap.insert(10);
        heap.insert(50);
        heap.insert(20);
        heap.insert(40);
        heap.insert(60);

        heap.display();

        System.out.println("Maximum: " + heap.peek());

        System.out.println("Deleted: " + heap.delete());

        heap.display();
    }
}
