package Day28;

import java.util.Collections;
import java.util.PriorityQueue;

public class Test {
    public static void main(String[] args) {
      /*  PriorityQueue <Integer> minHeap = new PriorityQueue<>();
        PriorityQueue <Integer> minHeap = new PriorityQueue<>((a,b)->Integer.compare(a,b));//min Heap
        PriorityQueue <Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));//max heap

        minHeap.add(100);
        minHeap.add(5);
        minHeap.add(67);
        System.out.println(minHeap.peek());*/


       // PriorityQueue <Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue <Integer> maxHeap = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        maxHeap.add(100);
        maxHeap.add(5);
        maxHeap.add(67);
        System.out.println(maxHeap.peek());


        PriorityQueue <Dog> maxHeap1 = new PriorityQueue<>((a,b)-> Integer.compare(a.age, b.age));
        PriorityQueue <Dog> maxHeap2 = new PriorityQueue<>((a,b)-> (a.name.compareTo(b.name)));


    }

    class Dog{
        int age = 1;
        String name = "ABC";
    }
}
