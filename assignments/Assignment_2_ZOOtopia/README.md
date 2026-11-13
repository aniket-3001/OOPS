# Assignment 2: ZOOtopia

**Status: not solved.** This folder holds the original problem statement (`Assignment_2_ZOOtopia.pdf`, unmodified) and a checklist of what the statement asks for, with pointers to the notes. It deliberately contains **no design, class list, or code**: that part is yours.

**Topics named in the statement:** Interfaces, Polymorphism and the Object class (modules 03, 04 and 05).

## Good programming practices required by the statement
- [ ] Fields are `private` unless there is a good reason otherwise.
- [ ] Every field has a getter and a setter.
- [ ] Methods are `public` unless there is a good reason (helper methods need not be).
- [ ] Every class is `public`.
- [ ] Comments on classes and methods, except getters and setters.
- [ ] Naming conventions for classes, fields, methods, objects, variables and constants.
- [ ] Use OOP principles (**interfaces, inheritance, abstract classes, polymorphism**) to design the application.
- [ ] A command-line interface where you can enter as **admin** or as a **visitor**.
- [ ] Build with **Maven** (the course expects Maven projects; see module 14).

## Admin functionality
- [ ] Log in with a username and password compared against **constants with fixed values**.
- [ ] **Manage attractions/events:** view, add, modify, remove; each attraction has a unique ID; attractions are free for premium members, basic members buy a ticket at a fixed price per attraction.
- [ ] **Schedule events:** open/closed status of attractions, the entry ticket price, and a count of ticketed visitors per attraction.
- [ ] **Manage animals:** add, update, remove. Three types: mammals, amphibians, reptiles, with **at least 2 kinds of animal per type**; a new animal must belong to one of the three categories.
- [ ] **Set discounts:** minors (<18) get 10% off tickets and membership; senior citizens (>60) get 20% off tickets and membership; the admin can add or remove discounts.
- [ ] **Set special deals:** more than 2 attractions bought gives 15% off the total; more than 3 gives 30% off the total; applied automatically; the admin can add or remove them.
- [ ] **View visitor stats:** number of visitors, revenue, popular attractions.
- [ ] **View feedback** left by visitors.

## Visitor functionality
- [ ] **Register** with name, age, phone number, balance, email and password.
- [ ] **Log in** with email and password.
- [ ] **Explore the zoo:** browse attractions and learn about animals.
- [ ] **Buy membership:** Basic or Premium.
- [ ] **Buy tickets:** only basic members; any number of attractions; special deals apply; a ticket is **one-time use** and invalid after the visit.
- [ ] **View discounts** and **apply discount codes** if eligible.
- [ ] **Visit animal:** choose to feed (the animal makes its noise, e.g. a lion roars) or read about it (a short passage about its history).
- [ ] **Visit attractions/events:** access depends on membership level and ticket; a simple welcome statement counts as a visit.
- [ ] **Provide feedback** (the sample limits it to 200 characters).
- [ ] The PDF contains a complete **sample run** with the exact menu structure.

## Things to read carefully in the statement (not answers)
- The special-deal rule in the text ("more than 2", "more than 3") is not worded exactly like the special-deals list in the sample run. Read both and decide how to treat the boundaries.
- Check which actions are allowed to which kind of member, and how the balance changes in the sample run.
- The sample shows amounts with both `$` and `₹`; pick one consistently.

## Concepts you will need (see the notes)
| Concept | Where in the notes |
|---|---|
| Encapsulation, access modifiers, getters/setters, constants (`static final`) | module 01, Classes and Objects |
| Interfaces, default methods, programming to an interface | module 03, Interfaces, Polymorphism and Lambdas |
| Polymorphism, dynamic binding, `instanceof`, casting | module 03 |
| Inheritance, `super`, abstract classes and methods | module 04, Inheritance, Immutability, Records and Enums |
| `equals`, `hashCode`, `toString`, `Comparable`/`Comparator` | module 05, The Object Class |
| Collections to hold visitors, attractions, animals, deals | module 08, Collections, Streams and Optional |
| Exceptions for invalid input | module 07, Exceptions, Assertions and Logging |
| Maven project | module 14, Maven and Development Tools |
| `enum`s for fixed categories and levels, `record`s for small immutable values, `Optional` for lookups that may fail (login, search by id), streams for statistics | module 04 (records, enums); module 08 (`Optional`, streams) |
| Replaceable behaviour behind an interface (the Strategy and Template Method patterns), and when inheritance is and is not appropriate (Liskov Substitution) | module 12, Design Patterns; module 15, SOLID and Low-Level Design |
| Immutability and defensive copies when exposing lists; `equals`/`hashCode` for objects used as keys | module 04; module 05; module 08, section 8 (inside the collections) |
| Unit tests with JUnit 5 for the stated rules | module 10, Inner Classes and Unit Testing |

## Self-review checklist (use it after you have written your own solution)
- [ ] Every item in "Good programming practices" holds for **every** class (private fields with getters/setters, public classes, comments, naming).
- [ ] Interfaces, abstract classes and polymorphism are used where the statement asks for them, and you can say why each was chosen.
- [ ] Each stated rule (membership access, discount percentages and eligibility, special-deal thresholds, ticket single use, at least 2 kinds per animal type) has a test that would fail if the rule were broken, including the boundary values (age 17/18, 60/61, 2/3/4 attractions).
- [ ] Wrong input in every menu is handled; balances never go negative and are updated consistently.
- [ ] `equals`, `hashCode` and `toString` are overridden where objects are compared, stored in sets/maps or printed (module 05).
- [ ] The project builds with `mvn clean package` from a clean checkout and your sample run follows the menu structure in the PDF.
