package Day28;

import java.util.PriorityQueue;

class PriorityQueueAsMinHeap {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

       // PriorityQueue<Integer> pq1 = new PriorityQueue<>((a, b) -> Integer.compare(a, b));

        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(20);
        pq.add(50);

        System.out.println("Minimum: " + pq.peek());

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());
        }
    }
}