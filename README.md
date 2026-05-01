# LLD: Library Management System

## Problem Statement
Design a library system supporting book catalog, member management, checkouts, returns, and fines.

## Key Classes
| Class | Responsibility |
|-------|---------------|
| `Library` | Singleton — orchestrates all operations |
| `Catalog` | Stores and searches books and book items |
| `Book` | Metadata (ISBN, title, authors) |
| `BookItem` | Physical copy with barcode and availability status |
| `Member` | Library member with borrow limit (5 books) |

## Design Patterns Used
- **Singleton** — `Library` single instance
- **Repository** — `Catalog` handles all search/retrieval
- **Domain Model** — `BookItem` owns checkout/return/fine logic

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.lld.library.Main
```
