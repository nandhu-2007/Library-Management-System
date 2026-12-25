Library Management System
About the Project

This is a simple Library Management System developed using Java. It helps manage books and members, issue and return books, search books, and check overdue books.

Technologies Used
Java
HashMap
ArrayList
LocalDate
Comparator
File Handling
Scanner
Features
Add new books.
Add library members.
Search books by title or author.
Issue books to members.
Return borrowed books.
Display all books.
Check overdue books (14 days).
Sort books alphabetically.
Save data into files.
Load data when the program starts.
Project Structure
text
Library-Management-System-Java/
│
├── Main.java
├── README.md
└── data/
    ├── books.txt
    ├── members.txt
    └── issued.txt

How to Run
Install Java JDK.
Create a file named Main.java.
Compile the program:
bash
javac Main.java

Run the program:
bash
java Main

Sample Output
text
1. Add Book
2. Add Member
3. Search Book
4. Issue Book
5. Return Book
6. Display Books
7. Overdue Books
8. Sort Books
9. Exit

Enter choice: 1

Enter ISBN: 101
Enter Title: Harry Potter
Enter Author: J.K. Rowling

Book added!

Enter choice: 3

Enter title or author: harry

101 : Harry Potter,J.K. Rowling

File Handling

The project saves information in three text files:

books.txt – Stores book details.
members.txt – Stores member details.
issued.txt – Stores issued book details and issue dates.

Saved data is loaded automatically when the program starts.

Project Type

Java Console-Based Application
