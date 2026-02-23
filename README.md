# University Library Management System

This project is a comprehensive **Library Management System** developed as part of the **BBM 104: Introduction to Programming Laboratory II** course at **Hacettepe University**. The system is designed to simulate user roles such as students, academic members, and guests, each with distinct borrowing rules. It manages the storage, processing, and tracking of library items using Java 8.

## 🚀 Project Overview

The system processes input from multiple text files to create a structured library environment. It handles borrowing requests, enforces item limits, and calculates penalties for overdue items while ensuring data integrity and a well-structured design.

### Key Features
* **Library Transactions:** Handles the borrowing and returning of items, tracking due dates, and enforcing user-specific borrowing limits.
* **OOP Architecture:** Built on the fundamental principles of Object-Oriented Programming, specifically focusing on inheritance and encapsulation.
* **Automated Penalty Management:** Automatically applies a $2 penalty for overdue items and restricts users with a penalty equal to or greater than $6 from borrowing new items.
* **Status Reporting:** Generates structured outputs detailing all users and items (sorted in ascending order based on ID) along with their current statuses.

## 🛠 Technical Implementation

### Inheritance & Interfaces
* **User Hierarchy:** A base `Users` class extended by `Student`, `AcademicMembers`, and `Guest` types.
* **Item Entities:** A base `LibraryItems` class extended by `Books`, `Magazine`, and `DVD`. 
* **Item Types:** Items can be categorized as normal, referenced, rare, or limited, affecting who can borrow them.

### Data Processing
The program reads input data from text files and writes the results to an output file:
* `items.txt`: Contains item class (B, M, D) and details like title, author/director, and category.
* `users.txt`: Contains user class (S, A, G) and details like ID, name, phone number, and department/occupation.
* `commands.txt`: Contains user actions such as borrowing, returning, paying penalties, and displaying information.

## 💻 Usage

### Prerequisites
* Java 8 (Oracle)

### Compilation and Execution
To run the system on a terminal, use the following commands:

```bash
javac Main.java
java Main items.txt users.txt commands.txt output.txt
```

## 📝 Borrowing Rules & Restrictions Reference

The system enforces strict borrowing and penalty rules based on the user type. 

### Students
* **Max Items:** 5
* **Overdue Limit:** 30 days
* **Penalty Threshold:** Cannot borrow if penalty is >= $6
* **Restricted Items:** Cannot borrow Reference Items

### Academic Members
* **Max Items:** 3
* **Overdue Limit:** 15 days
* **Penalty Threshold:** Cannot borrow if penalty is >= $6
* **Restricted Items:** No restrictions

### Guests
* **Max Items:** 1
* **Overdue Limit:** 7 days
* **Penalty Threshold:** Cannot borrow if penalty is >= $6
* **Restricted Items:** Cannot borrow Rare or Limited Items

---
*Developed by a Computer Engineering Student at Hacettepe University.*
