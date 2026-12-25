# Module Call Graphs

Call flow for each menu operation from `Main` through `InputValidator`, `Library`, domain models, and `FileManager`.

---

## Option 1: Add New Book
```text
Main.handleAddBook()
 ├── InputValidator.readNonEmptyString(scanner, "Book ID")
 ├── InputValidator.readNonEmptyString(scanner, "Title")
 ├── InputValidator.readNonEmptyString(scanner, "Author")
 ├── InputValidator.readNonEmptyString(scanner, "Publisher")
 ├── new Book(bookId, title, author, publisher)
 ├── Library.addBook(book)
 │     ├── validateNoDelimiter & check !bookById.containsKey(key)
 │     ├── books.add(book)
 │     ├── bookById.put(key, book)
 │     └── saveData() -> FileManager.saveBooks(books)
 └── Print confirmation message
```

---

## Option 2: Display All Available Books
```text
Main.handleDisplayAvailableBooks()
 ├── Library.getAvailableBooks()
 │     └── Iterate books (ArrayList), filter book.isAvailable() == true
 ├── If empty -> print "No available books at the moment."
 └── Else -> print formatted table header + each book.displayDetails()
```

---

## Option 3: Search Book (by Book ID or Title)
```text
Main.handleSearchBook()
 ├── InputValidator.readMenuChoice(scanner, "Search by: 1. Book ID  2. Title", 1, 2)
 ├── Case 1 (By ID):
 │     ├── InputValidator.readNonEmptyString(scanner, "Book ID")
 │     ├── Library.searchBook(bookId)              [Overloaded #1]
 │     │     └── Lookup bookById.get(key) or throw BookNotFoundException
 │     └── Print Book details (or catch BookNotFoundException -> print message)
 └── Case 2 (By Title):
       ├── InputValidator.readNonEmptyString(scanner, "Title / Keyword")
       ├── Library.searchBook(query, true)       [Overloaded #2]
       │     └── Case-insensitive substring scan on books ArrayList
       └── Print matching books table (or "No matching books found.")
```

---

## Option 4: Register Library Member
```text
Main.handleRegisterMember()
 ├── InputValidator.readNonEmptyString(scanner, "Member ID")
 ├── InputValidator.readNonEmptyString(scanner, "Member Name")
 ├── InputValidator.readNonEmptyString(scanner, "Contact Details")
 ├── new Member(memberId, name, contactDetails)
 ├── Library.registerMember(member)
 │     ├── validateNoDelimiter & check !memberById.containsKey(key)
 │     ├── members.add(member)
 │     ├── memberById.put(key, member)
 │     └── saveData() -> FileManager.saveMembers(members)
 └── Print confirmation message
```

---

## Option 5: Display Registered Members
```text
Main.handleDisplayMembers()
 ├── Library.getAllMembers()
 ├── If empty -> print "No registered members found."
 └── Else -> print formatted table of Member ID, Name, Contact Details
```

---

## Option 6: Issue a Book
```text
Main.handleIssueBook()
 ├── InputValidator.readNonEmptyString(scanner, "Book ID")
 ├── InputValidator.readNonEmptyString(scanner, "Member ID")
 ├── Library.issueBook(bookId, memberId)
 │     ├── Lookup book in bookById     -> else throw BookNotFoundException
 │     ├── Lookup member in memberById -> else throw MemberNotFoundException
 │     ├── Check book.isAvailable()    -> else throw BookUnavailableException
 │     ├── book.setAvailable(false)
 │     ├── record = new IssuedRecord(book.getId(), member.getMemberId(), LocalDate.now())
 │     ├── issuedRecords.add(record) & issuedByBookId.put(key, record)
 │     └── saveData() -> FileManager.saveBooks & FileManager.saveIssuedRecords
 └── Catch custom/IO exceptions -> print clear error; on success print due date
```

---

## Option 7: Return an Issued Book
```text
Main.handleReturnBook()
 ├── InputValidator.readNonEmptyString(scanner, "Book ID")
 ├── InputValidator.readDateOrDefault(scanner, "Return Date (YYYY-MM-DD, Enter for today)", LocalDate.now())
 ├── Library.returnBook(bookId, returnDate)
 │     ├── Lookup book in bookById            -> else throw BookNotFoundException
 │     ├── Lookup record in issuedByBookId    -> else throw BookUnavailableException
 │     ├── Validate !returnDate.isBefore(record.getIssueDate())
 │     ├── fine = calculateFine(record.getDueDate(), returnDate)
 │     ├── book.setAvailable(true)
 │     ├── issuedByBookId.remove(key) & issuedRecords.remove(record)
 │     └── saveData() -> FileManager.saveBooks & FileManager.saveIssuedRecords
 └── Print return confirmation + fine summary (₹0.00 or ₹<amount>)
```

---

## Option 8: Display Currently Issued Books
```text
Main.handleDisplayIssuedBooks()
 ├── Library.getIssuedRecords()
 ├── If empty -> print "No books are currently issued."
 └── Else -> for each IssuedRecord:
       ├── Resolve Book Title from bookById
       ├── Resolve Member Name from memberById
       └── Print Book ID, Title, Member ID, Member Name, Issue Date, Due Date, Status/Fine
```

---

## Option 9: Calculate / Check Late Return Fine
```text
Main.handleCalculateFine()
 ├── InputValidator.readNonEmptyString(scanner, "Book ID")
 ├── InputValidator.readDateOrDefault(scanner, "Check Fine As Of Date (YYYY-MM-DD, Enter for today)", LocalDate.now())
 ├── Library.checkFineForBook(bookId, asOfDate)
 │     ├── Lookup book & active IssuedRecord (throw if not found / not issued)
 │     └── Return calculateFine(record.getDueDate(), asOfDate)
 └── Display Issue Date, Due Date, Overdue Days, and Applicable Fine (₹)
```
