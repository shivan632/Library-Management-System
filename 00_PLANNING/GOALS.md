# Project Goals & Success Criteria

## 1. Engineering Goals
1. **Zero-Error Compilation:** All `.java` files under `src/` compile cleanly using standard `javac` (JDK 17+) with zero warnings or errors and zero external library dependencies.
2. **100% Feature Completeness:** Every one of the 9 required menu operations works end-to-end with clear console prompts, formatted output tables, and accurate state transitions.
3. **Authentic OOP Design:** All 11 required OOP/Java concepts are organically integrated into the architecture (not tacked on artificially) so every class and relationship is easy to justify during the viva.
4. **Reliable File Persistence:** Data added, issued, or returned in one session is accurately written to `data/books.txt`, `data/members.txt`, and `data/issued.txt` and reloaded on the next run.
5. **Crash-Proof Input Handling:** Invalid menu choices, non-numeric inputs, missing IDs, unavailable books, and malformed/missing data files are handled gracefully without unhandled stack traces crashing the app.

## 2. Academic & Viva Goals
1. **Report Completeness:** The final PDF report (`docs/Project_Report.pdf`) strictly includes all 11 required sections:
   - Project Title
   - Introduction and Objectives
   - Software and Hardware Requirements
   - OOP Concepts Used
   - System Design and Class Diagram
   - Algorithm/Flowchart
   - Description of Modules
   - Source Code
   - Output Screenshots
   - Testing and Results
   - Conclusion
2. **Visual Artifacts:** Clear UML Class Diagram, Algorithm Flowchart, and authentic console Output Screenshots captured from running the actual application.
3. **Viva Readiness:** Every class, access modifier, interface, exception, collection choice, and line of fine calculation logic is documented so it can be explained fluently in the online viva.

## 3. Definition of Done (DoD)
- [ ] Project compiles with `build.sh` / `run.bat` and runs cleanly from console.
- [ ] Seed dataset (`15+` books, sample members, active issued records) loads and operates properly.
- [ ] All planned test cases (add, list, search by ID/title, register member, issue, return, issued list, fine calculation, persistence, error paths) pass.
- [ ] Screenshots captured in `output/screenshots/`.
- [ ] `Project_Report.pdf` generated and verified against all 11 sections.
- [ ] Submission checklist (`Email` + `Google Form`) completed before **25 December 2026**.
