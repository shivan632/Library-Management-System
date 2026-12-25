# Project Overview

## 1. Project Identity
- **Project Title:** Library Management System using Java
- **Course:** Object Oriented Programming using JAVA Lab (OOPJ) / Workshop Lab
- **Program:** MCA Semester 1 (January 2027 Examination Cycle)
- **Course Coordinator:** Dr. Pratik Shrivastava (`pratik.shrivastava@mail.jiit.ac.in`)
- **Submission Deadline:** 25 December 2026

## 2. Problem Statement
Manual or ad-hoc tracking of library books, registered members, book issue/return transactions, and overdue fines leads to inaccurate availability counts, lost transaction history, and calculation errors.  
This project solves the problem by providing a **menu-driven, console-based Java application** that manages library inventory, member registrations, issue/return lifecycles, and late-return fine calculations with persistent text-file storage and clean Object-Oriented Programming (OOP) architecture.

## 3. Objectives
1. Automate daily library operations through an intuitive, menu-driven CLI.
2. Demonstrate mastery of core Java and OOP principles (Encapsulation, Inheritance, Polymorphism, Abstraction, Interfaces, Constructors, Access Modifiers).
3. Use standard Java Collections (`ArrayList`, `HashMap`) for efficient record storage and lookup.
4. Ensure reliability through custom and built-in Exception Handling and persistent File I/O (`books.txt`, `members.txt`, `issued.txt`).
5. Produce clean, well-documented source code and a complete Project Report (PDF) ready for submission and individual viva defense.

## 4. What the System Does
- **Catalog Management:** Add new books (`Book ID`, `Title`, `Author`, `Publisher`, `Availability`), list available books, and search by `Book ID` or `Title`.
- **Member Management:** Register library members (`Member ID`, `Name`, `Contact Details`) and prevent duplicate registrations.
- **Circulation (Issue & Return):** Issue available books to registered members, track active issue records with issue/due dates, return issued books, and automatically update availability.
- **Fine Management:** Calculate and display late return fines based on overdue days using a dedicated fine calculation contract.
- **Persistence:** Load existing records on startup and save updated state back to plain-text data files so records survive across program runs.
