# Custom Implementations and Comparators

📝 **MCQs:** [Custom Implementation MCQs](mcqs_custom.md)

## Coding Exercises

**Exercise 1:** Custom comparator for sorting
```java
class Student {
    String name;
    int grade;
    // Sort by grade descending, then name ascending
}
```
📁 **Solution:** [Exercise3_CustomComparator.java](../../solutions/learning_questions/advanced/Exercise3_CustomComparator.java)

**Exercise 2:** Custom equals and hashCode
```java
class Person {
    String name;
    int age;
    // Implement proper equals and hashCode
}
```
📁 **Solution:** [Exercise4_CustomEqualsHashCode.java](../../solutions/learning_questions/advanced/Exercise4_CustomEqualsHashCode.java)

**Exercise 3:** Custom collection implementation
```java
// Implement a simple ArrayList-like structure
// Include basic operations: add, get, remove, size
```

**Exercise 4:** Comparator chaining
```java
// Create complex sorting logic using Comparator.comparing()
// Sort employees by department, then salary, then name
```

**Exercise 5:** Generic collection implementation
```java
// Implement a generic Stack<T> from scratch
// Include proper generics and type safety
```
📁 **Solution:** [Exercise8_GenericStack.java](../../solutions/learning_questions/advanced/Exercise8_GenericStack.java)

**Exercise 6:** Immutable collection wrapper
```java
// Create an immutable List wrapper
// Throw UnsupportedOperationException for mutating operations
```
📁 **Solution:** [Exercise9_ImmutableWrapper.java](../../solutions/learning_questions/advanced/Exercise9_ImmutableWrapper.java)

**Exercise 7:** Custom Map implementation
```java
// Implement a simple Map using array of key-value pairs
// Handle basic operations: put, get, remove, size
```
📁 **Solution:** [Exercise10_SimpleMap.java](../../solutions/learning_questions/advanced/Exercise10_SimpleMap.java)

**Exercise 8:** Null-safe comparator
```java
// Create comparators that handle null values gracefully
// Use Comparator.nullsFirst() and nullsLast()
```
📁 **Solution:** [Exercise11_NullSafeComparator.java](../../solutions/learning_questions/advanced/Exercise11_NullSafeComparator.java)