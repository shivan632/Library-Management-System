# Project Glossary

Standardized terminology used across specifications, source code, and the project report.

| Term | Definition |
|------|------------|
| **LibraryItem** | Abstract base class in `model` representing any borrowable catalog entity (`id`, `title`, `available`). |
| **Book** | Concrete subclass of `LibraryItem` adding `author` and `publisher`. |
| **Member** | A registered library user (`memberId`, `name`, `contactDetails`) eligible to borrow books. |
| **Availability** | Boolean status (`true` = Available on shelf, `false` = Currently Issued) tracked on `LibraryItem` and synchronized with `issued.txt`. |
| **Issue** | Transaction assigning an available `Book` to a registered `Member`, creating an `IssuedRecord` with an `issueDate` and `dueDate` (`+14` days). |
| **Return** | Transaction closing an active `IssuedRecord`, marking the `Book` available again, and computing any applicable late fine. |
| **IssuedRecord** | Entity capturing an active loan (`bookId`, `memberId`, `issueDate`, `dueDate`). |
| **Fine** | Monetary penalty (`₹10.00` per overdue day beyond `dueDate`) computed via `FineCalculator`. |
| **Loan Period** | Standard allowed borrowing duration (`DEFAULT_LOAN_DAYS = 14` days). |
| **Normalized ID** | Trimmed uppercase identifier (`id.trim().toUpperCase(Locale.ROOT)`) used as `HashMap` key so lookups like `b001` and `B001` match consistently. |
| **Borrowable** | Service interface defining the `issueBook` and `returnBook` operations. |
| **FineCalculator** | Service interface defining loan-period/rate constants and overloaded `calculateFine` methods. |
| **Atomic Save** | Writing records to a `.tmp` file first and replacing the target `.txt` file via `Files.move` to prevent file corruption on crash. |
