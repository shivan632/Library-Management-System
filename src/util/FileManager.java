package util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import model.Book;
import model.IssuedRecord;
import model.Member;

/**
 * Handles persistent storage of books, members, and active issue records
 * in UTF-8 pipe-delimited plain-text files.
 */
public class FileManager {

    private static final String DELIMITER = "|";
    private static final String SPLIT_REGEX = "\\|";

    private final Path dataDir;
    private final Path booksFile;
    private final Path membersFile;
    private final Path issuedFile;

    /**
     * Creates a {@code FileManager} bound to the specified data directory.
     *
     * @param dataDirectory path to the directory holding {@code books.txt}, {@code members.txt}, and {@code issued.txt}
     */
    public FileManager(String dataDirectory) {
        this.dataDir = Paths.get(dataDirectory);
        this.booksFile = this.dataDir.resolve("books.txt");
        this.membersFile = this.dataDir.resolve("members.txt");
        this.issuedFile = this.dataDir.resolve("issued.txt");
    }

    /**
     * Ensures the data directory and all three persistence files exist before reading/writing.
     *
     * @throws IOException if directory or file creation fails
     */
    public void ensureDataFilesExist() throws IOException {
        if (!Files.exists(dataDir)) {
            Files.createDirectories(dataDir);
        }
        createFileIfMissing(booksFile);
        createFileIfMissing(membersFile);
        createFileIfMissing(issuedFile);
    }

    /**
     * Loads all valid book records from {@code books.txt}.
     *
     * @return list of loaded {@link Book} objects
     * @throws IOException if reading the file fails
     */
    public List<Book> loadBooks() throws IOException {
        ensureDataFilesExist();
        List<Book> loaded = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(booksFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] tokens = trimmed.split(SPLIT_REGEX, -1);
                if (tokens.length != 5) {
                    System.err.printf("Warning: Skipping malformed line %d in books.txt (expected 5 fields).%n", lineNum);
                    continue;
                }
                try {
                    String id = tokens[0].trim();
                    String title = tokens[1].trim();
                    String author = tokens[2].trim();
                    String publisher = tokens[3].trim();
                    boolean available = Boolean.parseBoolean(tokens[4].trim());
                    loaded.add(new Book(id, title, author, publisher, available));
                } catch (IllegalArgumentException e) {
                    System.err.printf("Warning: Skipping invalid book at line %d in books.txt: %s%n", lineNum, e.getMessage());
                }
            }
        }
        return loaded;
    }

    /**
     * Saves all books to {@code books.txt} atomically.
     *
     * @param books list of books to persist
     * @throws IOException if writing fails
     */
    public void saveBooks(List<Book> books) throws IOException {
        ensureDataFilesExist();
        List<String> lines = new ArrayList<>(books.size());
        for (Book book : books) {
            lines.add(String.join(
                    DELIMITER,
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getPublisher(),
                    String.valueOf(book.isAvailable())
            ));
        }
        writeLinesAtomically(booksFile, lines);
    }

    /**
     * Loads all valid member records from {@code members.txt}.
     *
     * @return list of loaded {@link Member} objects
     * @throws IOException if reading fails
     */
    public List<Member> loadMembers() throws IOException {
        ensureDataFilesExist();
        List<Member> loaded = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(membersFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] tokens = trimmed.split(SPLIT_REGEX, -1);
                if (tokens.length != 3) {
                    System.err.printf("Warning: Skipping malformed line %d in members.txt (expected 3 fields).%n", lineNum);
                    continue;
                }
                try {
                    loaded.add(new Member(tokens[0].trim(), tokens[1].trim(), tokens[2].trim()));
                } catch (IllegalArgumentException e) {
                    System.err.printf("Warning: Skipping invalid member at line %d in members.txt: %s%n", lineNum, e.getMessage());
                }
            }
        }
        return loaded;
    }

    /**
     * Saves all registered members to {@code members.txt} atomically.
     *
     * @param members list of members to persist
     * @throws IOException if writing fails
     */
    public void saveMembers(List<Member> members) throws IOException {
        ensureDataFilesExist();
        List<String> lines = new ArrayList<>(members.size());
        for (Member member : members) {
            lines.add(String.join(
                    DELIMITER,
                    member.getMemberId(),
                    member.getName(),
                    member.getContactDetails()
            ));
        }
        writeLinesAtomically(membersFile, lines);
    }

    /**
     * Loads all valid active issue records from {@code issued.txt}.
     *
     * @return list of loaded {@link IssuedRecord} objects
     * @throws IOException if reading fails
     */
    public List<IssuedRecord> loadIssuedRecords() throws IOException {
        ensureDataFilesExist();
        List<IssuedRecord> loaded = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(issuedFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] tokens = trimmed.split(SPLIT_REGEX, -1);
                if (tokens.length != 4) {
                    System.err.printf("Warning: Skipping malformed line %d in issued.txt (expected 4 fields).%n", lineNum);
                    continue;
                }
                try {
                    String bookId = tokens[0].trim();
                    String memberId = tokens[1].trim();
                    LocalDate issueDate = LocalDate.parse(tokens[2].trim());
                    LocalDate dueDate = LocalDate.parse(tokens[3].trim());
                    loaded.add(new IssuedRecord(bookId, memberId, issueDate, dueDate));
                } catch (DateTimeParseException | IllegalArgumentException e) {
                    System.err.printf("Warning: Skipping invalid record at line %d in issued.txt: %s%n", lineNum, e.getMessage());
                }
            }
        }
        return loaded;
    }

    /**
     * Saves all active issue records to {@code issued.txt} atomically.
     *
     * @param records list of active issue records to persist
     * @throws IOException if writing fails
     */
    public void saveIssuedRecords(List<IssuedRecord> records) throws IOException {
        ensureDataFilesExist();
        List<String> lines = new ArrayList<>(records.size());
        for (IssuedRecord record : records) {
            lines.add(String.join(
                    DELIMITER,
                    record.getBookId(),
                    record.getMemberId(),
                    record.getIssueDate().toString(),
                    record.getDueDate().toString()
            ));
        }
        writeLinesAtomically(issuedFile, lines);
    }

    private void createFileIfMissing(Path filePath) throws IOException {
        if (!Files.exists(filePath)) {
            Files.createFile(filePath);
        }
    }

    private void writeLinesAtomically(Path target, List<String> lines) throws IOException {
        Path tempFile = target.resolveSibling(target.getFileName().toString() + ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)) {
                for (String line : lines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            try {
                Files.move(tempFile, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(tempFile, target, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
