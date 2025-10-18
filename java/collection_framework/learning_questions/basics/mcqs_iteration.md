# Iteration Patterns - MCQs

## Iterator Interface

**Q1** Which is the safest way to remove elements during iteration?
- A) Enhanced for-loop with remove()
- B) Iterator.remove()
- C) Direct collection.remove()
- D) Index-based removal

**Q2** What interface enables the enhanced for-loop?
- A) Collection
- B) Iterable
- C) Iterator
- D) List

**Q3** What happens if you call Iterator.remove() without calling next()?
- A) Nothing
- B) IllegalStateException
- C) NullPointerException
- D) ConcurrentModificationException

## ListIterator

**Q4** Which iterator allows bidirectional traversal?
- A) Iterator
- B) ListIterator
- C) Enumeration
- D) Spliterator

**Q5** What method does ListIterator provide that Iterator doesn't?
- A) hasNext()
- B) next()
- C) previous()
- D) remove()

**Q6** Which collections support ListIterator?
- A) All Collections
- B) Only List implementations
- C) Set implementations
- D) Map implementations

## Concurrent Modification

**Q7** When is ConcurrentModificationException thrown?
- A) During concurrent access
- B) During structural modification while iterating
- C) When collection is empty
- D) When using synchronized collections

**Q8** Which iteration method is fail-fast?
- A) Enhanced for-loop
- B) Iterator
- C) Both A and B
- D) Neither

**Q9** How to avoid ConcurrentModificationException?
- A) Use synchronized collections
- B) Use Iterator.remove()
- C) Use concurrent collections
- D) Both B and C

## Performance

**Q10** Which iteration is fastest for ArrayList?
- A) Enhanced for-loop
- B) Iterator
- C) Index-based for-loop
- D) All are same

**Q11** Which iteration is fastest for LinkedList?
- A) Enhanced for-loop
- B) Iterator
- C) Index-based for-loop
- D) ListIterator

**Q12** What is the time complexity of Iterator.next()?
- A) O(1)
- B) O(n)
- C) O(log n)
- D) Depends on collection

## Answers
1-B, 2-B, 3-B, 4-B, 5-C, 6-B, 7-B, 8-C, 9-D, 10-C, 11-B, 12-A