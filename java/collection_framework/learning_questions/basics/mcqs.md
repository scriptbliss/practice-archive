# Collections Fundamentals - MCQs

## Interface Hierarchy

**Q1** Which interface is the root of the Collection hierarchy?
- A) Collection
- B) Iterable
- C) List
- D) Set

**Q2** Which interface extends Collection but NOT Iterable?
- A) List
- B) Set
- C) Queue
- D) Map

**Q3** What method does Iterable interface provide?
- A) size()
- B) iterator()
- C) add()
- D) contains()

## Collection Behavior

**Q4** What happens when you add a duplicate element to a HashSet?
- A) Throws exception
- B) Adds duplicate
- C) Ignores duplicate, returns false
- D) Replaces existing

**Q5** Which collection allows indexed access?
- A) Set
- B) Queue
- C) List
- D) Map

**Q6** What does Collection.add() return?
- A) void
- B) boolean
- C) int
- D) Object

## List Implementations

**Q7** Which List implementation is best for frequent insertions in middle?
- A) ArrayList
- B) LinkedList
- C) Vector
- D) Stack

**Q8** What is the default capacity of ArrayList?
- A) 0
- B) 10
- C) 16
- D) 32

**Q9** Which is synchronized by default?
- A) ArrayList
- B) LinkedList
- C) Vector
- D) ArrayDeque

## Set Implementations

**Q10** Which Set maintains insertion order?
- A) HashSet
- B) TreeSet
- C) LinkedHashSet
- D) EnumSet

**Q11** Which Set is sorted?
- A) HashSet
- B) TreeSet
- C) LinkedHashSet
- D) All of them

**Q12** What interface must elements implement for TreeSet?
- A) Serializable
- B) Comparable or use Comparator
- C) Cloneable
- D) Iterable

## Map Implementations

**Q13** Which Map allows null keys?
- A) TreeMap
- B) ConcurrentHashMap
- C) HashMap
- D) Hashtable

**Q14** Which Map maintains insertion order?
- A) HashMap
- B) TreeMap
- C) LinkedHashMap
- D) ConcurrentHashMap

**Q15** What is the load factor in HashMap?
- A) Number of elements
- B) Ratio of elements to bucket capacity
- C) Maximum capacity
- D) Hash collision count

## Answers
1-B, 2-D, 3-B, 4-C, 5-C, 6-B, 7-B, 8-B, 9-C, 10-C, 11-B, 12-B, 13-C, 14-C, 15-B