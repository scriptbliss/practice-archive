// Exercise 5: Collection contains and search
// Test contains() method with different data types
// Show importance of equals() method

import java.util.*;

class Car implements Comparable<Car> {
    private int modelNo;
    private String modelNameString;

    Car() {
        modelNo = 0;
        modelNameString = "";
    }

    Car(int modelNo, String modelName) {
        this.modelNo = modelNo;
        modelNameString = modelName;
    }

    public int getModelNo() {
        return modelNo;
    }

    public String getModelNameString() {
        return modelNameString;
    }

    @Override
    public int hashCode() {
        int hashValue = Objects.hash(modelNo);
        System.out.println("hashValue: " + hashValue);
        return hashValue;
    }

    @Override
    public boolean equals(Object obj) {
        System.out.println("equals");
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Car other = (Car) obj;
        return modelNo == other.modelNo;
        // return modelNameString == other.modelNameString;
    }

    @Override
    public int compareTo(Car o) {
        // TODO Auto-generated method stub
        return Integer.compare(modelNo, o.modelNo);
        // return o.modelNameString.compareTo(modelNameString);
    }

    @Override
    public String toString() {
        return "Car [modelNo=" + modelNo + ", modelNameString=" + modelNameString + "]";
    }
}

class NumericCheck {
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

        class Inner {
            void check(int matchingKey) {
                System.out.println("Class " + this.getClass().getName() + ": check contains() for: " + matchingKey);
                System.out.println("------------------------------");
                System.out.println("ArrayList      - contains: " + arrayList.contains(matchingKey));
                System.out.println("LinkedList     - contains: " + linkedList.contains(matchingKey));
                System.out.println("HashSet        - contains: " + hashSet.contains(matchingKey));
                System.out.println("TreeSet        - contains: " + treeSet.contains(matchingKey));
                System.out.println("LinkedHashSet  - contains: " + linkedHashSet.contains(matchingKey));
                System.out.println("HashMap        - contains: " + hashMap.containsKey(matchingKey));
                System.out.println("TreeMap        - contains: " + treeMap.containsKey(matchingKey));
                System.out.println("LinkedHashMap  - contains: " + linkedHashMap.containsKey(matchingKey));
                System.out.println("------------------------------");
            }

        }

        Inner objInner = new Inner();
        objInner.check(1);
        objInner.check(2);
    }
}

public class Exercise5_ContainsAndSearch {
    public static void main(String[] args) {
        // NumericCheck.main(args);

        ArrayList<Car> arrayList = new ArrayList<>();
        LinkedList<Car> linkedList = new LinkedList<>();
        HashSet<Car> hashSet = new HashSet<>();
        TreeSet<Car> treeSet = new TreeSet<>();
        LinkedHashSet<Car> linkedHashSet = new LinkedHashSet<>();
        HashMap<Car, String> hashMap = new HashMap<>();
        TreeMap<Car, String> treeMap = new TreeMap<>();
        LinkedHashMap<Car, String> linkedHashMap = new LinkedHashMap<>();

        Car objCar1 = new Car();
        arrayList.add(objCar1);
        linkedList.add(objCar1);
        hashSet.add(objCar1);
        treeSet.add(objCar1);
        linkedHashSet.add(objCar1);
        hashMap.put(objCar1, "SS");
        treeMap.put(objCar1, "SS");
        linkedHashMap.put(objCar1, "SS");

        Car objCar2 = new Car(1960, "Mustang");
        arrayList.add(objCar2);
        linkedList.add(objCar2);
        hashSet.add(objCar2);
        treeSet.add(objCar2);
        linkedHashSet.add(objCar2);
        hashMap.put(objCar2, "SS");
        treeMap.put(objCar2, "SS");
        linkedHashMap.put(objCar2, "SS");

        // Car objCar3 = new Car(1961, "Ford");
        // arrayList.add(objCar3);
        // linkedList.add(objCar3);
        // hashSet.add(objCar3);
        // treeSet.add(objCar3);
        // linkedHashSet.add(objCar3);
        // hashMap.put(objCar3, "SS");
        // treeMap.put(objCar3, "SS");
        // linkedHashMap.put(objCar3, "SS");

        // Local inner class
        class Inner {
            void check(Car matchingObjCar) {
                System.out.println("Class " + this.getClass().getName() + ": check contains() for: " + matchingObjCar);
                System.out.println("------------------------------");
                System.out.println("ArrayList      - contains: " + arrayList.contains(matchingObjCar));
                System.out.println("LinkedList     - contains: " + linkedList.contains(matchingObjCar));
                System.out.println("HashSet        - contains: " + hashSet.contains(matchingObjCar));
                System.out.println("TreeSet        - contains: " + treeSet.contains(matchingObjCar));
                System.out.println("LinkedHashSet  - contains: " + linkedHashSet.contains(matchingObjCar));
                System.out.println("HashMap        - contains: " + hashMap.containsKey(matchingObjCar));
                System.out.println("TreeMap        - contains: " + treeMap.containsKey(matchingObjCar));
                System.out.println("LinkedHashMap  - contains: " + linkedHashMap.containsKey(matchingObjCar));
                System.out.println("------------------------------");
            }

            void printSizes() {
                System.out.println("Class " + this.getClass().getName() + ": size():");
                System.out.println("------------------------------");
                System.out.println("ArrayList      - size: " + arrayList.size());
                System.out.println("LinkedList     - size: " + linkedList.size());
                System.out.println("HashSet        - size: " + hashSet.size());
                System.out.println("TreeSet        - size: " + treeSet.size());
                System.out.println("LinkedHashSet  - size: " + linkedHashSet.size());
                System.out.println("HashMap        - size: " + hashMap.size());
                System.out.println("TreeMap        - size: " + treeMap.size());
                System.out.println("LinkedHashMap  - size: " + linkedHashMap.size());
                System.out.println("------------------------------");
            }
        }

        Inner objInner = new Inner();
        // objInner.printSizes();

        Car matchingObjCar1 = new Car();
        objInner.check(matchingObjCar1);

        Car matchingObjCar2 = new Car(1960, "Mustang");
        objInner.check(matchingObjCar2);

        Car matchingObjCar3 = new Car(1961, "mustang");
        objInner.check(matchingObjCar3);
    }
}