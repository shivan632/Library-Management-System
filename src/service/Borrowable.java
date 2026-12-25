package service;

import exception.BookNotFoundException;
import exception.BookUnavailableException;
import exception.MemberNotFoundException;
import java.time.LocalDate;
import model.IssuedRecord;

/**
 * Defines circulation operations for issuing and returning library items.
 */
public interface Borrowable {

    /**
     * Issues an available book to a registered member.
     *
     * @param bookId   target book ID
     * @param memberId borrowing member ID
     * @return the newly created {@link IssuedRecord}
     * @throws BookNotFoundException    if the book ID does not exist
     * @throws BookUnavailableException if the book is already issued
     * @throws MemberNotFoundException  if the member ID is not registered
     */
    IssuedRecord issueBook(String bookId, String memberId)
            throws BookNotFoundException, BookUnavailableException, MemberNotFoundException;

    /**
     * Returns an issued book using the current system date and computes any late fine.
     *
     * @param bookId ID of the book being returned
     * @return applicable late return fine in Rs.
     * @throws BookNotFoundException    if the book ID does not exist
     * @throws BookUnavailableException if the book is not currently issued
     */
    double returnBook(String bookId)
            throws BookNotFoundException, BookUnavailableException;

    /**
     * Returns an issued book on an explicit return date and computes any late fine.
     *
     * @param bookId     ID of the book being returned
     * @param returnDate actual return date
     * @return applicable late return fine in Rs.
     * @throws BookNotFoundException    if the book ID does not exist
     * @throws BookUnavailableException if the book is not currently issued
     */
    double returnBook(String bookId, LocalDate returnDate)
            throws BookNotFoundException, BookUnavailableException;
}
