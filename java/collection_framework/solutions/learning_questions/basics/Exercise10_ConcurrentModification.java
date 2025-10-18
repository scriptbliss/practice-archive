// Exercise 10: ConcurrentModificationException demo
// Demonstrate when ConcurrentModificationException occurs
// Show safe vs unsafe modification patterns

import java.util.*;

public class Exercise10_ConcurrentModification {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.addAll(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));

        ListIterator<Integer> listItr = arrayList.listIterator();

        // System.out.println("---- Forward Traversal ----");
        // while (listItr.hasNext()) {
        // Integer nextEle = listItr.next();
        // System.out.println(nextEle);
        //
        // arrayList.add(nextEle + 10);// ConcurrentModificationException
        // }

        // safe modification
        while (listItr.hasNext()) {
            Integer nextEle = listItr.next();
            System.out.println(nextEle);

            listItr.add(nextEle + 10);// ConcurrentModificationException
        }
    }
}