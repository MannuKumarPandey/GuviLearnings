package Day28;

import java.util.Collections;
import java.util.PriorityQueue;

class PriorityQueueAsMaxHeap {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
       // PriorityQueue<Integer> pq1 = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        pq.add(40);
        pq.add(10);
        pq.add(30);
        pq.add(20);
        pq.add(50);

        System.out.println("Maximum: " + pq.peek());

        while (!pq.isEmpty()) {

            System.out.println(pq.poll());
        }
    }
}