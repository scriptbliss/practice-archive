// Exercise 11: Iterator performance comparison
// Compare iteration performance: ArrayList vs LinkedList
// Test different iteration methods

import java.util.*;

public class Exercise11_IteratorPerformance {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>(Arrays.asList(1, 2, 3));
        LinkedList<Integer> linkedList = new LinkedList<>(arrayList);

        // --- ArrayList iteration ---
        Iterator<Integer> arrayListIterator = arrayList.iterator();
        long arrayListStartTime = System.nanoTime();

        while (arrayListIterator.hasNext()) {
            Integer integer = arrayListIterator.next();
            System.out.print(integer + ", ");
        }
        System.out.println();

        long arrayListEndTime = System.nanoTime();
        System.out.println("Time taken by ArrayList Iterator: " + (arrayListEndTime - arrayListStartTime) + " ns");

        // --- LinkedList iteration ---
        Iterator<Integer> linkedListIterator = linkedList.iterator();
        long linkedListStartTime = System.nanoTime();

        while (linkedListIterator.hasNext()) {
            Integer integer = linkedListIterator.next();
            System.out.print(integer + ", ");
        }
        System.out.println();

        long linkedListEndTime = System.nanoTime();
        System.out.println("Time taken by LinkedList Iterator: " + (linkedListEndTime - linkedListStartTime) + " ns");

    }
}