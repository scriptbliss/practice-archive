// Exercise 2: Compare iteration methods
// Show 3 different ways to iterate

import java.util.*;

public class Exercise8_IterationMethods {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.addAll(Arrays.asList(4, 5, 6, 7, 8, 9));

        System.out.println("=== 1. Using Enhanced For-Each Loop ===");
        for (Integer integer : arrayList) {
            System.out.println(integer);
        }

        System.out.println("\n=== 2. Using Iterator ===");
        Iterator<Integer> intItr = arrayList.iterator();
        while (intItr.hasNext()) {
            Integer integer = (Integer) intItr.next();
            System.out.println(integer);
        }

        System.out.println("\n=== 3. Using ListIterator ===");
        Iterator<Integer> intListItr = arrayList.listIterator();
        while (intListItr.hasNext()) {
            Integer integer = (Integer) intListItr.next();
            System.out.println(integer);
        }

    }
}