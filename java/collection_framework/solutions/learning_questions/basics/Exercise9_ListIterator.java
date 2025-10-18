// Exercise 9: ListIterator bidirectional traversal
// Use ListIterator to traverse list forward and backward
// Show add(), set(), remove() during iteration

import java.util.*;

public class Exercise9_ListIterator {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();

        arrayList.addAll(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));

        ListIterator<Integer> listItr = arrayList.listIterator();

        System.out.println("---- Forward Traversal ----");
        while (listItr.hasNext()) {
            Integer nextEle = listItr.next();
            System.out.print("nextEle: " + nextEle);
            if (nextEle > 7) {
                int newEle = nextEle * 10 + nextEle;
                System.out.print(" - AddingNewElement -" + newEle);
                listItr.add(newEle);
            } else if (nextEle > 4) {
                int newEle = nextEle * 20 + nextEle;
                System.out.print(" - SettingNewElement -" + newEle);
                listItr.set(newEle);
            } else if (nextEle > 2) {
                System.out.print(" - Removed -");
                listItr.remove();
            }
            System.out.println();
        }

        System.out.println("\n---- Backward Traversal ----");
        while (listItr.hasPrevious()) {
            Integer prevEle = listItr.previous();
            System.out.println("prevEle: " + prevEle);
        }

        System.out.println("\nFinal List: " + arrayList);
    }
}