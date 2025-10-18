# Thread Safety and Concurrency - MCQs

## Thread-Safe Collections

**Q1** Which collection is thread-safe by default?
- A) ArrayList
- B) HashMap
- C) Vector
- D) HashSet

**Q2** What happens with ConcurrentModificationException?
- A) Thread interference
- B) Modification during iteration
- C) Memory overflow
- D) Null pointer access

**Q3** Best choice for concurrent map operations?
- A) HashMap
- B) Hashtable
- C) ConcurrentHashMap
- D) Collections.synchronizedMap()

**Q4** Which is NOT thread-safe?
- A) Vector
- B) Hashtable
- C) ArrayList
- D) Collections.synchronizedList()

## Concurrent Collections

**Q5** ConcurrentHashMap uses which technique?
- A) Full synchronization
- B) Segment-based locking
- C) Lock-free algorithms
- D) Both B and C

**Q6** Which queue is best for producer-consumer?
- A) ArrayDeque
- B) LinkedList
- C) ArrayBlockingQueue
- D) PriorityQueue

**Q7** What does BlockingQueue.put() do when full?
- A) Throws exception
- B) Returns false
- C) Blocks until space available
- D) Overwrites oldest element

**Q8** CopyOnWriteArrayList is best for?
- A) Frequent writes
- B) Frequent reads, rare writes
- C) Balanced read/write
- D) Single-threaded access

## Synchronization

**Q9** Collections.synchronizedList() provides?
- A) Thread-safe individual operations
- B) Thread-safe iteration
- C) Both A and B
- D) Neither

**Q10** How to iterate safely over synchronized collection?
- A) Use enhanced for-loop
- B) Synchronize on collection
- C) Use Iterator
- D) No special handling needed

**Q11** What is fail-fast vs fail-safe?
- A) Speed difference
- B) Thread safety difference
- C) Behavior when collection modified
- D) Memory usage difference

## Performance

**Q12** Synchronized collections vs Concurrent collections?
- A) Synchronized are faster
- B) Concurrent are faster
- C) Same performance
- D) Depends on use case

**Q13** What is lock contention?
- A) Memory competition
- B) Multiple threads waiting for same lock
- C) CPU usage
- D) Collection size limit

**Q14** Which has better scalability?
- A) Hashtable
- B) Collections.synchronizedMap()
- C) ConcurrentHashMap
- D) All are same

## Memory Model

**Q15** What is happens-before relationship?
- A) Time ordering
- B) Memory visibility guarantee
- C) Thread priority
- D) Lock ordering

## Answers
1-C, 2-B, 3-C, 4-C, 5-D, 6-C, 7-C, 8-B, 9-A, 10-B, 11-C, 12-D, 13-B, 14-C, 15-B