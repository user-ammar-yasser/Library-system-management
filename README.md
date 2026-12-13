# Library Management System (Java OOP)

A console-based library management system written in pure Java. It was built to practice the core Object-Oriented Programming concepts in one realistic project.

Members can borrow and return items (books, magazines, DVDs), each item type has its own loan period and late-fee rule, and the library enforces membership limits.

## Class Diagram

![Class Diagram](class-diagram.png)

A PDF version is available in [`class-diagram.pdf`](class-diagram.pdf).

## Features

- Add items and register members (duplicate IDs are rejected)
- Borrow and return items with automatic loan tracking
- Late fees calculated per item type
- Membership types with different borrowing limits
- Search items by title (optionally filtered by year) and match members by name or email
- Input validation and custom exceptions

## Business Rules

| Item | Loan period | Late fee per day |
|---|---|---|
| Book | 14 days | 1.0 |
| Magazine | 7 days | 0.5 |
| DVD | 3 days | 5.0 |

| Membership | Max items |
|---|---|
| STUDENT | 3 |
| REGULAR | 5 |
| PREMIUM | 10 |

## OOP Concepts Used

| Concept | Where |
|---|---|
| Encapsulation | Private fields, getters/setters with validation, unmodifiable list returned from `Member.getBorrowedItems()` |
| Inheritance | `Book`, `Magazine`, `DVD` extend `LibraryItem`; `Member`, `Librarian` extend `Person` |
| Abstraction | `LibraryItem` and `Person` are abstract classes |
| Polymorphism | `calculateLateFee()` and `displayInfo()` behave differently per subclass |
| Interfaces | `Searchable`, `Borrowable`, `Payable` |
| Method overriding | `displayInfo()`, `calculateLateFee()`, `getLoanPeriodDays()` |
| Method overloading | `Library.searchByTitle(String)` and `searchByTitle(String, int)` |
| Composition / Aggregation | `Loan` holds a `Member` and a `LibraryItem`; `Library` holds the collections |
| `static` / `final` | Loan counter, fee and loan-period constants |
| Enums with fields | `MembershipType` (with `maxItems`), `ItemType` |
| Custom checked exceptions | `ItemNotAvailableException`, `MemberLimitExceededException`, `ItemNotFoundException` |
| Collections | `ArrayList` |
| `equals` / `hashCode` / `toString` | `Book`, `Member` |

## Project Structure

```
src/
├── LibraryItem.java          (abstract)
├── Book.java
├── Magazine.java
├── DVD.java
├── Person.java               (abstract)
├── Member.java
├── Librarian.java
├── Loan.java
├── Library.java
├── Searchable.java           (interface)
├── Borrowable.java           (interface)
├── Payable.java              (interface)
├── MembershipType.java       (enum)
├── ItemType.java             (enum)
├── ItemNotAvailableException.java
├── MemberLimitExceededException.java
├── ItemNotFoundException.java
└── Main.java                 (demo scenario)
```

## How to Run

Requires JDK 17 or newer.

```bash
cd src
javac *.java
java Main
```

`Main` runs a demo scenario: successful borrow, borrowing an unavailable item, exceeding the member limit, item not found, returning items, searching, and polymorphic late-fee calculation.

## Validation Rules

- Item ID: exactly 4 characters (e.g. `B001`)
- Phone: Egyptian format, `01` followed by 9 digits
- Email: must contain `@`
- Year, pages, issue number, duration: must be greater than 0

## Possible Improvements

- Save and load data from files or a database (JDBC)
- Interactive console menu using `Scanner`
- Reservation system for unavailable items
- Unit tests with JUnit
