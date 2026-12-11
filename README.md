# Java Collections Challenge

## Objective
A menu-driven Java console application that demonstrates when and how to use
`ArrayList`, `HashMap`, and `Queue`, with input validation and clean OOP design.
Built for Java Development Internship, Week 1, Task 3.

## Features
- **ArrayList (Task List):** add, remove, update, search (case-insensitive), display all
- **HashMap (Student Records, ID -> Name):** insert (rejects duplicate IDs), retrieve by key, update, check key exists, iterate all entries
- **Queue (Customer Tokens, FIFO):** add customer, serve next, peek front, display queue
- Input validation for empty text, non-numeric input, invalid menu choices, and invalid IDs/indexes
- Empty-collection cases handled with friendly messages (no crashes)

## Technologies Used
- Java 17+ (uses switch expressions; tested on Java 21)
- No external libraries

## File Structure
```
java_collections_challenge/
├── src/
│   ├── Main.java              # Main menu and program flow
│   ├── InputHandler.java      # Safe, validated console input
│   ├── ArrayListManager.java  # ArrayList operations
│   ├── HashMapManager.java    # HashMap operations
│   └── QueueManager.java      # Queue operations
├── screenshots/               # Add your terminal screenshots here
└── README.md
```

## How to Compile and Run
```bash
cd java_collections_challenge
javac -d out src/*.java
java -cp out Main
```

## Sample Input / Output
```
===== Java Collections Challenge =====
1. ArrayList Operations
2. HashMap Operations
3. Queue Operations
4. Exit
Enter your choice: 1

--- ArrayList Operations (Task List) ---
Enter your choice: 1
Enter task name: Study Java
Task added successfully.

--- HashMap Operations (Student Records) ---
Enter your choice: 1
Enter student ID (positive number): 101
Enter student name: Amit
Student added successfully.
Enter your choice: 1
Enter student ID (positive number): 101
ID 101 already exists. Use update instead.

--- Queue Operations (Customer Tokens) ---
Enter your choice: 1
Enter customer name: Riya
Added to queue: Token 001 - Riya
Enter your choice: 2
Now serving: Token 001 - Riya
Enter your choice: 2
Queue is empty. No customer to serve.
```

## Author
- Name: <your name>
- Program: AI/ML, Rajalakshmi Engineering College
- GitHub: <your GitHub link>
