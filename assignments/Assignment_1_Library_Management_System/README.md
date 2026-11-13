# Assignment 1: Library Management System

**Status: not solved.** This folder holds the original problem statement (`Assignment_1_Library_Management_System.pdf`, unmodified) and a checklist of what the statement asks for, with pointers to the notes. It deliberately contains **no design, class list, or code**: that part is yours.

**Topics named in the statement:** Classes, Objects, Encapsulation and Class Relationships (module 02 and module 01).

## What the statement requires

### Deliverable
- [ ] A **menu-driven** console application for a library, usable **as a librarian** or **as a member (student)**.
- [ ] Built and presented with **Maven** (a `pom.xml` is part of the submission); it must compile with Maven.
- [ ] A **README** explaining how to run the code.
- [ ] Input validation, sensible error handling and user-friendly error messages; it should work "for all possible scenarios".
- [ ] OOP principles applied for organisation and readability, with classes for the different entities and functions of the library.

### Rules of the library (as stated)
- [ ] There can be **several copies** of one book; a member can borrow a book only if a copy is available (not issued).
- [ ] A member may hold **at most 2 books** at a time.
- [ ] Due date = **10 days** after the issue date.
- [ ] Fine = **3 rupees per day** after the due date. For testing, **1 second = 1 day**.
- [ ] A late return still returns the book, but a **balance becomes due** on the member.
- [ ] A member with a balance must **pay it before a new book is issued**.
- [ ] The member's **phone number** can serve as a unique identifier.

### Functionalities listed
1. [ ] Add book (title, author, total copies)
2. [ ] Remove book (by book ID)
3. [ ] Register member (name, age, etc.; phone number unique)
4. [ ] Remove member (by ID; username/phone also allowed)
5. [ ] Enter as a member (name + phone; an error message if not registered)
6. [ ] Issue book (only when the penalty is zero; display available books, take book ID)
7. [ ] Return book (display borrowed books, take book ID)
8. [ ] List books (available ones)
9. [ ] List members
10. [ ] Calculate fine (when returned after the due date)
11. [ ] Exit

The statement also lists, for the librarian: view/register/remove members, view/add/remove books, issue a book and collect dues; and for a member: view available books, borrow, return, view own books, pay dues. A sample run (menus, prompts and messages) is in the PDF; study its exact menu structure.

## Things to read carefully in the statement (not answers)
- The sample run shows *each copy* of a book listed with its own book ID. Decide how your model reflects that and keep it consistent.
- The list of functionalities and the menus in the sample run are not identical (for example who can issue a book). Re-read both.
- The sample prints the delay in days and the fine; make sure your fine rule and the time unit agree with the stated rules.

## Concepts you will need (see the notes)
| Concept | Where in the notes |
|---|---|
| Classes, objects, constructors, `static`, access modifiers, encapsulation (private fields, getters/setters) | module 01, Classes and Objects |
| Association, composition (has-a), dependency, multiplicity | module 02, Class Relationships |
| `ArrayList`, `HashMap`, iteration, searching collections | module 08, Collections, Streams and Optional |
| Exceptions for input validation (`InputMismatchException`, custom exceptions, try/catch) | module 07, Exceptions, Assertions and Logging |
| Maven project layout, `pom.xml`, `mvn clean package`, running the jar | module 14, Maven and Development Tools |
| Class diagram to plan the classes | module 11, UML |
| `record`s and `enum`s for simple data and fixed sets of values | module 04, Inheritance, Immutability, Records and Enums |
| `Optional` for "not found" results; `List.copyOf` and unmodifiable views when exposing collections; streams for filtering and listing; what each collection costs | module 08, Collections, Streams and Optional |
| Time handling: `java.time` (`Instant`, `Duration`) | module 01, section 4 |
| Passing a clock/time source in instead of calling the system clock everywhere (it keeps time-based rules testable) | module 15, SOLID and Low-Level Design (the token-bucket example) |
| SOLID, readable class responsibilities, constructor injection | module 15, SOLID and Low-Level Design |
| Unit tests for the stated rules with JUnit 5 (and a test double if you separate input from logic) | module 10, Inner Classes and Unit Testing |
| Logging instead of `System.out` for diagnostics (the menu text itself is output, not logging) | module 07, Exceptions, Assertions and Logging |

## Self-review checklist (use it after you have written your own solution)
- [ ] The project builds from a clean checkout with `mvn clean package` and the README explains how to run it.
- [ ] Every rule in "Rules of the library" has at least one test that would fail if you broke it (due date, fine per day, balance before issue, two-book limit, copies, unique phone number).
- [ ] Invalid input of every kind (letters where a number is expected, empty text, unknown ids, negative numbers) is handled without a stack trace reaching the user.
- [ ] No mutable `static` state shared by unrelated classes; collaborators are passed in.
- [ ] Money and time values use a type and unit you can justify; the 1 second = 1 day rule lives in one place.
- [ ] Classes expose no internal collections directly; equality and `toString` are defined where objects are compared or printed.
- [ ] Your sample run matches the menu structure and messages in the PDF.
