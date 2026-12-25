# Safe File I/O Specification

Rules implemented in `src/util/FileManager.java` to ensure persistence reliability and zero data loss.

---

## 1. Directory & File Initialization
- On startup, `FileManager.ensureDataFilesExist()` calls:
  1. `Files.createDirectories(dataDir)` if `data/` does not exist.
  2. For each file (`books.txt`, `members.txt`, `issued.txt`): if `!Files.exists(path)`, creates an empty file via `Files.createFile(path)`.
- Result: First-time launches or deleted data files never crash the application with `NoSuchFileException` / `FileNotFoundException`.

---

## 2. Atomic Write Strategy
Direct overwriting (`new FileWriter(file, false)`) truncates the file before writing new bytes; a crash mid-write would destroy the data file.  
Instead, `FileManager.writeLinesAtomically(Path target, List<String> lines)` performs:
1. Create a temporary sibling file in the same directory (e.g., `books.txt.tmp`).
2. Write all serialized lines in **UTF-8** via `Files.newBufferedWriter(tempFile, StandardCharsets.UTF_8)`.
3. Move `tempFile` over `target` using:
   ```java
   Files.move(tempFile, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
   ```
   *(With a fallback to `Files.move(tempFile, target, StandardCopyOption.REPLACE_EXISTING)` if the underlying filesystem does not support `ATOMIC_MOVE`.)*
4. Clean up `tempFile` in a `finally` block if an error occurs before move completes.

---

## 3. Resilient Parsing on Read
- Reads using `Files.newBufferedReader(file, StandardCharsets.UTF_8)`.
- Ignores blank lines and comment lines (`line.startsWith("#")`).
- Validates expected column count per file (`5` for `books.txt`, `3` for `members.txt`, `4` for `issued.txt`) and date/boolean format.
- If a corrupted/malformed line is encountered:
  - Logs a clear warning with filename and line number to `System.err`.
  - Skips only the malformed line and continues loading valid records.

---

## 4. Save Frequency
- State-changing operations (`addBook`, `registerMember`, `issueBook`, `returnBook`) call `saveData()` immediately after in-memory structures succeed.
- Option `0` (`Save & Exit`) performs a final `saveData()` before terminating.
