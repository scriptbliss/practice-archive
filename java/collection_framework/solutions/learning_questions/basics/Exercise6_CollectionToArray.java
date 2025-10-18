// Exercise 6: Collection to Array conversion
// Convert collections to arrays using toArray()
// Show both toArray() and toArray(T[] a) variants

import java.util.*;

public class Exercise6_CollectionToArray {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<>();
        HashMap<Integer, String> hashMap = new HashMap<>();
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();

        arrayList.add(1);
        linkedList.add(1);
        hashSet.add(1);
        treeSet.add(1);
        linkedHashSet.add(1);
        hashMap.put(1, "One");
        treeMap.put(1, "One");
        linkedHashMap.put(1, "One");

        // using toArray()
        Object[] arrayListArr = arrayList.toArray();
        Object[] linkedListArr = linkedList.toArray();
        Object[] hashSetArr = hashSet.toArray();
        Object[] treeSetArr = treeSet.toArray();
        Object[] linkedHashSetArr = linkedHashSet.toArray();

        // For maps, convert their keySet() or entrySet()
        Object[] hashMapArr = hashMap.entrySet().toArray();
        Object[] treeMapArr = treeMap.entrySet().toArray();
        Object[] linkedHashMapArr = linkedHashMap.entrySet().toArray();

        System.out.println("--- Collection contents ---");
        System.out.println("ArrayList: " + Arrays.toString(arrayListArr));
        System.out.println("LinkedList: " + Arrays.toString(linkedListArr));
        System.out.println("HashSet: " + Arrays.toString(hashSetArr));
        System.out.println("TreeSet: " + Arrays.toString(treeSetArr));
        System.out.println("LinkedHashSet: " + Arrays.toString(linkedHashSetArr));

        System.out.println("\n--- Map contents (entrySet) ---");
        System.out.println("HashMap: " + Arrays.toString(hashMapArr));
        System.out.println("TreeMap: " + Arrays.toString(treeMapArr));
        System.out.println("LinkedHashMap: " + Arrays.toString(linkedHashMapArr));

        // using toArray(T[] a)
        Integer[] intArr_arrayList = arrayList.toArray(new Integer[0]);
        Integer[] intArr_linkedList = linkedList.toArray(new Integer[0]);
        Integer[] intArr_hashSet = hashSet.toArray(new Integer[0]);
        Integer[] intArr_treeSet = treeSet.toArray(new Integer[0]);
        Integer[] intArr_linkedHashSet = linkedHashSet.toArray(new Integer[0]);
        Integer[] intArr_hashMap = hashMap.keySet().toArray(new Integer[0]);
        String[] intArr_treeMap = treeMap.values().toArray(new String[0]);
        @SuppressWarnings("unchecked")
        Map.Entry<Integer, String>[] intArr_linkedHashMap = linkedHashMap.entrySet().toArray(new Map.Entry[0]);

        System.out.println("\n\n--- Collection contents ---");
        System.out.println(Arrays.toString(intArr_arrayList));
        System.out.println(Arrays.toString(intArr_linkedList));
        System.out.println(Arrays.toString(intArr_hashSet));
        System.out.println(Arrays.toString(intArr_treeSet));
        System.out.println(Arrays.toString(intArr_linkedHashSet));

        System.out.println("\n--- Map contents (entrySet) ---");
        System.out.println(Arrays.toString(intArr_hashMap));
        System.out.println(Arrays.toString(intArr_treeMap));
        System.out.println(Arrays.toString(intArr_linkedHashMap));
    }
}