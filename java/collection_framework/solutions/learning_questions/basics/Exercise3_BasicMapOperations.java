// Exercise 3: Basic Map operations
// Create a map of student names to grades, add 3 students and print the map

import java.util.HashMap;

public class Exercise3_BasicMapOperations {
    public static void main(String[] args) {
        HashMap<String, Character> hashMap = new HashMap<>();
        hashMap.put("Sachin", 'A');
        hashMap.put("Aditya", 'A');
        hashMap.put("Shubhash", 'B');
        hashMap.put("Aniket", 'C');
        hashMap.put("Dhanorkar", 'B');
        hashMap.put("Prathmesh", 'A');
        System.out.println(hashMap);// {Dhanorkar=B, Prathmesh=A, Aniket=C, Shubhash=B, Aditya=A, Sachin=A}
    }
}