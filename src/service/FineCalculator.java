package service;

import java.time.LocalDate;

/**
 * Defines the contract and policy constants for calculating overdue library fines.
 */
public interface FineCalculator {

    /** Standard borrowing duration in days before fines accrue. */
    int DEFAULT_LOAN_DAYS = 14;

    /** Fine charged per overdue day in INR (Rs.). */
    double DAILY_FINE_RATE = 10.0;

    /**
     * Calculates the late fine between a due date and a return/reference date.
     *
     * @param dueDate    the scheduled due date
     * @param returnDate the actual return or evaluation date
     * @return non-negative fine amount in Rs.
     */
    double calculateFine(LocalDate dueDate, LocalDate returnDate);

    /**
     * Calculates the late fine directly from a number of overdue days.
     *
     * @param overdueDays number of days past the due date
     * @return non-negative fine amount in Rs.
     */
    double calculateFine(long overdueDays);
}
