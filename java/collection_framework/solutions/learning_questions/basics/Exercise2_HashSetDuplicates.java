// Exercise 2: Demonstrate HashSet behavior with duplicates
// Add colors including duplicates, show final set contents

import java.util.HashSet;

public class Exercise2_HashSetDuplicates {
    public static void main(String[] args) {
        HashSet<String> hashset = new HashSet<>();
        hashset.add("red");
        hashset.add("blue");
        hashset.add("green");
        hashset.add("Green");
        hashset.add("red");
        System.out.println(hashset);// [red, green, blue, Green]
    }
}