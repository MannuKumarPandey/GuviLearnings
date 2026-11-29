package Day28;

import java.util.PriorityQueue;

class Patient {

    String name;

    int priority;

    Patient(String name, int priority) {

        this.name = name;

        this.priority = priority;
    }
}

class PriorityQueueWithCustomObject {

    public static void main(String[] args) {

        PriorityQueue<Patient> queue = new PriorityQueue<>((a, b) ->
                Integer.compare(
                        b.priority, a.priority
                )
        );

        queue.add(new Patient("Rahul", 2));

        queue.add(new Patient("Amit", 5));

        queue.add(new Patient("Rohit", 1));

        queue.add(new Patient("Vikas", 4));

        while (!queue.isEmpty()) {

            Patient patient = queue.poll();

            System.out.println(
                    patient.name + " - " + patient.priority
            );
        }
    }
}