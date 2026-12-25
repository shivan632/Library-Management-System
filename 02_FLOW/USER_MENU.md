# User Menu Specification

Exact console menu layout, option mapping, and expected system responses.

---

## 1. Main Menu Text

```text
====================================================
       LIBRARY MANAGEMENT SYSTEM (OOPJ LAB)
====================================================
  1. Add New Book
  2. Display All Available Books
  3. Search Book (by Book ID or Title)
  4. Register Library Member
  5. Display All Registered Members
  6. Issue a Book to Member
  7. Return an Issued Book
  8. Display Currently Issued Books
  9. Calculate / Check Late Return Fine
  0. Save & Exit
====================================================
Enter your choice (0-9): 
```

---

## 2. Option-by-Option Prompts & Expected Responses

| Option | Action | Prompts | Success Response | Error / Edge Response |
|--------|--------|---------|------------------|-----------------------|
| **1** | Add New Book | `Book ID`, `Title`, `Author`, `Publisher` | `Book added successfully: [B016] ...` | `Error: Book ID 'B001' already exists.` / `Input cannot be empty.` |
| **2** | Display Available Books | *(none)* | Table of all books with `Available = Yes` + total count | `No available books in the library right now.` |
| **3** | Search Book | `1` (Book ID) or `2` (Title); then ID or Title keyword | Matching book record(s) with availability status | `Book with ID 'B999' not found.` / `No books matching title '...'` |
| **4** | Register Member | `Member ID`, `Name`, `Contact Details` | `Member registered successfully: [M006] ...` | `Error: Member ID 'M001' is already registered.` |
| **5** | Display Members | *(none)* | Table of all registered members + total count | `No members registered yet.` |
| **6** | Issue Book | `Book ID`, `Member ID` | `Book 'B001' issued to 'M001'. Due Date: 2026-12-29` | `BookNotFoundException`, `MemberNotFoundException`, or `BookUnavailableException` message |
| **7** | Return Book | `Book ID`, optional `Return Date (YYYY-MM-DD)` | `Book 'B001' returned successfully. Late Fine: ₹0.00` (or `₹40.00`) | `Book 'B001' is not currently issued.` / `Invalid date format.` |
| **8** | Display Issued Books | *(none)* | Table with Book ID, Title, Member ID, Member Name, Issue Date, Due Date, Overdue Status | `No books are currently issued.` |
| **9** | Calculate Fine | `Book ID`, optional `As-Of Date (YYYY-MM-DD)` | Displays Due Date, Overdue Days (`X`), and Fine (`₹X * 10.00`) | `Book is not currently issued.` / `Book not found.` |
| **0** | Save & Exit | *(none)* | `All records saved. Exiting Library Management System. Goodbye!` | Prints any save `IOException` cleanly before exiting |
| *Invalid* | Out-of-range / non-numeric | — | — | `Invalid input. Please enter a number between 0 and 9.` |
