// Exercise 4: Collection size and emptiness
// Create different collections and test isEmpty(), size()
// Show difference between null collection and empty collection

import java.util.*;

public class Exercise4_SizeAndEmpty {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        HashMap<Integer, String> hashMap = new HashMap<>();
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();

        System.out.println("Initial State:");
        System.out.println("------------------------------");
        System.out.println("ArrayList      - isEmpty: " + arrayList.isEmpty() + ", size: " + arrayList.size());
        System.out.println("LinkedList     - isEmpty: " + linkedList.isEmpty() + ", size: " + linkedList.size());
        System.out.println("HashSet        - isEmpty: " + hashSet.isEmpty() + ", size: " + hashSet.size());
        System.out.println("TreeSet        - isEmpty: " + treeSet.isEmpty() + ", size: " + treeSet.size());
        System.out.println("LinkedHashSet  - isEmpty: " + linkedHashSet.isEmpty() + ", size: " + linkedHashSet.size());
        System.out.println("HashMap        - isEmpty: " + hashMap.isEmpty() + ", size: " + hashMap.size());
        System.out.println("TreeMap        - isEmpty: " + treeMap.isEmpty() + ", size: " + treeMap.size());
        System.out.println("LinkedHashMap  - isEmpty: " + linkedHashMap.isEmpty() + ", size: " + linkedHashMap.size());

        arrayList.add(1);
        linkedList.add(1);
        hashSet.add(1);
        treeSet.add(1);
        linkedHashSet.add(1);
        hashMap.put(1, "One");
        treeMap.put(1, "One");
        linkedHashMap.put(1, "One");

        System.out.println("Final State:");
        System.out.println("------------------------------");
        System.out.println("ArrayList      - isEmpty: " + arrayList.isEmpty() + ", size: " + arrayList.size());
        System.out.println("LinkedList     - isEmpty: " + linkedList.isEmpty() + ", size: " + linkedList.size());
        System.out.println("HashSet        - isEmpty: " + hashSet.isEmpty() + ", size: " + hashSet.size());
        System.out.println("TreeSet        - isEmpty: " + treeSet.isEmpty() + ", size: " + treeSet.size());
        System.out.println("LinkedHashSet  - isEmpty: " + linkedHashSet.isEmpty() + ", size: " + linkedHashSet.size());
        System.out.println("HashMap        - isEmpty: " + hashMap.isEmpty() + ", size: " + hashMap.size());
        System.out.println("TreeMap        - isEmpty: " + treeMap.isEmpty() + ", size: " + treeMap.size());
        System.out.println("LinkedHashMap  - isEmpty: " + linkedHashMap.isEmpty() + ", size: " + linkedHashMap.size());

        // Demonstrating null collection vs empty collection
        System.out.println("\nNull vs Empty Collection:");
        System.out.println("------------------------------");
        ArrayList<Integer> nullList = null;
        ArrayList<Integer> emptyList = new ArrayList<>();

        // isEmpty() and size() works fine
        System.out.println("emptyList.isEmpty(): " + emptyList.isEmpty());
        System.out.println("emptyList.size(): " + emptyList.size());

        // null list causes NullPointerException if used
        try {
            System.out.println("nullList.isEmpty(): " + nullList.isEmpty());
        } catch (NullPointerException e) {
            System.err.println("nullList.isEmpty(): throws NullPointerException (because list is null)");
        }

        try {
            System.out.println("nullList.size(): " + nullList.size());
        } catch (NullPointerException e) {
            System.err.println("nullList.size(): throws NullPointerException (because list is null)");
        }
    }
}