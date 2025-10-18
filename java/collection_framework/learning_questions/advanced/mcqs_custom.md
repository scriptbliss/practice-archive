# Custom Implementations - MCQs

## Equals and HashCode

**Q1** What determines HashMap bucket selection?
- A) Object.equals()
- B) Object.hashCode()
- C) Object.toString()
- D) Object.compareTo()

**Q2** If two objects are equal, their hashCodes must be?
- A) Different
- B) Same
- C) Doesn't matter
- D) Prime numbers

**Q3** What happens if you override equals() but not hashCode()?
- A) Compilation error
- B) Runtime exception
- C) HashMap/HashSet may not work correctly
- D) Nothing

**Q4** Which is a good hashCode() implementation?
- A) return 1;
- B) return Objects.hash(field1, field2);
- C) return toString().hashCode();
- D) return super.hashCode();

## Comparable and Comparator

**Q5** For TreeMap, objects must implement?
- A) Serializable
- B) Comparable or use Comparator
- C) Cloneable
- D) Iterable

**Q6** What does compareTo() return for equal objects?
- A) true
- B) false
- C) 0
- D) 1

**Q7** How to reverse natural ordering?
- A) Collections.reverse()
- B) Collections.reverseOrder()
- C) Comparator.reversed()
- D) Both B and C

**Q8** What is Comparator.comparing() used for?
- A) Comparing two objects
- B) Creating comparator from method reference
- C) Reversing comparison
- D) Null-safe comparison

## Custom Collections

**Q9** What interface to implement for enhanced for-loop?
- A) Collection
- B) Iterable
- C) Iterator
- D) List

**Q10** What methods are required for basic Collection?
- A) add(), remove(), size()
- B) size(), isEmpty(), iterator()
- C) All Collection methods
- D) Only iterator()

**Q11** How to make collection immutable?
- A) Make fields final
- B) Don't provide mutator methods
- C) Return defensive copies
- D) All of the above

## Generics

**Q12** What is type erasure?
- A) Deleting generic information at runtime
- B) Converting generics to raw types at compile time
- C) Removing type parameters
- D) Generic type checking

**Q13** What is a bounded type parameter?
- A) <T extends Number>
- B) <T super Number>
- C) <T implements Comparable>
- D) Both A and B

**Q14** What does PECS stand for?
- A) Producer Extends Consumer Super
- B) Public Extends Class Super
- C) Parameter Extends Constructor Super
- D) Polymorphic Extends Collection Super

## Performance

**Q15** When to override hashCode()?
- A) Always
- B) When overriding equals()
- C) For better performance
- D) Both B and C

## Answers
1-B, 2-B, 3-C, 4-B, 5-B, 6-C, 7-D, 8-B, 9-B, 10-B, 11-D, 12-B, 13-D, 14-A, 15-D