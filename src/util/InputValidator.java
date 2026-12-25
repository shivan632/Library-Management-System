package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Utility class providing safe, line-based console input parsing and field validation.
 */
public final class InputValidator {

    /** Field delimiter reserved for flat-file persistence. */
    public static final String RESERVED_DELIMITER = "|";

    private InputValidator() {
        // Prevent instantiation of utility class.
    }

    /**
     * Prompts until the user enters a non-empty string without reserved file delimiters.
     *
     * @param scanner shared console scanner
     * @param prompt  prompt label shown to the user
     * @return validated trimmed input string
     */
    public static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }
            try {
                validateNoDelimiter(input, "Input");
                return input;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * Prompts until the user enters an integer within {@code [min, max]}.
     *
     * @param scanner shared console scanner
     * @param prompt  prompt label shown to the user
     * @param min     inclusive minimum valid choice
     * @param max     inclusive maximum valid choice
     * @return validated integer option
     */
    public static int readMenuChoice(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(raw);
                if (choice < min || choice > max) {
                    System.out.printf("Invalid input. Please enter a number between %d and %d.%n", min, max);
                    continue;
                }
                return choice;
            } catch (NumberFormatException e) {
                System.out.printf("Invalid input. Please enter a number between %d and %d.%n", min, max);
            }
        }
    }

    /**
     * Reads an ISO-8601 date ({@code YYYY-MM-DD}), or returns {@code defaultDate} on blank input.
     *
     * @param scanner     shared console scanner
     * @param prompt      prompt label shown to the user
     * @param defaultDate fallback date when user presses Enter
     * @return parsed or default {@link LocalDate}
     */
    public static LocalDate readDateOrDefault(Scanner scanner, String prompt, LocalDate defaultDate) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) {
                return defaultDate;
            }
            try {
                return LocalDate.parse(raw);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD (e.g., 2026-12-15) or press Enter for today.");
            }
        }
    }

    /**
     * Rejects strings containing the file delimiter or newline characters.
     *
     * @param value     text value to validate
     * @param fieldName logical field name for error reporting
     */
    public static void validateNoDelimiter(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        if (value.contains(RESERVED_DELIMITER) || value.contains("\n") || value.contains("\r")) {
            throw new IllegalArgumentException(
                    fieldName + " cannot contain '|' or newline characters."
            );
        }
    }

    /**
     * Normalizes an identifier by trimming whitespace and converting to uppercase.
     *
     * @param id raw identifier string
     * @return normalized uppercase ID
     */
    public static String normalizeId(String id) {
        if (id == null) {
            return "";
        }
        return id.trim().toUpperCase(Locale.ROOT);
    }
}
