# Java OOPs Notes

A complete, topic-wise guide to Object-Oriented Programming in Java. Each topic is self-contained: **definition → example → rules → comparison → interview answer**.

---

## Table of Contents

1. [Introduction to OOP](#1-introduction-to-oop)
2. [Class and Object](#2-class-and-object)
3. [Constructors](#3-constructors)
4. [this Keyword](#4-this-keyword)
5. [Packages](#5-packages)
6. [Access Modifiers](#6-access-modifiers)
7. [Encapsulation](#7-encapsulation)
8. [Inheritance](#8-inheritance)
9. [Polymorphism](#9-polymorphism)
10. [Abstraction](#10-abstraction)
11. [Quick Comparison Tables](#11-quick-comparison-tables)
12. [Interview Questions and Answers](#12-interview-questions-and-answers)
13. [Practice Questions](#13-practice-questions)
14. [One-Page Cheat Sheet](#14-one-page-cheat-sheet)

---

## 1. Introduction to OOP

**Object-Oriented Programming (OOP)** is a style of programming that organizes code around **objects**. An object bundles **data (fields)** and **behavior (methods)** together.

### The 4 pillars

| Pillar | Meaning | Java tools |
|---|---|---|
| **Encapsulation** | Hide data, control access | `private`, getters/setters |
| **Inheritance** | Reuse a parent's code | `extends`, `super` |
| **Polymorphism** | One name, many forms | Overloading, overriding |
| **Abstraction** | Show *what*, hide *how* | `abstract` class, `interface` |

### Advantages of OOP

- Code reusability
- Easy maintenance
- Security through data hiding
- Modularity
- Models real-world things naturally

### Learning order used in these notes

```
Class/Object → Constructor → this → Package → Access Modifiers
     → Encapsulation → Inheritance → Polymorphism → Abstraction
```

---

## 2. Class and Object

### Definition

- **Class**: a blueprint or template. It describes what data and behavior something will have.
- **Object**: a real instance created from the class using `new`. It lives in **heap** memory.

```java
class Account {
    double balance;                  // field (data)

    void deposit(double amount) {    // method (behavior)
        balance += amount;
    }
}

Account c1 = new Account();          // object created from the class
```

### Reference variable vs object

In `Account c1 = new Account();`

| Part | What it is |
|---|---|
| `Account` | The **type** (class name) |
| `c1` | The **reference variable**. It lives on the stack and holds the address of the object |
| `new Account()` | The **object**. It is created on the heap |

> **Analogy:** reference = remote control, object = TV. One TV can have many remotes, but every `new` builds a new TV.

```
Stack (variables)          Heap (objects)
┌────────┐                ┌──────────────────┐
│  c1 ───┼──────────────► │ Account object   │
└────────┘                │ balance = 0      │
                          └──────────────────┘
```

### Many objects, many references

Each customer gets their own object with their own fields:

```java
Account c1 = new Account();   // object 1
Account c2 = new Account();   // object 2

c1.balance = 5000;
c2.balance = 2000;
// c1.balance is 5000, c2.balance is 2000 (separate objects)
```

### Two references, one object

```java
Account c1 = new Account();
Account c2 = c1;              // NO new object. c2 copies the address

c1.balance = 5000;
c2.balance = 9000;
System.out.println(c1.balance);   // 9000 (same object)
```

```
c1 ──┐
     ├──► [ Account object, balance = 9000 ]
c2 ──┘
```

> **Golden rule:** `new` creates a new object with its own fields. `=` between references only copies the address, so both point to the same object.

### One reference, many objects over time

```java
Account c1 = new Account();   // c1 points to object 1
c1 = new Account();           // c1 now points to object 2
```

Object 1 has no reference left, so the **garbage collector** removes it later.

### Default values of fields

| Type | Default value |
|---|---|
| `byte`, `short`, `int`, `long` | `0` |
| `float`, `double` | `0.0` |
| `boolean` | `false` |
| `char` | `'\u0000'` |
| Objects (String, arrays, etc.) | `null` |

### Interview answer

> In `Account c1 = new Account();`, `c1` is a reference variable stored on the stack, and `new Account()` creates the actual object on the heap. The reference holds the address of the object. Many references can point to the same object, but each `new` creates a separate object.

---

## 3. Constructors

### Definition

A **constructor** is a special method that runs **automatically** when an object is created with `new`. Its job is to **initialize the object's fields**.

```java
class Student {
    String name;
    int age;

    Student(String name, int age) {   // constructor
        this.name = name;
        this.age = age;
    }
}

Student s = new Student("Ravi", 20);  // constructor runs here
```

### Rules

- The name must be the **same as the class name**
- It has **no return type** (not even `void`)
- It runs automatically and cannot be called like a normal method
- It can be **overloaded**
- It cannot be `static`, `final` or `abstract`
- It is **not inherited** (but a child calls the parent's with `super(...)`)

### Types of constructors

**1. Default constructor** (created by the compiler)

If you write no constructor, the compiler adds an empty one.

```java
class Car { }

Car c = new Car();   // works: the compiler supplied Car() { super(); }
```

- It takes no parameters and leaves fields at their default values.
- It has the same access modifier as the class.
- **Once you write any constructor yourself, the compiler no longer adds it.**

```java
class Car {
    String color;
    Car(String color) { this.color = color; }
}

Car c1 = new Car("Red");   // OK
Car c2 = new Car();        // ERROR: no default constructor anymore
```

**2. No-argument constructor** (written by you)

```java
class Car {
    String color;
    Car() { color = "White"; }    // sets a default value
}
```

**3. Parameterized constructor**

```java
Car(String color) { this.color = color; }
```

**4. Copy constructor** (Java has no built-in one, you write it)

```java
Car(Car other) { this.color = other.color; }
```

### Default vs no-argument constructor

| Default constructor | No-argument constructor |
|---|---|
| Created by the **compiler** | Written by **you** |
| Exists only if you wrote no constructor | Can exist along with other constructors |
| Empty body | Can contain code |

### Constructor overloading

Several constructors with different parameters. Java picks one based on the arguments.

```java
class Car {
    String color;
    int speed;

    Car() { }
    Car(String color) { this.color = color; }
    Car(String color, int speed) {
        this.color = color;
        this.speed = speed;
    }
}
```

### Constructor chaining with `this(...)`

One constructor calls another in the same class, so code is not repeated.

```java
class Student {
    String name;
    int age;
    String course;

    Student(String name) {
        this(name, 18);                // calls the 2-argument constructor
    }

    Student(String name, int age) {
        this(name, age, "General");    // calls the 3-argument constructor
    }

    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;          // only this one assigns the fields
    }
}
```

Flow for `new Student("Ravi")`:

```
Student(name) → Student(name, age) → Student(name, age, course)
```

**Chaining rules**

- `this(...)` must be the **first statement** in the constructor
- `this(...)` and `super(...)` cannot be in the same constructor
- Constructors cannot call each other in a loop (compile error)
- `this(...)` can only be used inside a constructor, not in a normal method

### Constructor with validation

```java
Student(String name, int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative");
    }
    this.name = name;
    this.age = age;
}
```

### Constructor vs setting values with `s1.name = ...`

Both work, but the constructor is safer.

| Constructor | `s1.name = ...` |
|---|---|
| Sets values at creation | Sets values after creation |
| Object is never half-ready | Object may stay incomplete if you forget a line |
| Can force required values | Cannot enforce anything |
| Can validate values | No validation |
| Works with `private` fields | Needs non-private fields |
| Less code | One line per field |

### Constructor vs method

| Constructor | Method |
|---|---|
| Same name as class | Any name |
| No return type | Must have a return type |
| Called automatically with `new` | Called explicitly |
| Initializes an object | Performs an action |
| Compiler gives a default one | Not provided automatically |

### Interview answer

> A constructor is a special method with the same name as the class and no return type. It runs automatically when an object is created and initializes its fields. If we don't write one, the compiler provides a default constructor. Constructors can be overloaded and chained using `this(...)`, but they are not inherited.

---

## 4. this Keyword

### Definition

`this` is a reference to the **current object**, the one whose method or constructor is running.

### Uses

| Use | Example |
|---|---|
| Separate field from parameter | `this.name = name;` |
| Call another constructor | `this(name, 18);` |
| Call a method of the current object | `this.show();` |
| Pass the current object as an argument | `manager.add(this);` |
| Return the current object | `return this;` |
| Access the outer class from an inner class | `Outer.this.x` |

### 1. Separate field from parameter (most common)

```java
class Person {
    String name;

    Person(String name) {
        this.name = name;   // this.name = field, name = parameter
    }
}
```

**Common mistake:**

```java
Student(String name, int age) {
    name = name;   // wrong: assigns the parameter to itself
    age = age;     // fields stay at defaults (null, 0)
}
```

### 2. Return the current object (method chaining)

```java
class StringBuilderLike {
    StringBuilder sb = new StringBuilder();

    StringBuilderLike append(String s) {
        sb.append(s);
        return this;
    }
}

// obj.append("a").append("b").append("c");
```

### 3. Outer class from an inner class

```java
class Outer {
    int x = 10;

    class Inner {
        int x = 20;
        void show() {
            System.out.println(this.x);        // 20 (Inner's x)
            System.out.println(Outer.this.x);  // 10 (Outer's x)
        }
    }
}
```

### Rules

- `this` cannot be used in a **static** context (static methods or blocks), because there is no current object
- `this(...)` must be the first statement in a constructor
- It is optional when there is no name clash

### this vs super

| `this` | `super` |
|---|---|
| Current class's object, fields, methods, constructors | Parent class's fields, methods, constructors |

(`super` is covered fully in [Inheritance](#8-inheritance).)

---

## 5. Packages

### Definition

A **package** groups related classes and interfaces, like a folder on your computer.

```java
package com.myapp.vehicles;   // must be the first statement in the file

public class Car {
    public void start() { }
}
```

The file `Car.java` must be stored in the folder `com/myapp/vehicles/`.

### Why use packages

- **Organization**: related classes stay together
- **Avoid name conflicts**: `java.util.Date` and `java.sql.Date` can both exist
- **Access control**: works together with access modifiers
- **Reusability**: easy to import and reuse

### Types of packages

| Type | Examples |
|---|---|
| Built-in | `java.lang`, `java.util`, `java.io`, `java.sql` |
| User-defined | `com.myapp.vehicles` |

`java.lang` (String, Math, System) is imported automatically. Everything else needs an import.

### Using a class from another package

```java
package com.myapp.main;

import com.myapp.vehicles.Car;       // import one class

public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}
```

### Ways to import

```java
import com.myapp.vehicles.Car;      // one class
import com.myapp.vehicles.*;        // all classes (NOT sub-packages)
import static java.lang.Math.*;     // static import: write sqrt(16) instead of Math.sqrt(16)

// Or use the fully qualified name without import:
com.myapp.vehicles.Car c = new com.myapp.vehicles.Car();
```

### Naming convention

All lowercase, usually a reversed domain name: `com.company.project.module`

### Interview answer

> A package is a namespace that groups related classes and interfaces. It organizes code, avoids naming conflicts, and works with access modifiers to control visibility. Java has built-in packages like `java.util` and lets us create user-defined ones.

---

## 6. Access Modifiers

### Definition

Access modifiers control **who can see and use** a class, field, method or constructor.

Java has 4 levels: `private`, default (no keyword), `protected`, `public`.

### Visibility table (very important)

| Modifier | Same class | Same package | Subclass (other package) | Other packages |
|---|:---:|:---:|:---:|:---:|
| `private` | ✅ | ❌ | ❌ | ❌ |
| default | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

Order from most restricted to least: **private → default → protected → public**

### Each modifier

**`private`**: only inside the same class. Used for encapsulation.

```java
class Account {
    private double balance = 1000;
}

Account a = new Account();
a.balance = 5000;   // ERROR from another class
```

**default**: same package only (no keyword written).

```java
package pack1;

class Helper {          // default class
    void show() { }     // default method
}
// A class in pack2 cannot use Helper or show()
```

**`protected`**: same package, plus subclasses in other packages.

```java
package pack1;
public class Vehicle {
    protected String brand = "Honda";
}
```

```java
package pack2;
import pack1.Vehicle;

public class Car extends Vehicle {
    void show() {
        System.out.println(brand);      // OK: through inheritance
        System.out.println(this.brand); // OK

        Vehicle v = new Vehicle();
        // System.out.println(v.brand); // ERROR: parent object, not inheritance
    }
}
```

**`public`**: accessible from everywhere.

### Where modifiers can be used

| Modifier | Top-level class | Fields / methods / constructors |
|---|:---:|:---:|
| `public` | ✅ | ✅ |
| default | ✅ | ✅ |
| `protected` | ❌ | ✅ |
| `private` | ❌ | ✅ |

Nested (inner) classes can use all four.

A file can have only **one `public` class**, and the file name must match it.

### All four in one class

```java
package bank;

public class Account {
    private double balance;        // only inside Account
    int branchCode;                // same package only
    protected String type;         // package + subclasses
    public String holderName;      // everywhere

    public double getBalance() {   // controlled access to private data
        return balance;
    }
}
```

### Key points

1. `protected` = default + access in subclasses of other packages
2. Top-level classes cannot be `private` or `protected`
3. `protected` access from another package works only **through inheritance**
4. When overriding, you **cannot reduce visibility** (public cannot become protected), but you can widen it

### Interview answer

> Access modifiers control visibility. `private` allows access only within the class, default within the same package, `protected` within the package and in subclasses of other packages, and `public` from anywhere. We keep fields private and expose them through public getters and setters to achieve encapsulation.

---

## 7. Encapsulation

### Definition

**Encapsulation** means **wrapping data (fields) and the methods that work on it into one unit (class), and restricting direct access to the data.**

> **Analogy:** a capsule (medicine inside, you cannot touch it) or an ATM (you use buttons, not the bank's database).

### How to achieve it

1. Make fields `private`
2. Provide `public` getters and setters

### Without encapsulation (bad)

```java
class Account {
    double balance;
}

Account a = new Account();
a.balance = -5000;   // nothing stops this invalid value
```

### With encapsulation (good)

```java
class Account {
    private double balance;                      // hidden

    public double getBalance() {                 // getter: read
        return balance;
    }

    public void setBalance(double balance) {     // setter: write with validation
        if (balance >= 0) {
            this.balance = balance;
        }
    }
}

Account a = new Account();
a.setBalance(5000);
a.balance = 10;       // ERROR: balance has private access
```

### Even better: only safe operations, no raw setter

```java
class Account {
    private double balance;

    public Account(double openingBalance) {
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

Outside code can change the balance only in ways your rules allow.

### Naming convention

| Field | Getter | Setter |
|---|---|---|
| `name` | `getName()` | `setName(String name)` |
| `age` | `getAge()` | `setAge(int age)` |
| `boolean active` | `isActive()` | `setActive(boolean active)` |

### Benefits

- **Data hiding**: internal data is protected
- **Validation**: you control what values are allowed
- **Flexibility**: internals can change without breaking outside code
- **Read-only** class (only getters) or **write-only** class (only setters)
- Easier maintenance and testing

### Mutable fields: return a copy

Returning a `List` or `Date` directly lets outsiders modify it.

```java
private List<String> items = new ArrayList<>();

public List<String> getItems() {
    return new ArrayList<>(items);   // defensive copy
}
```

### Encapsulation vs Abstraction

| Encapsulation | Abstraction |
|---|---|
| Hides **data** | Hides **implementation complexity** |
| Done with `private` + getters/setters | Done with `abstract` classes and interfaces |
| Protects data | Shows only what is necessary |

### Interview answer

> Encapsulation is wrapping data and methods together in a class and restricting direct access to the data. In Java, we declare fields as `private` and provide `public` getters and setters. This protects data from invalid changes, allows validation, and lets us change the internal implementation without affecting other code. For example, a bank account's balance is private and can only be changed through `deposit()` and `withdraw()`.

---

## 8. Inheritance

### Definition

**Inheritance** lets one class (the **child**) acquire the fields and methods of another class (the **parent**) using the keyword `extends`. It represents an **is-a** relationship (a Car **is a** Vehicle).

```java
class Vehicle {                    // parent (superclass)
    String brand;

    void start() { System.out.println(brand + " is starting"); }
    void stop()  { System.out.println(brand + " has stopped"); }
}

class Car extends Vehicle {        // child (subclass)
    int doors;
    void openTrunk() { System.out.println("Trunk opened"); }
}

class Bike extends Vehicle {       // another child
    void ringBell() { System.out.println("Ring ring!"); }
}
```

```java
Car c = new Car();
c.brand = "Honda";   // inherited from Vehicle
c.start();           // inherited
c.openTrunk();       // Car's own
```

`brand`, `start()` and `stop()` are written once in `Vehicle` and reused by both children.

### Terms

| Term | Meaning |
|---|---|
| Superclass / parent / base class | The class being inherited from |
| Subclass / child / derived class | The class that inherits |
| `extends` | Keyword that creates the inheritance |
| is-a | The relationship (Dog is an Animal) |

### Why use it

- Code reuse
- Easy maintenance (fix in one place)
- Enables polymorphism (method overriding)

### Types of inheritance

```mermaid
graph TD
    subgraph Single
    A1[A] --> B1[B]
    end
    subgraph Multilevel
    A2[A] --> B2[B] --> C2[C]
    end
    subgraph Hierarchical
    V[Vehicle] --> Car
    V --> Bike
    V --> Truck
    end
```

| Type | Description | Allowed with classes? |
|---|---|:---:|
| Single | One child, one parent | ✅ |
| Multilevel | A chain: A → B → C | ✅ |
| Hierarchical | One parent, many children | ✅ |
| Multiple | One child, two parents | ❌ (use interfaces) |

```java
class C extends A, B { }   // ERROR
```

**Why no multiple inheritance?** The **diamond problem**: if A and B both have the same method, C cannot know which one to inherit. Java solves this with interfaces (see [Abstraction](#10-abstraction)).

### What is and is not inherited

| Member | Inherited? |
|---|---|
| `public`, `protected` members | ✅ |
| Default members | ✅ (same package only) |
| `private` members | ❌ not accessible (exist in the object, but the child cannot use them directly) |
| Constructors | ❌ (called with `super(...)` instead) |

### The `super` keyword

| Use | Example |
|---|---|
| Call parent constructor | `super(name);` |
| Access parent field | `super.name` |
| Call parent method | `super.eat();` |

```java
class Dog extends Animal {
    void eat() {
        super.eat();                          // parent's version first
        System.out.println("Dog eats bones"); // then extra behavior
    }
}
```

### Constructors in inheritance

The **parent constructor runs first**, then the child's. Java silently inserts `super();` as the first line of every child constructor.

```java
class Animal {
    Animal() { System.out.println("Animal constructor"); }
}

class Dog extends Animal {
    Dog() { System.out.println("Dog constructor"); }
}

new Dog();
// Output:
// Animal constructor
// Dog constructor
```

If the parent has no no-argument constructor, you must call it yourself, as the **first statement**:

```java
class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}

class Car extends Vehicle {
    int doors;

    Car(String brand, int speed, int doors) {
        super(brand, speed);   // parent sets brand and speed
        this.doors = doors;    // child sets its own field
    }
}
```

### Multilevel example with overriding

```java
class Vehicle {
    void fuelType() { System.out.println("Uses some fuel"); }
}

class Car extends Vehicle {
    @Override
    void fuelType() { System.out.println("Uses petrol or diesel"); }
}

class ElectricCar extends Car {
    @Override
    void fuelType() { System.out.println("Uses electricity"); }
}

Vehicle v = new ElectricCar();
v.fuelType();   // Uses electricity
```

### Another example: Employee

```java
class Employee {
    String name;
    double salary;
    void work() { System.out.println(name + " is working"); }
}

class Manager extends Employee {
    void conductMeeting() { }
}

class Developer extends Employee {
    void writeCode() { }
}
```

Both are Employees, so they share `name`, `salary` and `work()`, and each adds its own behavior.

### The `final` keyword

| Usage | Effect |
|---|---|
| `final class A { }` | Cannot be extended |
| `final void show() { }` | Cannot be overridden |
| `final int x = 5;` | Cannot be reassigned |

### Inheritance vs composition

| Inheritance | Composition |
|---|---|
| **is-a** (Car is a Vehicle) | **has-a** (Car has an Engine) |
| Use for true parent-child types | Use when it is not a true is-a |

### Key points

1. Use `extends` to inherit
2. A class can extend **only one** class
3. Every class implicitly extends `Object`
4. Private members and constructors are not inherited
5. Parent constructor always runs first

### Interview answer

> Inheritance is an OOP concept where one class acquires the properties and methods of another using the `extends` keyword. For example, `Vehicle` has `brand` and `start()`, and `Car` and `Bike` extend it, reusing that code and adding their own features. It gives code reusability and enables runtime polymorphism. Java supports single, multilevel and hierarchical inheritance with classes, but not multiple inheritance, to avoid the diamond problem. We achieve multiple inheritance through interfaces.

---

## 9. Polymorphism

### Definition

**Polymorphism** means **many forms**. The same name or call behaves differently depending on the situation.

> **Analogy:** the word "drive". You drive a car, a bike or a truck. Same action name, different way of doing it.

### Two types

| | Compile-time | Runtime |
|---|---|---|
| Also called | Static / early binding | Dynamic / late binding |
| Achieved by | Method **overloading** | Method **overriding** |
| Decided by | **Compiler**, from the **arguments** | **JVM**, from the **actual object** |

> **Memory aid:** Overloading looks at the arguments. Overriding looks at the object.

### 9.1 Compile-time polymorphism: Overloading

Same method name, **different parameters** (number, type or order), in the same class (or a child).

```java
class Calculator {
    int add(int a, int b)            { return a + b; }
    int add(int a, int b, int c)     { return a + b + c; }
    double add(double a, double b)   { return a + b; }
}

Calculator calc = new Calculator();
calc.add(2, 3);        // 5     (int, int)
calc.add(1, 2, 3);     // 6     (three ints)
calc.add(2.5, 3.5);    // 6.0   (double, double)
```

**Rules**

- Change the number, type or order of parameters
- Changing **only the return type** is not enough (compile error)

**Trick question:** overload resolution uses the **declared type** of the argument, not the actual object.

```java
class Printer {
    void print(Vehicle v) { System.out.println("Vehicle"); }
    void print(Car c)     { System.out.println("Car"); }
}

Vehicle v = new Car();
new Printer().print(v);   // prints "Vehicle", not "Car"
```

### 9.2 Runtime polymorphism: Overriding

A child class provides its **own version** of a parent's method.

```java
class Vehicle {
    void start() { System.out.println("Vehicle starts"); }
}

class Car extends Vehicle {
    @Override
    void start() { System.out.println("Car starts with a key"); }
}

class Bike extends Vehicle {
    @Override
    void start() { System.out.println("Bike starts with a kick"); }
}
```

```java
Vehicle v1 = new Car();
Vehicle v2 = new Bike();

v1.start();   // Car starts with a key
v2.start();   // Bike starts with a kick
```

Both references are `Vehicle`, yet each runs its own object's version. This is called **dynamic method dispatch**.

One loop, many behaviors:

```java
Vehicle[] list = { new Car(), new Bike(), new Vehicle() };

for (Vehicle v : list) {
    v.start();   // each object runs its own version
}
```

**Rules for overriding**

1. Same **name**, same **parameters**, same (or covariant) **return type**
2. Needs **inheritance**
3. Cannot reduce visibility
4. `private`, `static` and `final` methods **cannot** be overridden
5. Use `@Override` so the compiler catches mistakes
6. Cannot throw broader checked exceptions

### 9.3 Upcasting and downcasting

```java
Vehicle v1 = new Car("Honda");   // upcasting (automatic)
```

This single line has two parts:

| Part | Meaning |
|---|---|
| `Vehicle v1` | A **reference** of the parent type |
| `new Car("Honda")` | A real **object** of the child type |

**Rule:** the **reference type** decides what you can **call**. The **object type** decides what **runs**.

```java
v1.start();        // OK: Vehicle has start(), Car's version runs
v1.openTrunk();    // ERROR: Vehicle reference doesn't know openTrunk()

((Car) v1).openTrunk();   // OK: downcasting with a cast
```

Safe downcasting:

```java
if (v1 instanceof Car) {
    ((Car) v1).openTrunk();
}
```

A wrong cast throws `ClassCastException`, so check with `instanceof` first.

| Term | Meaning |
|---|---|
| **Upcasting** | Child object stored in a parent reference (automatic) |
| **Downcasting** | Parent reference cast back to the child type (manual) |
| **Dynamic method dispatch** | The overridden method is chosen at runtime |

### 9.4 Polymorphism with interfaces (loose coupling)

```java
interface Payment {
    void pay(double amount);
}

class UPI implements Payment {
    public void pay(double amount) { System.out.println("Paid " + amount + " by UPI"); }
}

class CreditCard implements Payment {
    public void pay(double amount) { System.out.println("Paid " + amount + " by card"); }
}

Payment p = new UPI();
p.pay(500);              // UPI version

p = new CreditCard();
p.pay(500);              // card version
```

The calling code only knows `Payment`. New payment types can be added without changing it.

### Overloading vs Overriding

| Overloading | Overriding |
|---|---|
| Same class (or child) | Parent and child class |
| Same name, **different parameters** | Same name, **same parameters** |
| Compile-time | Runtime |
| Compiler decides, from argument types | JVM decides, from the actual object |
| Return type can differ | Return type same (or covariant) |
| Inheritance not needed | Inheritance required |
| Any access modifier | Cannot reduce visibility |

### Important points

1. **Variables are not polymorphic.** Only methods are. Field access uses the reference type.
2. **Static methods** are hidden, not overridden (resolved by reference type).
3. Upcasting is automatic. Downcasting needs a cast.

### Interview answer

> Polymorphism means many forms. Java has two types. Compile-time polymorphism is method overloading, where the same method name has different parameters and the compiler decides which to call. Runtime polymorphism is method overriding, where a child class redefines a parent method and the JVM decides at runtime based on the actual object. For example, a `Vehicle` reference can hold a `Car` or `Bike`, and calling `start()` runs the correct version. It gives flexibility, code reuse and loose coupling.

---

## 10. Abstraction

### Definition

**Abstraction** means **hiding implementation details and showing only the essential features.** The user knows *what* an object does, not *how*.

> **Analogy:** you press the accelerator in a car without knowing how the engine burns fuel.

### How Java achieves it

1. **Abstract classes**
2. **Interfaces**

### 10.1 Abstract class

A class declared with `abstract`. It can have **abstract methods** (no body) and **normal methods** (with body).

```java
abstract class Vehicle {
    String brand;

    Vehicle(String brand) {            // constructors are allowed
        this.brand = brand;
    }

    abstract void start();             // abstract method: no body, ends with ;
    abstract void stop();

    void honk() {                      // normal method
        System.out.println("Beep");
    }
}

class Car extends Vehicle {
    Car(String brand) { super(brand); }

    void start() { System.out.println(brand + " starts with a key"); }
    void stop()  { System.out.println(brand + " stops"); }
}

class Bike extends Vehicle {
    Bike(String brand) { super(brand); }

    void start() { System.out.println(brand + " starts with a kick"); }
    void stop()  { System.out.println(brand + " stops"); }
}
```

```java
Vehicle v1 = new Car("Honda");
Vehicle v2 = new Bike("Hero");

v1.start();   // Honda starts with a key
v2.start();   // Hero starts with a kick

Vehicle v = new Vehicle("X");   // ERROR: cannot create an object of an abstract class
```

**Rules**

1. Declared with the `abstract` keyword
2. **Cannot be instantiated**, but can be used as a **reference type**
3. Can have abstract and normal methods, fields, constructors, static and final methods
4. A class with even one abstract method must be declared `abstract`
5. An abstract class may have **zero** abstract methods (used just to block `new`)
6. An abstract method cannot be `private`, `static` or `final` (it must be overridable)
7. A class cannot be both `abstract` and `final`

### Why have an abstract method?

`abstract void start();` says "every vehicle must be able to start" without saying how.

| Without abstract method | With abstract method |
|---|---|
| Parent needs a fake or empty `start()` | Parent just declares it |
| Child may forget to override | Compiler forces the child to implement it |
| No clear contract | Clear contract for all children |

### What a child of an abstract class must do

A class extending an abstract class has **two choices**:

1. **Implement all** abstract methods (it becomes a concrete class), or
2. Be declared **abstract** itself

```java
abstract class Vehicle {
    abstract void start();
    abstract void stop();
}

abstract class Car extends Vehicle {            // still abstract
    void start() { System.out.println("Car starts"); }
    // stop() not implemented yet
}

class Sedan extends Car {                       // concrete: finishes the job
    void stop() { System.out.println("Sedan stops"); }
}
```

```java
Vehicle v = new Vehicle();   // ERROR: abstract
Car c = new Car();           // ERROR: abstract
Sedan s = new Sedan();       // OK
Car c2 = new Sedan();        // OK: abstract reference, concrete object
```

```
Vehicle (abstract: start, stop unfinished)
   ↓
Car (abstract: start done, stop unfinished)
   ↓
Sedan (concrete: everything done)  ← objects can be created here
```

If a concrete class forgets a method:

```java
class Car extends Vehicle {
    void start() { }
    // stop() missing, and Car is not abstract
}
// Compile error: Car is not abstract and does not override abstract method stop() in Vehicle
```

### All cases at a glance

| Car's state | Must be abstract? | Can create `new Car()`? | Need another class? |
|---|:---:|:---:|:---:|
| Implements neither method | Yes | No | Yes |
| Implements only `start()` | Yes | No | Yes, to implement `stop()` |
| Implements both, **not** marked abstract | No | **Yes** | No |
| Implements both, but marked `abstract` | No (optional) | No | Yes (child can be empty) |

**The rule works in one direction only:**

- If a class leaves **any** abstract method unimplemented, it **must** be `abstract`
- If a class is marked `abstract`, it is **allowed** to implement some, all or none of the methods

Marking a fully implemented class `abstract` is a design choice: it blocks `new Car()` when `Car` is too general to exist alone (you only want `Sedan`, `SUV`, and so on).

> **Objects come only from concrete classes. References can be any class in the chain, including abstract ones.**

### 10.2 Interface

A fully abstract **contract** that classes `implement`.

```java
interface Payment {
    void pay(double amount);    // public and abstract by default
}

class CreditCard implements Payment {
    public void pay(double amount) {      // must be public
        System.out.println("Paid " + amount + " by credit card");
    }
}

class UPI implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " by UPI");
    }
}
```

**Rules**

1. Methods are `public abstract` by default
2. Variables are `public static final` (constants), so they must be initialized
3. A class uses `implements` and can implement **many** interfaces
4. No constructors, cannot be instantiated
5. Java 8: `default` and `static` methods allowed. Java 9: `private` methods allowed
6. The implementing class must provide **all** abstract methods, or be `abstract`

### 10.3 Interface extends interface

An interface uses `extends` to inherit from other interfaces, and it can extend **many**.

```java
interface Vehicle {
    void start();
}

interface ElectricVehicle extends Vehicle {   // interface extends interface
    void charge();
}

class Tesla implements ElectricVehicle {      // must implement start() and charge()
    public void start()  { System.out.println("Tesla starts silently"); }
    public void charge() { System.out.println("Tesla is charging"); }
}
```

### 10.4 Multiple interfaces: Herbivore, Carnivore, Omnivore

```java
interface Herbivore { void eatPlants(); }     // cow, deer
interface Carnivore { void eatMeat(); }       // lion, tiger

interface Omnivore extends Herbivore, Carnivore { }   // has BOTH methods

class Cow implements Herbivore {
    public void eatPlants() { System.out.println("Cow eats grass"); }
}

class Lion implements Carnivore {
    public void eatMeat() { System.out.println("Lion eats meat"); }
}

class Bear implements Omnivore {              // must implement both
    public void eatPlants() { System.out.println("Bear eats berries"); }
    public void eatMeat()   { System.out.println("Bear eats fish"); }
}
```

```mermaid
graph TD
    Herbivore --> Omnivore
    Carnivore --> Omnivore
    Omnivore --> Bear
```

A `Bear` can be used as any of its types:

```java
Herbivore h = new Bear();   // OK
Carnivore c = new Bear();   // OK
Omnivore o = new Bear();    // OK
```

This is how Java gets multiple inheritance. `class Omnivore extends Herbivore, Carnivore` would be an error if they were classes.

### Two different things (do not mix them up)

| | Syntax | Meaning |
|---|---|---|
| Class implements many interfaces | `class Bear implements Herbivore, Carnivore` | Bear promises both abilities |
| Interface extends many interfaces | `interface Omnivore extends Herbivore, Carnivore` | Omnivore combines both contracts |

### Keyword cheat sheet

| Relationship | Keyword | Multiple allowed? |
|---|---|:---:|
| class → class | `extends` | No (one parent) |
| class → interface | `implements` | Yes |
| interface → interface | `extends` | Yes |

A class can do both. `extends` comes first:

```java
class Bear extends Animal implements Herbivore, Carnivore { }
```

### Accessing methods through interface references

One object can have several references. The **reference type** decides what you can call.

```java
Bear b = new Bear();       // one object, three references: b, h, c
Herbivore h = b;
Carnivore c = b;

b.eatPlants();   // OK
b.eatMeat();     // OK
h.eatPlants();   // OK
h.eatMeat();     // ERROR: Herbivore does not know eatMeat()
c.eatMeat();     // OK
c.eatPlants();   // ERROR: Carnivore does not know eatPlants()
```

Ways to reach the other method:

```java
((Carnivore) h).eatMeat();            // cast (the object really is a Bear)

if (h instanceof Carnivore) {         // safe: check first
    ((Carnivore) h).eatMeat();
}
```

| Reference type | Can call |
|---|---|
| `Bear` | Everything in Bear |
| `Herbivore` | `eatPlants()` only |
| `Carnivore` | `eatMeat()` only |

### Same method in two interfaces

```java
interface A { void show(); }
interface B { void show(); }

class C implements A, B {
    public void show() { System.out.println("One implementation serves both"); }
}
```

Abstract methods have no body, so there is no conflict. With **default** methods, the class must resolve it:

```java
interface A { default void hello() { System.out.println("A"); } }
interface B { default void hello() { System.out.println("B"); } }

class C implements A, B {
    public void hello() {
        A.super.hello();    // choose A's version (or B.super.hello())
    }
}
```

**Why classes cannot do this but interfaces can:** classes carry state and implementation, so two parents could clash. Interfaces mostly carry contracts with nothing to clash.

### Abstract class vs Interface (very common question)

| Feature | Abstract class | Interface |
|---|---|---|
| Keywords | `abstract class` / `extends` | `interface` / `implements` |
| Methods | Abstract and normal | Abstract, plus `default`/`static` (Java 8+) |
| Variables | Any type | `public static final` only |
| Constructor | Yes | No |
| Multiple inheritance | No (one parent) | Yes (many interfaces) |
| Access modifiers | Any | Methods are public by default |
| Use when | Related classes share code and state (**is-a**) | Unrelated classes share a capability (**can-do**) |

**Rule of thumb:** abstract class for "is-a" with shared code (Vehicle → Car). Interface for "can-do" capability (Flyable, Payment).

### Interview answer

> Abstraction is hiding implementation details and exposing only the essential features. In Java we achieve it using abstract classes and interfaces. An abstract class can contain both abstract and concrete methods and cannot be instantiated, while an interface defines a contract that classes implement and supports multiple inheritance. For example, a `Payment` interface with `pay()` can be implemented by `CreditCard` and `UPI`, and the caller only uses `pay()` without knowing how each one works.

---

## 11. Quick Comparison Tables

### Four pillars: how each is achieved

| Pillar | Hides / provides | Key tools |
|---|---|---|
| Encapsulation | Hides **data** | `private` + getters/setters |
| Abstraction | Hides **complexity** | `abstract` class, `interface` |
| Inheritance | Reuses code | `extends`, `super` |
| Polymorphism | Many forms | Overloading, overriding |

### Reference type vs object type

| | Decides | When |
|---|---|---|
| Reference type (left side) | What you **can call** | Compile time |
| Object type (right side) | What **actually runs** | Runtime |

### Keyword summary

| Keyword | Meaning |
|---|---|
| `this` | Current object |
| `super` | Parent class |
| `extends` | Inherit a class (or interface from interface) |
| `implements` | Class adopts an interface |
| `abstract` | Incomplete class or method |
| `final` | Cannot extend / override / reassign |
| `new` | Creates an object |
| `instanceof` | Checks the object's type |

---

## 12. Interview Questions and Answers

| Question | Short answer |
|---|---|
| What is the difference between a class and an object? | Class is a blueprint, object is an instance created with `new` |
| Where are the object and the reference stored? | Object on the heap, reference variable on the stack |
| What does a constructor do? | Initializes the object's fields at creation |
| Default vs no-argument constructor? | Default is compiler-made, no-argument is written by you |
| Is a constructor inherited? | No, but it is called through `super()` |
| Can a constructor be `static`, `final` or `abstract`? | No |
| Why use `this`? | To separate fields from parameters, chain constructors, return the current object |
| Why no multiple inheritance with classes? | Diamond problem and ambiguity. Use interfaces |
| Can a child access private members of the parent? | Not directly. Use getters/setters or make them `protected` |
| What is the parent of all classes? | `Object` |
| Difference between overloading and overriding? | Overloading: same name, different parameters, compile time. Overriding: same signature in child, runtime |
| Can we overload by return type only? | No, compile error |
| Can we override a static, private or final method? | No |
| Can we create an object of an abstract class? | No, but we can have a reference of it |
| Can an abstract class have a constructor? | Yes, it runs when a child object is created |
| Can an abstract class have no abstract methods? | Yes |
| Abstract class vs interface? | See the table in [Abstraction](#10-abstraction) |
| Encapsulation vs abstraction? | Encapsulation hides data, abstraction hides complexity |
| Inheritance vs composition? | Inheritance is is-a, composition is has-a |
| Which access modifier is the most restrictive? | `private` |
| Can a top-level class be `private` or `protected`? | No, only `public` or default |

### Speak-ready answer order (for any concept)

1. **Definition** (one sentence)
2. **Example** (Vehicle, Account, Payment)
3. **Benefits**
4. **Limitation or related point** (for example: no multiple inheritance with classes)

---

## 13. Practice Questions

### Q1. How many objects and how many references?

```java
Account c1 = new Account();
Account c2 = new Account();
Account c3 = c1;
```

<details>
<summary>Answer</summary>

**2 objects, 3 references.** Only `new` creates an object, and `c3 = c1` just copies the reference.

```
c1 ──┐
     ├──► [ Account object 1 ]
c3 ──┘

c2 ────► [ Account object 2 ]
```
</details>

### Q2. What does this print?

```java
c1.balance = 5000;
c3.balance = 9000;
System.out.println(c1.balance);
```

<details>
<summary>Answer</summary>

**9000.** `c1` and `c3` point to the same object, so there is only one `balance`. The second line overwrote it.
</details>

### Q3. What does this print?

```java
Account c1 = new Account();
Account c2 = new Account();
c1.balance = 5000;
c2.balance = 9000;
System.out.println(c1.balance);
```

<details>
<summary>Answer</summary>

**5000.** Two separate objects with separate fields.
</details>

### Q4. Which method runs?

```java
Vehicle v = new Car();
v.start();
```

<details>
<summary>Answer</summary>

`Car`'s `start()`. The object type decides what runs (runtime polymorphism).
</details>

### Q5. Which overloaded method is called?

```java
Vehicle v = new Car();
new Printer().print(v);   // print(Vehicle) or print(Car)?
```

<details>
<summary>Answer</summary>

`print(Vehicle)`. Overload resolution uses the **declared** type of the argument.
</details>

### Q6. Does this compile?

```java
abstract class Shape { abstract double area(); }
Shape s = new Shape();
```

<details>
<summary>Answer</summary>

No. An abstract class cannot be instantiated. `Shape s = new Circle(2);` is fine.
</details>

### Q7. Why does this fail?

```java
Herbivore h = new Bear();
h.eatMeat();
```

<details>
<summary>Answer</summary>

The reference type `Herbivore` only knows `eatPlants()`. Use `((Carnivore) h).eatMeat();` or a `Bear` reference.
</details>

---

## 14. One-Page Cheat Sheet

**Class and object**
- Class = blueprint. Object = instance created with `new`.
- Reference = remote, object = TV. `new` makes a new object, `=` shares one.

**Constructor**
- Same name as class, no return type, runs on `new`.
- Compiler adds a default one only if you write none.
- Chaining with `this(...)`. Parent call with `super(...)`. Both must be the first statement.

**this / super**
- `this` = current object. `super` = parent.

**Packages and access**
- Package = folder of related classes.
- `private` < default < `protected` < `public`.

**Encapsulation**
- Private fields + public getters/setters.

**Inheritance**
- `extends`, one parent only, is-a.
- Private members and constructors not inherited. Parent constructor runs first.

**Polymorphism**
- Overloading = same name, different parameters, compiler decides, by arguments.
- Overriding = same signature in child, JVM decides, by object.
- Reference type decides what you **can call**. Object type decides what **runs**.

**Abstraction**
- Abstract class: no objects, can have constructors, normal methods. Child implements all abstract methods or stays abstract.
- Interface: contract, many allowed. `implements` for classes, `extends` for interfaces.
- Objects only from concrete classes. References can be any type in the chain.

---

*Next topics to study: `static` keyword, `final` keyword in depth, exception handling, Singleton and private constructors, `Object` class, association / aggregation / composition.*
