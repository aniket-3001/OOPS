# OOPS (Advanced Programming) in Java: study modules

One folder per topic. Each module folder has a **PDF of book-style notes** (concepts, worked examples, and the relevant questions from the quizzes, tutorials, practice sheets and lectures, each followed immediately by its solution) and a `code/` folder with the Java (and other) files used to verify the answers. The two course assignments are in the separate top-level `assignments/` folder.

The notes follow the course order, but **the dated parts of the course have been replaced by their modern equivalents inside the same module**, and a few topics that working Java developers (and interviews) expect are added where they belong. Nothing is taught twice.

| # | Module | Notes (PDF) | What is in it beyond the original course material | Related assignment |
|---|---|---|---|---|
| 00 | Introduction to OOP | `00_Introduction_to_OOP/…` | | – |
| 01 | Classes and objects | `01_Classes_and_Objects/…` | `var`, text blocks, `switch` expressions, `java.time`, `Objects.requireNonNull`, `Optional` for absent values | – |
| 02 | Class relationships | `02_Class_Relationships/…` | | Assignment 1 |
| 03 | Interfaces, polymorphism and lambdas | `03_Interfaces_Polymorphism_and_Lambdas/…` | functional interfaces, lambdas, method references, `java.util.function` | – |
| 04 | Inheritance, immutability, records and enums | `04_Inheritance_Immutability_Records_and_Enums/…` | records, enums, sealed types, pattern matching | – |
| 05 | The Object class | `05_The_Object_Class/…` | copy constructors, defensive copies and records **replace** `clone()` (kept only as a short legacy note with its quiz questions) | Assignment 2 |
| 06 | Generic programming | `06_Generic_Programming/…` | | – |
| 07 | Exceptions, assertions and logging | `07_Exceptions_Assertions_and_Logging/…` | SLF4J/Logback logging; assertions kept short | – |
| 08 | Collections, streams and Optional | `08_Collections_Streams_and_Optional/…` | how `HashMap` works, `equals`/`hashCode`, complexity table, pitfalls, immutable collections, **streams**, **`Optional`** | – |
| 09 | I/O, NIO.2, JSON and serialization | `09_IO_NIO_and_Serialization/…` | try-with-resources, `Path`/`Files`, **JSON with Jackson** first; Java serialization kept as a short legacy section | – |
| 10 | Inner classes and unit testing | `10_Inner_Classes_and_Unit_Testing/…` | **JUnit 5** (JUnit 4 only as a reading guide), **Mockito**, test doubles | – |
| 11 | UML | `11_UML/…` | | – |
| 12 | Design patterns | `12_Design_Patterns/…` | Builder; thread-safe Singleton (enum, holder); Strategy with lambdas; which patterns matter today | – |
| 13 | Multithreading and concurrency | `13_Multithreading_and_Concurrency/…` | memory model, atomics, concurrent collections, `BlockingQueue`, deadlock, `Callable`/`Future`, **`CompletableFuture`**, **virtual threads** | – |
| 14 | Maven and development tools | `14_Maven_and_IDEs/…` | fat jar, profiles, multi-module project; IDE and employer-tooling advice | – |
| 15 | SOLID and low-level design | `15_SOLID_and_Low_Level_Design/…` | new topic: SOLID, an LLD method, LRU cache, parking lot, rate limiter | – |
| 16 | JVM basics | `16_JVM_Basics/…` | new topic: bytecode, class loading, heap/stack, string pool, garbage collection, diagnostic tools | – |
| 17 | Dependency injection, HTTP and REST | `17_DI_HTTP_and_REST/…` | new topic: Spring DI, HTTP, REST, JSON | – |


## What was replaced rather than added
- **`clone()` / `Cloneable`** (module 05) is now a short legacy note; the main text teaches immutability, records and copy constructors.
- **JUnit 4** (module 10) is replaced by JUnit 5; the only JUnit 4 left is the wording of one quiz question, whose solution gives the JUnit 5 equivalents.
- **Java serialization** (module 09) comes after JSON and is marked legacy.
- **`finally`-based stream closing** (modules 09) is replaced by try-with-resources.
- **Raw threads and `synchronized`** (module 13) are the foundation, followed in the same module by the tools real code uses.
- **Outdated material is kept only where a course quiz or tutorial question depends on it** (`clone()`, Java serialization and `serialVersionUID`, the `finally` way of closing streams, Flyweight); everything else dated has been removed, and `assert` is cut to a short note.

## Running the Java code
- Plain Java files: put the files of one folder together and run `javac *.java && java Main` (the notes name the main class of each example). Some examples (records, sealed types, pattern-matching `switch`, virtual threads) need Java 21 or newer: compile with `javac --release 21`.
- Maven projects: `14_Maven_and_IDEs/code/my-app` and `multi-module/parent`, `10_Inner_Classes_and_Unit_Testing/code/junit_demo` and `orders_testing`, `07_Exceptions_Assertions_and_Logging/code/logging`, `09_IO_NIO_and_Serialization/code/json_demo`, `17_DI_HTTP_and_REST/code/di_rest`: run `mvn test` or `mvn package` (and `mvn compile exec:java` for the demo programs) inside the project folder.
- `09_IO_NIO_and_Serialization/code/versionid/demo.sh` shows the `InvalidClassException` with a default `serialVersionUID`.

## The assignments are not solved
`assignments/Assignment_1_Library_Management_System/` and `assignments/Assignment_2_ZOOtopia/` contain only the original problem statement, a requirements/concepts checklist with pointers to the notes, and a self-review checklist to use after you have written your own solution. There is no design and no code.

## Notes on the answers
- Every answer that has code behind it was checked by running that code (Java 25, Maven 3.10). The Maven projects were actually built and their tests run.
- Where a printed answer key, slide or tutorial disagreed with what the code does, the notes say so and give the verified answer. Examples: the Quiz-4 coding rubric mixes `int` with a `long` getter and does not compile as printed (a corrected version is in module 13); a `Handler.run` that throws a checked exception does not compile; a tutorial note claims a type parameter cannot replace `?`, but `<T extends Number>` works; a Dice slide has undeclared variables.
- **Maven/IDE links:** module 14 adds the material from the Maven in 5 minutes, TutorialsPoint and vogella guides, and a paraphrase of the dev.to IDE comparison (a short 2020 opinion post, with caveats). Module 07 adds the material from the GeeksforGeeks exceptions article.
- Course logistics (grading, plagiarism text, repository rules, quiz schedule) and project material are deliberately left out; student names and contact details do not appear in the notes. Questions marked "Quick check (added)" are extra practice items, not from the original files.
- Statements about employer-specific tooling (for example build systems) are general knowledge and should be checked against your team's actual setup.
