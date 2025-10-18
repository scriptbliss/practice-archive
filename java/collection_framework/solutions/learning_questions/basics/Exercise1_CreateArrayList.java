// Exercise 1: Create and populate an ArrayList
// Create a list of fruits and add 3 items, print the size

import java.util.ArrayList;

public class Exercise1_CreateArrayList {
    public static void main(String[] args) {
        ArrayList<String> fruitsList = new ArrayList<>();
        fruitsList.add("Mango");
        fruitsList.add("Apple");
        fruitsList.add("Orange");

        System.out.println(fruitsList.size());
    }
}
