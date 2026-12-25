package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import service.FineCalculator;

/**
 * Represents an active borrowing transaction linking a {@link Book} and a {@link Member}.
 */
public class IssuedRecord {

    private final String bookId;
    private final String memberId;
    private final LocalDate issueDate;
    private final LocalDate dueDate;

    /**
     * Constructs an issue record using the default loan period from {@link FineCalculator}.
     *
     * @param bookId    ID of the issued book
     * @param memberId  ID of the borrowing member
     * @param issueDate date the book was issued
     */
    public IssuedRecord(String bookId, String memberId, LocalDate issueDate) {
        this(bookId, memberId, issueDate, issueDate.plusDays(FineCalculator.DEFAULT_LOAN_DAYS));
    }

    /**
     * Constructs an issue record with explicit issue and due dates.
     *
     * @param bookId    ID of the issued book
     * @param memberId  ID of the borrowing member
     * @param issueDate date the book was issued
     * @param dueDate   scheduled return date
     */
    public IssuedRecord(String bookId, String memberId, LocalDate issueDate, LocalDate dueDate) {
        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        if (issueDate == null || dueDate == null) {
            throw new IllegalArgumentException("Issue date and due date cannot be null.");
        }
        if (dueDate.isBefore(issueDate)) {
            throw new IllegalArgumentException("Due date cannot be earlier than issue date.");
        }
        this.bookId = bookId.trim();
        this.memberId = memberId.trim();
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Checks whether the book is overdue as of the supplied reference date.
     *
     * @param referenceDate date to evaluate against the due date
     * @return {@code true} if {@code referenceDate} is after {@code dueDate}
     */
    public boolean isOverdue(LocalDate referenceDate) {
        return getOverdueDays(referenceDate) > 0;
    }

    /**
     * Computes non-negative overdue days relative to a reference date.
     *
     * @param referenceDate date to evaluate against the due date
     * @return number of overdue days (0 if not overdue)
     */
    public long getOverdueDays(LocalDate referenceDate) {
        if (referenceDate == null) {
            throw new IllegalArgumentException("Reference date cannot be null.");
        }
        return Math.max(0L, ChronoUnit.DAYS.between(dueDate, referenceDate));
    }

    @Override
    public String toString() {
        return String.format(
                "IssuedRecord [BookID=%s, MemberID=%s, IssueDate=%s, DueDate=%s]",
                bookId, memberId, issueDate, dueDate
        );
    }
}
