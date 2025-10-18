# Common Usage Patterns - MCQs

## Collection Selection

**Q1** Best collection for implementing a cache with insertion order?
- A) HashMap
- B) TreeMap
- C) LinkedHashMap
- D) ConcurrentHashMap

**Q2** Which interface for stack operations?
- A) Stack
- B) Queue
- C) Deque
- D) List

**Q3** Best collection for unique elements with fast lookup?
- A) ArrayList
- B) LinkedList
- C) HashSet
- D) TreeSet

**Q4** Which collection for priority-based processing?
- A) Queue
- B) PriorityQueue
- C) Deque
- D) Stack

## Queue Operations

**Q5** What does Queue.offer() return when queue is full?
- A) Throws exception
- B) Returns false
- C) Returns null
- D) Blocks

**Q6** Difference between add() and offer() in Queue?
- A) No difference
- B) add() throws exception, offer() returns false
- C) offer() is faster
- D) add() is deprecated

**Q7** What does poll() return for empty queue?
- A) Throws exception
- B) Returns null
- C) Blocks
- D) Returns false

## Map Patterns

**Q8** How to check if Map contains a key?
- A) get(key) != null
- B) containsKey(key)
- C) keySet().contains(key)
- D) Both B and C

**Q9** Best way to iterate over Map entries?
- A) keySet() then get()
- B) entrySet()
- C) values()
- D) All are same

**Q10** How to get value with default if key missing?
- A) get(key) || default
- B) getOrDefault(key, default)
- C) containsKey() then get()
- D) try-catch with get()

## Set Operations

**Q11** How to find intersection of two sets?
- A) set1.addAll(set2)
- B) set1.retainAll(set2)
- C) set1.removeAll(set2)
- D) set1.containsAll(set2)

**Q12** How to find union of two sets?
- A) set1.addAll(set2)
- B) set1.retainAll(set2)
- C) set1.removeAll(set2)
- D) set1.containsAll(set2)

**Q13** How to find difference of two sets?
- A) set1.addAll(set2)
- B) set1.retainAll(set2)
- C) set1.removeAll(set2)
- D) set1.containsAll(set2)

## Utility Methods

**Q14** What does Collections.frequency() do?
- A) Returns collection size
- B) Counts occurrences of element
- C) Returns most frequent element
- D) Sorts by frequency

**Q15** What does Collections.disjoint() check?
- A) If collections are equal
- B) If collections have no common elements
- C) If collections are sorted
- D) If collections are empty

## Answers
1-C, 2-C, 3-C, 4-B, 5-B, 6-B, 7-B, 8-B, 9-B, 10-B, 11-B, 12-A, 13-C, 14-B, 15-B