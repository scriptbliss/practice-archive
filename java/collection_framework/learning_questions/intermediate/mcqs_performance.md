# Performance Analysis - MCQs

## Time Complexity

**Q1** Time complexity of ArrayList.get(index)?
- A) O(1)
- B) O(n)
- C) O(log n)
- D) O(n²)

**Q2** Time complexity of LinkedList.get(index)?
- A) O(1)
- B) O(n)
- C) O(log n)
- D) O(n²)

**Q3** Time complexity of HashMap.get(key)?
- A) O(1) average
- B) O(n) worst case
- C) O(log n)
- D) Both A and B

**Q4** Time complexity of TreeMap.get(key)?
- A) O(1)
- B) O(n)
- C) O(log n)
- D) O(n²)

## List Performance

**Q5** Which is faster for frequent insertions at beginning?
- A) ArrayList
- B) LinkedList
- C) Vector
- D) Stack

**Q6** Which is faster for random access?
- A) ArrayList
- B) LinkedList
- C) Vector
- D) Both A and C

**Q7** Which is more memory efficient for large datasets?
- A) ArrayList with default capacity
- B) ArrayList with pre-sized capacity
- C) LinkedList
- D) Vector

## Set Performance

**Q8** Which Set has fastest contains() operation?
- A) HashSet
- B) TreeSet
- C) LinkedHashSet
- D) EnumSet

**Q9** Which Set maintains sorted order with O(log n) operations?
- A) HashSet
- B) TreeSet
- C) LinkedHashSet
- D) All sets

**Q10** What is the load factor impact in HashSet?
- A) Higher load factor = better performance
- B) Lower load factor = better performance
- C) Load factor doesn't matter
- D) Optimal load factor is around 0.75

## Map Performance

**Q11** HashMap vs TreeMap for sorted iteration?
- A) HashMap is always faster
- B) TreeMap maintains order automatically
- C) No difference
- D) Depends on size

**Q12** What happens during HashMap resize?
- A) All elements are rehashed
- B) Only new elements are hashed
- C) Performance degrades temporarily
- D) Both A and C

**Q13** Which Map is best for concurrent read operations?
- A) HashMap
- B) Hashtable
- C) ConcurrentHashMap
- D) LinkedHashMap

## Memory Considerations

**Q14** Which uses more memory per element?
- A) ArrayList
- B) LinkedList
- C) Both same
- D) Depends on element type

**Q15** What causes memory leaks in collections?
- A) Not calling clear()
- B) Holding references to removed elements
- C) Using wrong collection type
- D) Both A and B

## Answers
1-A, 2-B, 3-D, 4-C, 5-B, 6-D, 7-B, 8-A, 9-B, 10-D, 11-B, 12-D, 13-C, 14-B, 15-D