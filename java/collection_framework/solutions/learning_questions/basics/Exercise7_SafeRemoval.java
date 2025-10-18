// Exercise 1: Safe removal during iteration
// Remove all even numbers safely

import java.util.*;

public class Exercise7_SafeRemoval {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.addAll(Arrays.asList(4, 5, 6, 7, 8, 9));

        // Iterator<Integer> intItr = arrayList.iterator();
        // while (intItr.hasNext()) {
        // Integer integer = (Integer) intItr.next();
        // if (integer % 2 == 0) {
        // intItr.remove();
        // // System.out.println("Removed: " + integer);
        // } else {
        // // System.out.println("Not R: " + integer);
        // }
        // }

        Iterator<Integer> intItr = arrayList.listIterator();
        while (intItr.hasNext()) {
            Integer integer = (Integer) intItr.next();
            if (integer % 2 == 0) {
                intItr.remove();
                // System.out.println("Removed: " + integer);
            } else {
                // System.out.println("Not R: " + integer);
            }
        }

        System.out.println("====== Final List ======");
        Iterator<Integer> intItr2 = arrayList.iterator();
        while (intItr2.hasNext()) {
            Integer integer = (Integer) intItr2.next();
            System.out.println(integer);
        }
    }
}