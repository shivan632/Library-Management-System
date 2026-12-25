# Agent Instructions & Project Guardrails

These rules govern all code generation, editing, and verification for this project.

---

## 1. Technical Constraints
- **JDK Target:** **JDK 17+** (compiles cleanly with standard `javac`, no preview flags).
- **Zero External Libraries:** Strictly use Java Standard Library (`java.base`: `java.util`, `java.io`, `java.nio.file`, `java.time`). No Maven/Gradle dependencies, no JSON/CSV/DB jars.
- **Console Only:** Pure menu-driven CLI via `System.in` / `System.out`. No Swing, JavaFX, AWT, or web servers.
- **Proper OOP Architecture:** Every class, interface, abstract base class, modifier, and exception must serve a real architectural purpose aligned with `01_LOGIC/CLASS_DESIGN.md` and `01_LOGIC/OOP_CONCEPTS_MAP.md`.

## 2. Implementation Rules
- Follow the exact package layout under `src/`: `model`, `service`, `exception`, `util`, and default/root `Main.java`.
- Never swallow exceptions silently (`catch (Exception e) {}`); always handle meaningfully or surface clear user feedback.
- Always use `try-with-resources` for file streams and `Files.move(..., REPLACE_EXISTING)` for atomic writes.
- Keep `Library` decoupled from `Scanner`/`System.out` so core business logic stays testable and clean; console I/O belongs in `Main` and `InputValidator`.
- Update `01_LOGIC/OOP_CONCEPTS_MAP.md` and `05_AGENT_CONTEXT/CONTEXT_LOG.md` whenever implementation choices refine earlier designs.
