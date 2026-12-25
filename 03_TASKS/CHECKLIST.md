# Submission & Viva Checklist

Reference checklist aligned with Dr. Pratik Shrivastava's OOPJ Lab Work Examination email.

---

## 1. Source Code & Application Checks
- [ ] All `.java` source files compile cleanly (`javac -d out -sourcepath src src/Main.java`).
- [ ] All 9 functional features work cleanly from the console menu.
- [ ] All 11 OOP concepts are implemented and cross-referenced in `01_LOGIC/OOP_CONCEPTS_MAP.md`.
- [ ] Sample dataset (`15+` books, members, issued records) loads and persists cleanly in `data/`.
- [ ] `output/screenshots/` contains clear screenshots for:
  - [ ] Main Menu
  - [ ] Add Book & Register Member
  - [ ] Display Available Books
  - [ ] Search Book (by ID and by Title)
  - [ ] Issue Book & Display Issued Books
  - [ ] Return Book & Late Fine Calculation
  - [ ] Error / Exception Handling demo

## 2. Project Report (`docs/Project_Report.pdf`) Sections
- [ ] **1. Project Title** ("Library Management System using Java" + student name, enrolment no., course, coordinator)
- [ ] **2. Introduction and Objectives**
- [ ] **3. Software and Hardware Requirements**
- [ ] **4. OOP Concepts Used** (all 11 concepts explained with code references)
- [ ] **5. System Design and Class Diagram** (`docs/Class_Diagram.png` embedded)
- [ ] **6. Algorithm / Flowchart** (`docs/Flowchart.png` embedded)
- [ ] **7. Description of Modules**
- [ ] **8. Source Code**
- [ ] **9. Output Screenshots**
- [ ] **10. Testing and Results** (test case table + pass results)
- [ ] **11. Conclusion**

## 3. Final Submission (Deadline: 25 December 2026)
- [ ] Email sent to **`pratik.shrivastava@mail.jiit.ac.in`**
  - [ ] Subject line formatted strictly as: `OOPJ Lab Project – <Your Name> – <Enrolment No.>`
  - [ ] Attached complete `.java` source files (or clean zip of `src/` + `data/`)
  - [ ] Attached `Project_Report.pdf`
- [ ] Google Form completed (all mandatory fields + viva slot selected):
  - [ ] `https://forms.gle/hqxggSmshdPpL2PE6`

## 4. Viva Preparation
- [ ] Can run live demo of adding, searching, issuing, returning, and fine calculation.
- [ ] Can explain `LibraryItem` (abstraction) vs `Book` (inheritance) vs `Borrowable`/`FineCalculator` (interfaces).
- [ ] Can show method overloading (`searchBook`, `calculateFine`, constructors) vs overriding (`displayDetails`, `toString`, `issueBook`).
- [ ] Can explain why both `ArrayList` and `HashMap` are used.
- [ ] Can explain custom exceptions and atomic file persistence in `FileManager`.
