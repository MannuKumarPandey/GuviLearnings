package Day28;

public class HeapRepresentationInArray {
    public static void main(String[] args) {

        int[] heap = {10, 20, 30, 40, 50, 60, 70};

        int index = 1;

        int parent = (index - 1) / 2;
        int left = 2 * index + 1;
        int right = 2 * index + 2;

        System.out.println("Current Node: " + heap[index]);

        System.out.println("Parent: " + heap[parent]);

        System.out.println("Left Child: " + heap[left]);

        System.out.println("Right Child: " + heap[right]);
    }
}
