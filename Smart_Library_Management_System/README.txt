SMART LIBRARY MANAGEMENT SYSTEM — JAVA SOLUTION
Based on the supplied 6-page DSA Practical Assignment PDF.

FOLDER STRUCTURE
Common/
  Book.java, BookNode.java, HistoryNode.java — exact data model fields and constructors.
Singly Linked List/
  BookCatalog.java — Task 1: remove duplicate IDs in-place from sorted SLL.
Recursion/
  RecursiveBookSearch.java — Task 2: case-insensitive partial-title search using recursion only.
Doubly Linked List/
  ReadingHistory.java — Task 3: O(1) append, remove by ID, forward/backward traversal.
Stack/
  ReturnStack.java — Task 4: linked-list LIFO stack; does not use java.util.Stack.
Queue/
  ReservationQueue.java — Task 5: linked-list FIFO queue; does not use java.util.Queue.
Demo/
  Main.java — runs the sample test case described in the PDF.

COMPILE (run from this folder)
  javac -d out "Common/Book.java" "Common/BookNode.java" "Common/HistoryNode.java" "Singly Linked List/BookCatalog.java" "Recursion/RecursiveBookSearch.java" "Doubly Linked List/ReadingHistory.java" "Stack/ReturnStack.java" "Queue/ReservationQueue.java" "Demo/Main.java"

RUN
  java -cp out Main

NOTES
- Task 1 assumes the input list is sorted by bookId, as stated in the assignment.
- Task 1 changes next pointers directly and uses O(1) auxiliary space.
- Task 2 uses no loops for linked-list traversal; it prints each match and returns the count.
- Stack and queue are implemented with custom linked nodes.
- Empty stack pop prints exactly: Drop-box is empty
- Empty queue dequeue returns null.
