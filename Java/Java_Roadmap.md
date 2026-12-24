# Java Detailed Syllabus: Every Topic with Subtopics

Companion to `Java_Roadmap.md`. Each topic is broken into the subtopics you should cover.

<!-- `[x]` = done, `[ ]` = to do -->

## Contents

1. [Java Basics](#level-1-java-basics)
2. [Object-Oriented Programming](#level-2-object-oriented-programming)
3. [Core Java APIs](#level-3-core-java-apis)
4. [Collections and Generics](#level-4-collections-and-generics)
5. [Java 8+ Features](#level-5-java-8-features)
6. [Multithreading and Concurrency](#level-6-multithreading-and-concurrency)
7. [File I/O and Utilities](#level-7-file-io-and-utilities)
8. [JVM Internals and Performance](#level-8-jvm-internals-and-performance)
9. [Database and Advanced Java](#level-9-database-and-advanced-java)
10. [Build Tools, Git and Testing](#level-10-build-tools-git-and-testing)
11. [Spring Boot and Hibernate](#level-11-spring-boot-and-hibernate)
12. [Design Patterns and Architecture](#level-12-design-patterns-and-architecture)
13. [Microservices, DevOps and Cloud](#level-13-microservices-devops-and-cloud)
14. [Frontend](#level-14-frontend)
15. [DSA and Interview Preparation](#level-15-dsa-and-interview-preparation)

---

# Level 1: Java Basics

## 1.1 Introduction to Java
- [ ] History and features (platform independent, object-oriented, secure, robust, multithreaded)
- [ ] JDK vs JRE vs JVM
- [ ] Compilation and execution flow (`.java` → `.class` bytecode → JVM)
- [ ] Java editions: SE, EE (Jakarta EE), ME
- [ ] Installing JDK, setting `PATH` and `JAVA_HOME`
- [ ] Setting up an IDE (IntelliJ / Eclipse / VS Code)
- [ ] First program: `Hello World` and its parts (`class`, `public static void main`, `System.out.println`)
- [ ] Compiling and running from the command line (`javac`, `java`)
- [ ] Comments: single-line, multi-line, Javadoc
- [ ] Naming conventions (class, method, variable, constant, package)

## 1.2 Variables and Data Types
- [ ] What is a variable: declaration, initialization, assignment
- [ ] Primitive types: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean` (sizes and ranges)
- [ ] Reference types: String, arrays, objects
- [ ] Literals: integer, floating, char, string, boolean, binary/octal/hex, underscores in numbers
- [ ] Default values of variables
- [ ] Types of variables: local, instance, static
- [ ] Identifiers and keywords, reserved words
- [ ] `var` (local type inference)
- [ ] Constants with `final`

## 1.3 Type Conversion and Casting
- [ ] Implicit conversion (widening)
- [ ] Explicit casting (narrowing) and data loss
- [ ] Type promotion in expressions
- [ ] `char` ↔ `int` conversion (ASCII / Unicode)
- [ ] Overflow and underflow

## 1.4 Operators
- [ ] Arithmetic: `+ - * / %`
- [ ] Unary: `++ -- + - !` (pre vs post increment)
- [ ] Assignment and compound assignment: `+= -= *=`
- [ ] Relational: `== != > < >= <=`
- [ ] Logical: `&& || !` and short-circuiting
- [ ] Bitwise: `& | ^ ~ << >> >>>`
- [ ] Ternary operator `? :`
- [ ] `instanceof`
- [ ] Operator precedence and associativity

## 1.4a Input and Output
- [ ] `System.out.print`, `println`, `printf`
- [ ] Format specifiers (`%d %s %.2f %c`)
- [ ] `Scanner`: `nextInt`, `nextLine`, `next`, `nextDouble`
- [ ] The `nextLine()` after `nextInt()` pitfall
- [ ] `BufferedReader` for fast input

## 1.5 Conditional Statements
- [ ] `if`, `if-else`, `else-if` ladder, nested `if`
- [ ] `switch` statement (case, `break`, `default`, fall-through)
- [ ] `switch` with strings and enums
- [ ] Switch expressions (`->`, `yield`)

## 1.6 Loops
- [x] `for` loop (and variations)
- [x] `while` loop
- [x] `do-while` loop
- [x] Enhanced `for-each` loop
- [x] Nested loops
- [x] `break`, `continue`, labeled break/continue
- [x] Infinite loops
- [ ] Pattern printing programs

## 1.7 Arrays
- [ ] Declaring, creating, initializing arrays
- [ ] Accessing elements, `length`, default values
- [ ] Traversing arrays (loop, for-each)
- [ ] `ArrayIndexOutOfBoundsException`
- [ ] 2D arrays and jagged arrays
- [ ] Passing arrays to methods, returning arrays
- [ ] Array of objects
- [ ] `Arrays` utility: `sort`, `fill`, `copyOf`, `copyOfRange`, `equals`, `toString`, `deepToString`, `asList`, `binarySearch`
- [ ] Array copying: `System.arraycopy`, `clone`
- [ ] Common problems: reverse, max/min, sum, search, sort, rotate, remove duplicates

## 1.8 Methods
- [x] Method declaration: modifiers, return type, name, parameters, body
- [x] Calling methods, `return` statement
- [x] Methods with and without parameters / return values
- [x] Method call stack
- [ ] Recursion: base case, recursive case, stack overflow
- [ ] Recursion vs iteration

## 1.9 Class and Object (introduction)
- [x] Defining a class: fields and methods
- [x] Creating objects with `new`
- [x] Reference variable vs object
- [x] Multiple objects, shared references
- [x] Default values of object fields

## 1.10 Pass by Value
- [x] Primitives: copy of the value
- [x] Objects: copy of the reference
- [x] Modifying an object through a parameter vs reassigning the parameter
- [x] Swapping problem

## 1.11 Scope
- [x] Local scope (method, block)
- [x] Instance scope
- [x] Static (class) scope
- [x] Block scope in loops and `if`
- [x] Variable lifetime

## 1.12 Shadowing
- [x] Local variable shadowing a field
- [x] Parameter shadowing a field
- [x] Using `this` to resolve shadowing

## 1.13 Variable-Length Arguments (varargs)
- [x] Syntax `int... nums`
- [x] Varargs treated as an array
- [x] Rules: one per method, must be last parameter
- [x] Varargs with overloading and ambiguity

## 1.14 Method Overloading
- [x] Changing number, type, order of parameters
- [x] Return type alone is not enough
- [x] Type promotion in overload resolution
- [x] Overloading with `null` and wrapper types
- [x] Overloading `main`

## 1.15 Static and Instance Methods
- [x] Instance methods: need an object
- [x] Static methods: belong to the class
- [x] Static cannot access instance members directly
- [x] Calling static methods via class name
- [x] `main` is static: why

## 1.16 JVM Memory
- [x] Stack: frames, local variables
- [x] Heap: objects
- [x] Method area / Metaspace: class data, static variables
- [x] String pool (overview)
- [x] Stack vs heap
- [x] `StackOverflowError` and `OutOfMemoryError`

## 1.17 Garbage Collection
- [x] What is GC and why it exists
- [x] When an object becomes eligible (unreachable)
- [x] `System.gc()` and `finalize()` (and why avoid them)
- [x] Mark and sweep idea
- [x] Ways to make an object eligible (null, reassign, scope end)

## 1.18 Anonymous Object
- [x] Creating an object without a reference
- [x] Use cases and limitations

**Practice:** prime check, factorial, Fibonacci, palindrome, Armstrong number, GCD/LCM, array rotation, matrix operations, calculator.

---

# Level 2: Object-Oriented Programming

## 2.1 OOP Concepts Overview
- [x] Procedural vs object-oriented
- [x] Class, object, instance
- [x] The four pillars
- [x] Advantages of OOP

## 2.2 Constructors
- [x] Rules and syntax
- [x] Default constructor
- [x] No-argument and parameterized constructors
- [x] Copy constructor
- [x] Constructor overloading
- [x] Constructor chaining with `this(...)`
- [x] Constructor vs method
- [x] Private constructors (preview for Singleton)

## 2.3 `this` Keyword
- [x] Refer to the current object's fields
- [x] Call another constructor
- [x] Call current object's method
- [x] Pass `this` as argument, return `this`
- [x] `Outer.this` in inner classes

## 2.4 Packages and Imports
- [x] Creating packages, folder structure
- [x] Built-in vs user-defined packages
- [x] `import`, wildcard import, static import
- [x] Fully qualified names
- [x] Naming conventions

## 2.5 Access Modifiers
- [x] `private`, default, `protected`, `public`
- [x] Visibility table
- [x] Where each can be used (class vs members)
- [x] `protected` across packages
- [x] Visibility and overriding

## 2.6 Encapsulation
- [x] Private fields, public getters/setters
- [x] Validation in setters
- [x] Read-only and write-only classes
- [x] Defensive copies for mutable fields
- [ ] Immutable class design

## 2.7 Inheritance
- [x] `extends`, superclass and subclass
- [x] Single, multilevel, hierarchical inheritance
- [x] Why multiple inheritance is not allowed (diamond problem)
- [x] What is and is not inherited
- [x] `super`: constructor, field, method
- [x] Constructor order in inheritance
- [x] Method overriding basics
- [x] `final` with inheritance
- [x] Inheritance vs composition

## 2.8 Polymorphism
- [x] Compile-time polymorphism (overloading)
- [x] Runtime polymorphism (overriding)
- [x] Dynamic method dispatch
- [x] Upcasting and downcasting
- [x] `instanceof`
- [x] Static binding vs dynamic binding
- [x] Covariant return types
- [x] Variables are not polymorphic, static methods are hidden

## 2.9 Abstraction
- [x] Abstract classes and abstract methods
- [x] Rules for abstract classes
- [x] Interfaces: contract, `implements`
- [x] Interface extending interfaces
- [x] Multiple interfaces and conflicts
- [x] Abstract class vs interface
- [ ] Default, static, private methods in interfaces
- [ ] Functional interfaces and marker interfaces

## 2.10 `static` Keyword
- [ ] Static variables (shared across objects)
- [ ] Static methods
- [ ] Static blocks
- [ ] Static nested classes
- [ ] Static imports
- [ ] Static vs instance: memory and access rules
- [ ] Why `main` is static

## 2.11 `final` Keyword
- [ ] Final variables (constants, blank final)
- [ ] Final method (cannot override)
- [ ] Final class (cannot extend)
- [ ] Final parameters
- [ ] `final` vs `finally` vs `finalize`
- [ ] Final reference vs immutable object

## 2.12 Initialization
- [ ] Instance initializer blocks
- [ ] Static initializer blocks
- [ ] Order: static blocks → instance blocks → constructor
- [ ] Order in inheritance (parent first)

## 2.13 Inner Classes
- [ ] Member inner class
- [ ] Static nested class
- [ ] Local inner class
- [ ] Anonymous inner class
- [ ] Accessing outer members
- [ ] When to use each

## 2.14 `Object` Class
- [ ] Parent of all classes
- [ ] `toString()`
- [ ] `equals()` vs `==`
- [ ] `hashCode()` and the equals-hashCode contract
- [ ] `clone()`: shallow vs deep copy
- [ ] `getClass()`, `finalize()`

## 2.15 Relationships Between Classes
- [ ] Association
- [ ] Aggregation (has-a, weak)
- [ ] Composition (has-a, strong)
- [ ] Dependency
- [ ] Is-a vs has-a
- [ ] Coupling and cohesion

---

# Level 3: Core Java APIs

## 3.1 Strings
- [ ] String creation: literal vs `new`
- [ ] String pool and `intern()`
- [ ] Immutability and why
- [ ] `==` vs `equals()` vs `compareTo()`
- [ ] Common methods: `length`, `charAt`, `substring`, `indexOf`, `contains`, `replace`, `split`, `trim`, `strip`, `toUpperCase`, `isEmpty`, `isBlank`, `join`, `repeat`
- [ ] `StringBuilder` vs `StringBuffer` vs `String`
- [ ] String formatting: `format`, `printf`, `formatted`
- [ ] String ↔ char array, String ↔ number conversions
- [ ] Text blocks
- [ ] Common problems: reverse, palindrome, anagram, character count, vowels

## 3.2 Wrapper Classes
- [ ] Wrapper for each primitive
- [ ] Autoboxing and unboxing
- [ ] Integer cache (-128 to 127)
- [ ] `parseInt`, `valueOf`, `toString`
- [ ] Wrapper comparison pitfalls
- [ ] `NullPointerException` when unboxing null

## 3.3 Math and Utility Classes
- [ ] `Math`: `abs`, `pow`, `sqrt`, `max`, `min`, `round`, `ceil`, `floor`, `random`
- [ ] `Random`, `ThreadLocalRandom`
- [ ] `BigInteger` and `BigDecimal`
- [ ] `Objects` utility: `equals`, `hash`, `requireNonNull`
- [ ] `System`: `currentTimeMillis`, `nanoTime`, `getProperty`, `exit`

## 3.4 Exception Handling
- [ ] What is an exception, why handle it
- [ ] Exception hierarchy: `Throwable`, `Error`, `Exception`, `RuntimeException`
- [ ] Checked vs unchecked exceptions
- [ ] `try`, `catch`, `finally`
- [ ] Multiple catch blocks and multi-catch (`|`)
- [ ] Nested try
- [ ] `throw` vs `throws`
- [ ] Custom (user-defined) exceptions
- [ ] try-with-resources and `AutoCloseable`
- [ ] Exception handling with method overriding
- [ ] Exception propagation, stack trace
- [ ] Common exceptions: NPE, ArrayIndexOutOfBounds, ClassCast, NumberFormat, Arithmetic, StackOverflow, OutOfMemory
- [ ] Best practices (do not swallow exceptions, catch specific ones)

## 3.5 Enums
- [ ] Enum declaration and constants
- [ ] Fields, constructors, methods in enums
- [ ] `values()`, `valueOf()`, `ordinal()`, `name()`
- [ ] Enums in `switch`
- [ ] Enum implementing interfaces, abstract methods in enums
- [ ] `EnumMap`, `EnumSet`
- [ ] Enum as Singleton

## 3.5a Annotations
- [ ] Built-in: `@Override`, `@Deprecated`, `@SuppressWarnings`, `@FunctionalInterface`, `@SafeVarargs`
- [ ] Meta-annotations: `@Retention`, `@Target`, `@Documented`, `@Inherited`
- [ ] Creating custom annotations
- [ ] Reading annotations with reflection

## 3.6 Reflection (basics)
- [ ] `Class` object, `getClass()`, `Class.forName()`
- [ ] Inspecting fields, methods, constructors
- [ ] Invoking methods dynamically
- [ ] Use in frameworks (Spring, Hibernate)

## 3.7 Command-Line Arguments and Misc
- [ ] `args` in `main`
- [ ] Varargs recap
- [ ] `instanceof` pattern matching
- [ ] `assert` keyword

---

# Level 4: Collections and Generics

## 4.1 Collections Framework Overview
- [ ] Why collections (vs arrays)
- [ ] Hierarchy: `Iterable` → `Collection` → `List`, `Set`, `Queue`; `Map` separately
- [ ] Common methods: `add`, `remove`, `contains`, `size`, `isEmpty`, `clear`, `addAll`
- [ ] Time complexity of each structure

## 4.2 List
- [ ] `ArrayList`: dynamic array, growth, methods
- [ ] `LinkedList`: doubly linked list, as List and Deque
- [ ] `Vector` and `Stack` (legacy)
- [ ] ArrayList vs LinkedList
- [ ] `List.of()`, `Arrays.asList()` (immutable/fixed-size)
- [ ] Sorting lists, `subList`, `removeIf`, `replaceAll`

## 4.3 Set
- [ ] `HashSet`: uniqueness via `hashCode` and `equals`
- [ ] `LinkedHashSet`: insertion order
- [ ] `TreeSet`: sorted, `NavigableSet`
- [ ] Set operations: union, intersection, difference
- [ ] `Set.of()`

## 4.4 Map
- [ ] `HashMap`: put, get, `getOrDefault`, `putIfAbsent`, `computeIfAbsent`, `merge`
- [ ] Iterating maps: `keySet`, `values`, `entrySet`
- [ ] `LinkedHashMap` (insertion/access order, LRU)
- [ ] `TreeMap` (sorted keys, `NavigableMap`)
- [ ] `Hashtable` (legacy)
- [ ] `HashMap` vs `Hashtable` vs `ConcurrentHashMap`
- [ ] `Map.of()`, `Map.entry()`

## 4.5 Queue and Deque
- [ ] `Queue` operations: `offer`, `poll`, `peek`
- [ ] `PriorityQueue`: min-heap, custom comparator
- [ ] `ArrayDeque` as stack and queue
- [ ] `BlockingQueue` (preview)

## 4.6 Iterators
- [ ] `Iterator` and `ListIterator`
- [ ] `ConcurrentModificationException`
- [ ] Fail-fast vs fail-safe
- [ ] Removing safely during iteration

## 4.7 Sorting and Comparing
- [ ] `Comparable` (natural order, `compareTo`)
- [ ] `Comparator` (custom order, `compare`)
- [ ] `Comparator.comparing`, `thenComparing`, `reversed`
- [ ] `Collections.sort`, `List.sort`

## 4.8 `Collections` Utility Class
- [ ] `sort`, `reverse`, `shuffle`, `max`, `min`, `frequency`, `swap`
- [ ] `unmodifiableList`, `synchronizedList`
- [ ] `binarySearch`, `emptyList`, `singletonList`

## 4.9 Internal Working (very important for interviews)
- [ ] `HashMap`: hashing, buckets, collision handling, treeification, load factor, resizing
- [ ] `equals()` and `hashCode()` contract and effects
- [ ] `ArrayList`: capacity and growth
- [ ] `HashSet` backed by `HashMap`
- [ ] `TreeMap`: red-black tree
- [ ] `ConcurrentHashMap` internals

## 4.10 Concurrent Collections
- [ ] `ConcurrentHashMap`
- [ ] `CopyOnWriteArrayList`, `CopyOnWriteArraySet`
- [ ] `BlockingQueue`: `ArrayBlockingQueue`, `LinkedBlockingQueue`
- [ ] `ConcurrentLinkedQueue`

## 4.11 Generics
- [ ] Why generics: type safety, no casting
- [ ] Generic classes and interfaces
- [ ] Generic methods
- [ ] Bounded type parameters (`extends`)
- [ ] Wildcards: `?`, `? extends T`, `? super T` (PECS rule)
- [ ] Type erasure
- [ ] Restrictions (no primitives, no generic arrays)
- [ ] Diamond operator `<>`

**Practice:** word count, LRU cache, group by, top K frequent, remove duplicates, merge lists, sort objects by multiple fields.

---

# Level 5: Java 8+ Features

## 5.1 Lambda Expressions
- [ ] Syntax and parameters
- [ ] Lambda vs anonymous class
- [ ] Variables captured by lambdas (effectively final)
- [ ] Lambda and `this`

## 5.2 Functional Interfaces
- [ ] `@FunctionalInterface`
- [ ] `Predicate`, `Function`, `Consumer`, `Supplier`
- [ ] `BiPredicate`, `BiFunction`, `BiConsumer`
- [ ] `UnaryOperator`, `BinaryOperator`
- [ ] Primitive variants (`IntPredicate`, etc.)
- [ ] Composing: `andThen`, `compose`, `and`, `or`, `negate`

## 5.3 Method and Constructor References
- [ ] Static method reference
- [ ] Instance method reference (object and type)
- [ ] Constructor reference

## 5.4 Streams API
- [ ] Stream vs collection
- [ ] Creating streams: from collections, arrays, `Stream.of`, `generate`, `iterate`
- [ ] Intermediate: `filter`, `map`, `flatMap`, `distinct`, `sorted`, `limit`, `skip`, `peek`
- [ ] Terminal: `forEach`, `collect`, `reduce`, `count`, `min`, `max`, `anyMatch`, `allMatch`, `noneMatch`, `findFirst`, `findAny`
- [ ] `Collectors`: `toList`, `toSet`, `toMap`, `groupingBy`, `partitioningBy`, `counting`, `summingInt`, `averagingInt`, `joining`
- [ ] Primitive streams: `IntStream`, `LongStream`, `DoubleStream`, `range`
- [ ] Lazy evaluation, short-circuiting
- [ ] Parallel streams: when to use and pitfalls
- [ ] `toList()` (Java 16)

## 5.5 Optional
- [ ] Creating: `of`, `ofNullable`, `empty`
- [ ] `isPresent`, `ifPresent`, `orElse`, `orElseGet`, `orElseThrow`
- [ ] `map`, `flatMap`, `filter`
- [ ] Best practices (not for fields or parameters)

## 5.6 Interface Enhancements
- [ ] Default methods
- [ ] Static methods
- [ ] Private methods (Java 9)
- [ ] Diamond problem and resolution with `X.super.method()`

## 5.7 Date and Time API (`java.time`)
- [ ] `LocalDate`, `LocalTime`, `LocalDateTime`
- [ ] `ZonedDateTime`, `Instant`
- [ ] `Duration` and `Period`
- [ ] `DateTimeFormatter`, parsing and formatting
- [ ] Old `Date`/`Calendar` vs new API

## 5.8 Modern Java (9 to 21)
- [ ] `var` (10)
- [ ] Immutable factory methods: `List.of`, `Set.of`, `Map.of` (9)
- [ ] Text blocks (15)
- [ ] Switch expressions (14)
- [ ] Records (16)
- [ ] Pattern matching for `instanceof` (16) and `switch` (21)
- [ ] Sealed classes and interfaces (17)
- [ ] Record patterns (21)
- [ ] Virtual threads (21)
- [ ] `HttpClient` (11)
- [ ] Modules (JPMS) overview

**Practice:** employee analytics with streams (group by department, highest salary, average, sort, filter).

---

# Level 6: Multithreading and Concurrency

## 6.1 Thread Basics
- [ ] Process vs thread
- [ ] Why multithreading, concurrency vs parallelism
- [ ] Main thread
- [ ] Creating threads: extend `Thread`, implement `Runnable`, `Callable`, lambda
- [ ] `start()` vs `run()`
- [ ] Thread lifecycle: new, runnable, running, blocked, waiting, timed waiting, terminated
- [ ] `sleep`, `join`, `yield`, `interrupt`
- [ ] Thread priority, daemon threads, thread names and IDs

## 6.2 Synchronization
- [ ] Race condition and critical section
- [ ] `synchronized` method and block
- [ ] Object-level vs class-level lock
- [ ] Intrinsic locks / monitors
- [ ] `wait()`, `notify()`, `notifyAll()`
- [ ] Producer-consumer problem
- [ ] Reentrancy

## 6.3 Memory Visibility and Atomicity
- [ ] `volatile` keyword
- [ ] Atomicity vs visibility vs ordering
- [ ] Happens-before and the Java Memory Model
- [ ] Atomic classes: `AtomicInteger`, `AtomicLong`, `AtomicReference`, CAS idea

## 6.4 Concurrency Problems
- [ ] Deadlock: causes, detection, prevention
- [ ] Livelock and starvation
- [ ] Thread safety, immutable objects
- [ ] Thread-safe singleton (double-checked locking)

## 6.5 Executor Framework
- [ ] `Executor`, `ExecutorService`
- [ ] Thread pools: fixed, cached, single, scheduled, work stealing
- [ ] `submit` vs `execute`
- [ ] `Future`: `get`, `cancel`, `isDone`
- [ ] `invokeAll`, `invokeAny`
- [ ] Shutdown: `shutdown`, `shutdownNow`, `awaitTermination`
- [ ] `ThreadPoolExecutor` parameters
- [ ] `ForkJoinPool`

## 6.6 `CompletableFuture`
- [ ] `supplyAsync`, `runAsync`
- [ ] `thenApply`, `thenAccept`, `thenCompose`, `thenCombine`
- [ ] `allOf`, `anyOf`
- [ ] Exception handling: `exceptionally`, `handle`

## 6.7 Locks and Synchronizers
- [ ] `ReentrantLock`, `tryLock`, fairness
- [ ] `ReadWriteLock`, `StampedLock`
- [ ] `Condition`
- [ ] `CountDownLatch`, `CyclicBarrier`, `Semaphore`, `Phaser`, `Exchanger`

## 6.8 Other
- [ ] `ThreadLocal`
- [ ] Thread-safe collections
- [ ] Virtual threads and structured concurrency (Java 21)
- [ ] Thread dumps and diagnosing issues

**Practice:** producer-consumer, print odd/even with two threads, dining philosophers, bank transfer without deadlock, parallel sum.

---

# Level 7: File I/O and Utilities

## 7.1 File Handling
- [ ] `File` class: create, delete, list, check
- [ ] Byte streams: `FileInputStream`, `FileOutputStream`
- [ ] Character streams: `FileReader`, `FileWriter`
- [ ] Buffered streams: `BufferedReader`, `BufferedWriter`
- [ ] `PrintWriter`, `Scanner` for files
- [ ] try-with-resources for streams
- [ ] NIO and NIO.2: `Path`, `Paths`, `Files.readAllLines`, `Files.write`, `Files.walk`
- [ ] Channels and buffers (overview)

## 7.2 Serialization
- [ ] `Serializable`, `ObjectOutputStream`, `ObjectInputStream`
- [ ] `transient` keyword
- [ ] `serialVersionUID`
- [ ] Serialization with inheritance
- [ ] `Externalizable`
- [ ] Security issues and alternatives (JSON)

## 7.3 Data Formats
- [ ] JSON with Jackson / Gson (serialize, deserialize)
- [ ] CSV reading and writing
- [ ] Properties files, `Properties` class
- [ ] XML basics (overview)

## 7.4 Regular Expressions
- [ ] `Pattern` and `Matcher`
- [ ] Common patterns: email, phone, digits
- [ ] `matches`, `find`, `group`, `replaceAll`

## 7.5 Logging
- [ ] `java.util.logging` basics
- [ ] SLF4J with Logback / Log4j2
- [ ] Log levels, appenders, formats
- [ ] Why not `System.out.println` in real projects

## 7.6 Networking Basics (optional)
- [ ] `URL`, `HttpURLConnection`
- [ ] `HttpClient` (Java 11)
- [ ] Sockets: `Socket`, `ServerSocket`

---

# Level 8: JVM Internals and Performance

## 8.1 JVM Architecture
- [ ] Class loader subsystem
- [ ] Runtime data areas
- [ ] Execution engine: interpreter, JIT, garbage collector
- [ ] Native method interface

## 8.2 Class Loading
- [ ] Loading, linking (verify, prepare, resolve), initialization
- [ ] Bootstrap, platform, application class loaders
- [ ] Parent delegation model
- [ ] Custom class loaders
- [ ] `ClassNotFoundException` vs `NoClassDefFoundError`

## 8.3 Memory Model in Depth
- [ ] Heap: young (Eden, Survivor), old generation
- [ ] Metaspace
- [ ] Stack frames, PC register, native stack
- [ ] String pool location
- [ ] Escape analysis, stack allocation

## 8.4 Garbage Collection in Depth
- [ ] Reachability, GC roots
- [ ] Algorithms: mark-sweep, mark-compact, copying, generational
- [ ] Minor vs major vs full GC, stop-the-world
- [ ] Collectors: Serial, Parallel, CMS, G1, ZGC, Shenandoah
- [ ] Reference types: strong, soft, weak, phantom
- [ ] GC logs

## 8.5 Performance and Tuning
- [ ] JVM options: `-Xms`, `-Xmx`, `-Xss`, `-XX` flags
- [ ] Memory leaks: causes and detection
- [ ] Heap dumps and thread dumps
- [ ] Tools: `jps`, `jstack`, `jmap`, `jstat`, `jcmd`, VisualVM, JConsole, Java Flight Recorder
- [ ] Profiling and benchmarking (JMH)
- [ ] Common optimization tips (StringBuilder, avoid boxing, right collection)

---

# Level 9: Database and Advanced Java

## 9.1 SQL
- [ ] Database basics: tables, keys (primary, foreign, unique), constraints
- [ ] DDL: `CREATE`, `ALTER`, `DROP`, `TRUNCATE`
- [ ] DML: `INSERT`, `UPDATE`, `DELETE`, `SELECT`
- [ ] Filtering and sorting: `WHERE`, `ORDER BY`, `LIMIT`, `LIKE`, `IN`, `BETWEEN`
- [ ] Aggregates: `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`, `GROUP BY`, `HAVING`
- [ ] Joins: inner, left, right, full, self, cross
- [ ] Subqueries and CTEs
- [ ] Indexes and query performance, `EXPLAIN`
- [ ] Views, stored procedures, triggers
- [ ] Normalization (1NF, 2NF, 3NF), ER diagrams
- [ ] Transactions: ACID, `COMMIT`, `ROLLBACK`, isolation levels

## 9.2 JDBC
- [ ] JDBC architecture and drivers
- [ ] Steps: load driver, connect, create statement, execute, process, close
- [ ] `Statement` vs `PreparedStatement` vs `CallableStatement`
- [ ] SQL injection and prevention
- [ ] `ResultSet` navigation
- [ ] Batch processing
- [ ] Transaction management in JDBC
- [ ] Connection pooling (HikariCP)
- [ ] DAO pattern

## 9.3 HTTP and Web Basics
- [ ] Client-server model
- [ ] HTTP request and response structure
- [ ] Methods: GET, POST, PUT, PATCH, DELETE
- [ ] Status codes (2xx, 3xx, 4xx, 5xx)
- [ ] Headers, cookies, sessions
- [ ] HTTP vs HTTPS, TLS basics
- [ ] REST principles, JSON

## 9.4 Servlets
- [ ] Web container (Tomcat)
- [ ] Servlet lifecycle: `init`, `service`, `destroy`
- [ ] `doGet` and `doPost`
- [ ] `HttpServletRequest` and `HttpServletResponse`
- [ ] Request dispatching: forward vs redirect
- [ ] Session tracking: cookies, `HttpSession`, URL rewriting
- [ ] Filters and listeners
- [ ] `web.xml` and annotations

## 9.5 JSP (overview)
- [ ] JSP lifecycle
- [ ] Scriptlets, expressions, directives
- [ ] JSTL and Expression Language
- [ ] MVC with Servlet + JSP

## 9.6 NoSQL Basics
- [ ] SQL vs NoSQL
- [ ] MongoDB: documents, collections, CRUD
- [ ] Redis: key-value, caching use cases

---

# Level 10: Build Tools, Git and Testing

## 10.1 Git and GitHub
- [ ] `init`, `clone`, `add`, `commit`, `status`, `log`, `diff`
- [ ] Branching: `branch`, `checkout`, `switch`, `merge`
- [ ] `rebase` vs `merge`
- [ ] Remote: `push`, `pull`, `fetch`
- [ ] Resolving merge conflicts
- [ ] `.gitignore`, `stash`, `reset`, `revert`, `cherry-pick`
- [ ] Pull requests and code review
- [ ] Branching strategies (Git Flow, trunk-based)
- [ ] README and good commit messages

## 10.2 Maven (and Gradle)
- [ ] Project structure
- [ ] `pom.xml`: groupId, artifactId, version, dependencies, properties
- [ ] Lifecycle: `clean`, `compile`, `test`, `package`, `install`
- [ ] Repositories: local, central
- [ ] Plugins, profiles, multi-module projects
- [ ] Gradle basics (`build.gradle`)

## 10.3 Testing
- [ ] Unit vs integration vs end-to-end testing
- [ ] JUnit 5: `@Test`, `@BeforeEach`, `@AfterEach`, assertions, `@ParameterizedTest`
- [ ] Mockito: `@Mock`, `when/thenReturn`, `verify`, `@InjectMocks`
- [ ] Test-driven development (TDD)
- [ ] Code coverage (JaCoCo)
- [ ] AssertJ / Hamcrest (optional)

## 10.4 Developer Tooling
- [ ] IDE debugging: breakpoints, step, watch
- [ ] Code quality: SonarLint, Checkstyle
- [ ] Basic Linux commands, shell basics
- [ ] Postman / curl for API testing

---

# Level 11: Spring Boot and Hibernate

## 11.1 Spring Core
- [ ] What is Spring, why use it
- [ ] Inversion of Control (IoC) and Dependency Injection
- [ ] IoC container: `ApplicationContext`, `BeanFactory`
- [ ] Beans: `@Component`, `@Service`, `@Repository`, `@Controller`
- [ ] Injection types: constructor, setter, field
- [ ] `@Autowired`, `@Qualifier`, `@Primary`
- [ ] Bean scopes: singleton, prototype, request, session
- [ ] Bean lifecycle: `@PostConstruct`, `@PreDestroy`
- [ ] Configuration: `@Configuration`, `@Bean`
- [ ] `@Value`, `@PropertySource`

## 11.2 Spring Boot
- [ ] Spring vs Spring Boot
- [ ] Starters and auto-configuration
- [ ] Project creation (Spring Initializr)
- [ ] `@SpringBootApplication`
- [ ] `application.properties` / `application.yml`
- [ ] Profiles (dev, test, prod)
- [ ] `@ConfigurationProperties`
- [ ] Embedded server, DevTools

## 11.3 REST API Development
- [ ] `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, etc.
- [ ] `@PathVariable`, `@RequestParam`, `@RequestBody`
- [ ] `ResponseEntity`, status codes
- [ ] DTOs vs entities, mapping (ModelMapper, MapStruct)
- [ ] Validation: `@Valid`, `@NotNull`, `@Size`, custom validators
- [ ] Global exception handling: `@ControllerAdvice`, `@ExceptionHandler`
- [ ] Pagination and sorting
- [ ] File upload and download
- [ ] API versioning, CORS
- [ ] Swagger / OpenAPI documentation

## 11.3a Hibernate and JPA
- [ ] ORM concept, JPA vs Hibernate
- [ ] Entity mapping: `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, `@Column`
- [ ] Relationships: `@OneToOne`, `@OneToMany`, `@ManyToOne`, `@ManyToMany`
- [ ] Owning side, `mappedBy`, `@JoinColumn`
- [ ] Cascade types, orphan removal
- [ ] Fetch types: lazy vs eager
- [ ] Entity lifecycle: transient, persistent, detached, removed
- [ ] JPQL, native queries, Criteria API
- [ ] First-level and second-level cache
- [ ] N+1 problem and solutions (`JOIN FETCH`, entity graphs)
- [ ] Inheritance mapping strategies
- [ ] Optimistic and pessimistic locking

## 11.4 Spring Data JPA
- [ ] `JpaRepository`, `CrudRepository`
- [ ] Derived query methods
- [ ] `@Query` (JPQL and native)
- [ ] Pagination: `Pageable`, `Page`, `Sort`
- [ ] Projections
- [ ] Auditing (`@CreatedDate`)
- [ ] `@Transactional`: propagation, isolation, rollback rules
- [ ] Database migrations (Flyway / Liquibase)

## 11.5 Spring Security
- [ ] Authentication vs authorization
- [ ] Security filter chain
- [ ] Password encoding (BCrypt)
- [ ] `UserDetailsService`
- [ ] JWT: structure, generation, validation filter
- [ ] Role-based access (`@PreAuthorize`)
- [ ] CORS and CSRF
- [ ] OAuth2 and OpenID Connect basics

## 11.6 Other Spring Features
- [ ] AOP: aspect, advice, pointcut, join point
- [ ] Spring Actuator and monitoring
- [ ] Caching (`@Cacheable`)
- [ ] Scheduling (`@Scheduled`), async (`@Async`)
- [ ] Spring Events
- [ ] Email sending
- [ ] WebClient / RestTemplate (calling other APIs)
- [ ] Spring WebFlux (reactive, overview)

## 11.7 Testing in Spring
- [ ] `@SpringBootTest`
- [ ] `@WebMvcTest` and MockMvc
- [ ] `@DataJpaTest`
- [ ] `@MockBean`
- [ ] Testcontainers
- [ ] REST Assured (optional)

---

# Level 12: Design Patterns and Architecture

## 12.1 SOLID and Clean Code
- [ ] Single Responsibility
- [ ] Open/Closed
- [ ] Liskov Substitution
- [ ] Interface Segregation
- [ ] Dependency Inversion
- [ ] DRY, KISS, YAGNI
- [ ] Meaningful naming, small methods, refactoring, code smells

## 12.2 Creational Patterns
- [ ] Singleton (eager, lazy, thread-safe, enum, breaking singleton)
- [ ] Factory Method
- [ ] Abstract Factory
- [ ] Builder
- [ ] Prototype

## 12.3 Structural Patterns
- [ ] Adapter
- [ ] Decorator
- [ ] Facade
- [ ] Proxy
- [ ] Composite

## 12.4 Behavioral Patterns
- [ ] Strategy
- [ ] Observer
- [ ] Command
- [ ] Template Method
- [ ] State
- [ ] Chain of Responsibility
- [ ] Iterator

## 12.5 Architecture
- [ ] Layered architecture (controller, service, repository)
- [ ] MVC
- [ ] Hexagonal / clean architecture
- [ ] Domain-Driven Design basics
- [ ] Monolith vs modular monolith vs microservices

## 12.6 Low-Level Design Practice
- [ ] Parking lot, library system, ATM, elevator
- [ ] Tic-tac-toe, chess, snake and ladder
- [ ] Rate limiter, LRU cache, logger

## 12.7 API Design
- [ ] REST best practices, resource naming
- [ ] Idempotency, versioning, pagination, error format
- [ ] OpenAPI first design

---

# Level 13: Microservices, DevOps and Cloud

## 13.1 Microservices
- [ ] Monolith vs microservices, pros and cons
- [ ] Service decomposition
- [ ] Spring Cloud: API Gateway, Eureka (discovery), Config Server, Load Balancer
- [ ] Inter-service communication: REST, OpenFeign, gRPC
- [ ] Resilience: circuit breaker, retry, rate limiter, bulkhead (Resilience4j)
- [ ] Distributed transactions: saga pattern, 2PC
- [ ] Event-driven architecture, CQRS, event sourcing (overview)
- [ ] Distributed tracing (Micrometer, Zipkin)
- [ ] CAP theorem, eventual consistency

## 13.2 Messaging
- [ ] Why messaging, queues vs topics
- [ ] Kafka: topics, partitions, producers, consumers, consumer groups, offsets
- [ ] RabbitMQ: exchanges, queues, bindings
- [ ] Spring Kafka / Spring AMQP
- [ ] Delivery guarantees, dead-letter queues

## 13.3 Caching
- [ ] Why cache, cache-aside, write-through
- [ ] Redis: data types, TTL, eviction
- [ ] Spring Cache with Redis
- [ ] Cache invalidation problems

## 13.4 Docker and Kubernetes
- [ ] Containers vs VMs
- [ ] Docker images, containers, volumes, networks
- [ ] Writing a `Dockerfile` for a Spring Boot app
- [ ] Docker Compose (app + database + Kafka)
- [ ] Kubernetes: pods, deployments, services, ConfigMaps, secrets, ingress
- [ ] Helm (overview)

## 13.5 CI/CD
- [ ] CI/CD concepts
- [ ] GitHub Actions workflows
- [ ] Jenkins pipelines
- [ ] Automated build, test, deploy
- [ ] Code quality gates (SonarQube)

## 13.6 Cloud (AWS focus)
- [ ] IAM, regions, availability zones
- [ ] EC2, S3, RDS
- [ ] Elastic Beanstalk / ECS / EKS
- [ ] Lambda (serverless overview)
- [ ] SQS, SNS
- [ ] CloudWatch, load balancers
- [ ] Deploying a Spring Boot app

## 13.7 Observability and Security
- [ ] Logging (ELK), metrics (Prometheus, Grafana)
- [ ] Health checks
- [ ] OWASP top 10, SQL injection, XSS, CSRF
- [ ] HTTPS, secrets management
- [ ] OAuth2 / Keycloak

---

# Level 14: Frontend

## 14.1 HTML and CSS
- [ ] HTML5 semantic tags, forms, tables
- [ ] CSS selectors, box model, positioning
- [ ] Flexbox and Grid
- [ ] Responsive design, media queries
- [ ] Tailwind CSS or Bootstrap

## 14.2 JavaScript
- [ ] Variables, data types, functions, arrow functions
- [ ] Arrays and objects, destructuring, spread/rest
- [ ] DOM manipulation, events
- [ ] Closures, `this`, prototypes, classes
- [ ] Promises, `async`/`await`, `fetch`
- [ ] ES modules
- [ ] JSON, local storage
- [ ] TypeScript basics (optional)

## 14.3 React
- [ ] Components, JSX, props
- [ ] State and `useState`
- [ ] Hooks: `useEffect`, `useContext`, `useRef`, `useMemo`, `useCallback`, custom hooks
- [ ] Conditional rendering, lists and keys
- [ ] Forms (controlled components)
- [ ] React Router
- [ ] API integration (axios / fetch)
- [ ] State management: Context, Redux Toolkit
- [ ] Auth flow: storing JWT, protected routes
- [ ] Build and deploy (Vite, Netlify, Vercel)

---

# Level 15: DSA and Interview Preparation

## 15.1 Complexity
- [ ] Big O, Omega, Theta
- [ ] Time vs space complexity
- [ ] Analyzing loops and recursion

## 15.2 Data Structures
- [ ] Arrays and strings
- [ ] Linked lists (singly, doubly, circular)
- [ ] Stacks and queues
- [ ] Hash tables
- [ ] Trees: binary tree, BST, AVL (overview), traversals
- [ ] Heaps and priority queues
- [ ] Tries
- [ ] Graphs: adjacency list/matrix
- [ ] Union-Find (DSU)

## 15.3 Algorithms and Techniques
- [ ] Sorting: bubble, selection, insertion, merge, quick, heap, counting
- [ ] Searching: linear, binary search (and variations)
- [ ] Two pointers, sliding window, prefix sums
- [ ] Recursion and backtracking
- [ ] Divide and conquer
- [ ] Greedy
- [ ] Dynamic programming: 1D, 2D, knapsack, LCS, LIS
- [ ] Graph algorithms: BFS, DFS, Dijkstra, topological sort, MST
- [ ] Bit manipulation

## 15.4 System Design Basics
- [ ] Scalability, load balancing
- [ ] Caching, CDN
- [ ] Database scaling: replication, sharding, indexing
- [ ] SQL vs NoSQL choice
- [ ] Message queues
- [ ] Rate limiting
- [ ] Designing URL shortener, chat app, notification system

## 15.5 Interview Preparation
- [ ] Core Java Q&A: OOP, String, Collections, exceptions, multithreading, Java 8, JVM
- [ ] Spring Boot and Hibernate Q&A
- [ ] SQL queries practice
- [ ] Project explanation: architecture, challenges, tools
- [ ] HR and behavioral questions (STAR method)
- [ ] Resume, LinkedIn, GitHub profile
- [ ] Mock interviews

---

## Suggested Study Order for the Next Weeks

| Week | Topics |
|---|---|
| 1 | `static`, `final`, initialization blocks, `Object` class |
| 2 | Strings, wrapper classes |
| 3 | Exception handling, enums, inner classes |
| 4-5 | Collections (List, Set, Map) and internals |
| 6 | Generics, Comparable/Comparator |
| 7 | Lambda, functional interfaces, Streams, Optional |
| 8-9 | Multithreading and concurrency |
| 10 | File I/O, JSON, logging |
| 11-12 | SQL, JDBC |
| 13 | Git, Maven, JUnit, Mockito |
| 14+ | Spring Boot, JPA, Security, then the rest |

DSA practice runs alongside: 1-2 problems daily.
