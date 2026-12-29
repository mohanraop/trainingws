# trainingws

A collection of Java programs for interview preparation: core Java concepts, data structures, and about 500 classic algorithm problems. Each class is self-contained and most have a `main` method that runs a small demo. There is also a small Spring Boot app that generates QR codes.

## Requirements

- JDK 21
- Maven 3.9+

## Build and test

```bash
mvn clean verify
```

This compiles everything and runs the test suite (JUnit 5, plus the older JUnit 4 tests through the vintage engine).

## Running a demo

Open any class in your IDE and run its `main` method, or from the command line:

```bash
mvn compile
java -cp target/classes com.interview.graph.DijkstraShortestPath
```

## What's inside

### `com.corejava`: core Java concepts

| Package | Topics |
|---|---|
| `basic` | Overriding, overloading (including `main`), arrays, sorting booleans, `for` loop styles, `StringJoiner`, enums, the `Integer` cache, variable scope, CSV writing, date formatting |
| `collection` | Fail-fast vs fail-safe iteration, `hashCode()`/`equals()` contract, `ArrayList`, `HashSet`, streams and parallel streams, `flatMap`, LRU cache |
| `threads` | Daemon threads, deadlock, `volatile`, `wait`/`notify`, `ReentrantLock`, `CyclicBarrier`, `CompletableFuture`, a hand-written thread pool |
| `creational` | Singleton, factory, builder, immutable classes |
| `ds` | Linked lists, binary search trees, LRU cache, searching and sorting (binary search, linear search, insertion sort, selection sort) |
| `jdk17` | Sealed classes and interfaces, pattern-matching `switch`, text blocks |
| `interviewquestions`, `leetcode` | Common interview problems on arrays, strings and linked lists |

### `com.interview`: algorithm problems

| Package | Examples |
|---|---|
| `array` | Kadane's algorithm, trapping rain water, stable marriage, 3-sum/4-sum, sliding windows |
| `binarysearch` | Rotated arrays, median of two sorted arrays, peak element |
| `bits` | Bit tricks, counting bits, next higher number with the same bits |
| `dynamic` | Knapsack, edit distance, LIS, matrix chain multiplication, egg dropping, regex/wildcard matching |
| `graph` | BFS/DFS, Dijkstra, Bellman-Ford, Floyd-Warshall, Kruskal, Prim, Tarjan SCC, bridges, articulation points, topological sort |
| `linklist` | Reversal, merge sort, LRU cache, cycle detection |
| `multiarray` | Matrix traversal, Game of Life, sub-matrix sums |
| `multithreaded` | Bounded blocking queue, thread pool, dependency-ordered task execution |
| `recursion` | N-Queens, Sudoku, permutations and combinations |
| `stackqueue` | Largest histogram, stock span, circular queue |
| `string` | KMP, Rabin-Karp, Z-algorithm, Manacher's palindrome |
| `suffixprefix` | Trie, ternary search tree, suffix tree (Ukkonen) |
| `tree` | Traversals, AVL, red-black tree, B-tree, segment tree, interval tree, Huffman coding |
| `geometry`, `number`, `misc`, `random`, `sort` | Convex hull, closest pair, number theory, reservoir sampling, sorting algorithms |

Algorithm classes include a short Javadoc describing the problem and its time and space complexity.

## Spring Boot app

The QR-code service lives in `com.boot`, `com.controller` and `com.model`.

```bash
mvn spring-boot:run
```

| Method | Path | Description |
|---|---|---|
| `POST` | `/qr` | Body `{"urlToEmbed": "https://example.com"}`; returns a 512×512 PNG QR code |
| `GET` | `/registery` | Returns a sample registry entry |
| `POST` | `/registery/saveComponent` | Accepts a registry entry (stub) |
| `GET` | `/actuator/health` | Health check |

Example:

```bash
curl -X POST localhost:8080/qr -H "Content-Type: application/json" \
     -d '{"urlToEmbed":"https://example.com"}' --output qr.png
```

The app is set up for tracing with Zipkin and metrics with Atlas. If neither is running locally, it still works and logs connection warnings.

## Tech stack

Java 21 · Spring Boot 4.2 · Jackson 3 · Lombok · ZXing · Apache Commons CSV · JUnit 5
