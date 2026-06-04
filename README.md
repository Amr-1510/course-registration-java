# University Course Registration System

A console-based course registration system built from scratch in Java, implementing core data structures manually without relying on Java's built-in collections (except `Stack` for Undo/Redo).

---

## Data Structures Implemented from Scratch

### Doubly Linked Lists (×3)
Three separate doubly linked lists were built manually — each with its own node class, `head`/`tail` pointers, and full pointer management:

| List | Node Class | Stores |
|---|---|---|
| Student List | `studentNode` | Student ID + Name |
| Course List | `courseNode` | Course ID + Name |
| Enrollment List | `enrollmentNode` | (StudentID, CourseID) pairs |

Every insert and delete operation manually rewires `next` and `prev` pointers, handling all edge cases: empty list, removing head, removing tail, removing middle node.

### Stack (Undo / Redo)
Uses `java.util.Stack<EnrollmentAction>` to implement full Undo/Redo functionality:
- Every enrollment or removal is pushed onto `undoStack`
- Undoing an action pushes the inverse onto `redoStack`
- Any new action clears `redoStack` (standard undo/redo behavior)

---

## Features

| # | Feature |
|---|---|
| 1 | Add student |
| 2 | Add course |
| 3 | Remove student (cascades — removes all their enrollments) |
| 4 | Remove course (cascades — removes all its enrollments) |
| 5 | Get last student added (O(1) via tail pointer) |
| 6 | Get last course added (O(1) via tail pointer) |
| 7 | Enroll student in course |
| 8 | Remove enrollment |
| 9 | List all courses a student is enrolled in |
| 10 | List all students enrolled in a course |
| 11 | Sort students in a course by ID (Bubble Sort on linked list) |
| 12 | Sort courses of a student by ID (Bubble Sort on linked list) |
| 13 | Check if a course is full (capacity: 30 students) |
| 14 | Check if a student load is normal (2–7 courses) |
| 15 | Display all students |
| 16 | Display all courses |
| 17 | Clear all students |
| 18 | Clear all courses |
| 19 | Clear all enrollments |
| 20 | Undo last enrollment action |
| 21 | Redo last undone action |
| 22 | Exit |

---

## Business Rules & Validations

| Rule | Details |
|---|---|
| Duplicate prevention | A student cannot enroll in the same course twice |
| Course capacity | Max 30 students per course |
| Student load limit | Max 7 courses per student |
| Referential integrity | Removing a student or course cascades to remove all related enrollments |
| Existence checks | Enrollment validates that both the student and course exist before proceeding |

---

## Sorting

Bubble Sort is implemented directly on the doubly linked list by swapping node data positions — not by extracting to an array. The sort skips nodes that don't match the target course/student ID, operating only on the relevant subset of the list.

---

## System Design

```
┌─────────────┐     ┌─────────────┐
│   Student   │     │   Course    │
│ (DLL)       │     │ (DLL)       │
└──────┬──────┘     └──────┬──────┘
       │                   │
       └────────┬──────────┘
                ▼
         ┌─────────────┐
         │  Enrollment │
         │ (DLL)       │
         │             │
         │  undoStack  │  ← Stack<EnrollmentAction>
         │  redoStack  │  ← Stack<EnrollmentAction>
         └─────────────┘
```

- `Student` and `Course` hold a reference to `Enrollment` to trigger cascade deletes
- `Enrollment` holds references to `Student` and `Course` to validate existence before enrolling

---

## How to Run

```bash
javac dsProject.java
java dsProject
```

No external dependencies required — standard Java only.

---

## Tech Stack

`Java` · `Doubly Linked List` · `Stack` · `OOP` · `Console I/O`
