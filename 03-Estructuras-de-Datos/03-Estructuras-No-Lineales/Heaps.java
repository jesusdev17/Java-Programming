import java.util.PriorityQueue;

public class Heaps {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(40);
        minHeap.add(10);
        minHeap.add(25);
        System.out.println("Menor: " + minHeap.poll());
        System.out.println("Siguiente: " + minHeap.peek());
    }
}