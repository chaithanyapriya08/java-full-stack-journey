# Core Java: Revision Notes

Clean revision notes built from my handwritten notes. Each topic has a definition, a code example, and the interview point to remember.

## Contents

1. [Loops](#1-loops)
2. [Class and Object](#2-class-and-object)
3. [Methods](#3-methods)
4. [Pass by Value](#4-pass-by-value)
5. [Scope](#5-scope)
6. [Shadowing](#6-shadowing)
7. [Variable-Length Arguments (varargs)](#7-variable-length-arguments-varargs)
8. [Method Overloading](#8-method-overloading)
9. [Static and Instance Methods](#9-static-and-instance-methods)
10. [JVM Memory](#10-jvm-memory)
11. [Garbage Collection](#11-garbage-collection)
12. [Anonymous Object](#12-anonymous-object)
13. [Interview Answers in One Place](#13-interview-answers-in-one-place)

---

## 1. Loops

| Loop | When to use |
|------|-------------|
| `for` | You know how many times you want to repeat |
| `while` | You don't know exactly how many times; a condition controls the repetition |
| `do-while` | The code must run **at least once** |
| Enhanced `for` | Visit every element of an array / collection; the index doesn't matter |
| Nested loops | A loop inside another loop |

### Enhanced for loop

```java
int[] numbers = {10, 20, 30, 40, 50};

for (int num : numbers) {
    System.out.println(num);
}
```

Syntax:

```java
for (dataType variable : arrayOrCollection) {
    // code to execute
}
```

| Part | Meaning |
|------|---------|
| `dataType` | type of each element |
| `variable` | current element |
| `arrayOrCollection` | the group of elements being traversed |

---

## 2. Class and Object

### Class
- A **blueprint** that defines what an object will have and what it can do.
- Defines **properties** (what the object *has*) and **behaviours** (what the object *does*).

```java
class Student {
    String name;      // property
    int age;          // property

    void study() {    // behaviour
        System.out.println(name + " is studying");
    }
}
```

### Object
- A real **instance** of a class that has its own data and can perform the behaviour (methods) defined by the class.
- **Instance** = an actual object created from a class.

```java
Student s1 = new Student();
```

| Part | Meaning |
|------|---------|
| `Student` | the class (type) |
| `s1` | reference variable |
| `new Student()` | creates the object |

### Giving values and calling methods

```java
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Priya";
        s1.age = 10;

        Student s2 = new Student();   // create object
        s2.name = "Anu";              // giving actual values to the object
        s2.age = 15;

        s1.study();                   // access them
        s2.study();
    }
}
```

> **One class → many objects → each object has its own instance data.**

### Reference variable
- Holds the **address** of an object, not the object itself.
- It lives on the **stack**.

### A class can be used as a data type

```java
class Classroom {
    Student[] students;                  // class used as a data type

    void allStudentsStudy() {
        for (Student student : students) {   // enhanced for loop
            student.study();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.name = "Priya"; s1.age = 20;
        s2.name = "Anu";   s2.age = 10;
        s3.name = "Riya";  s3.age = 15;

        s1.study();      // access an individual student
        s2.study();
        s3.study();

        Student[] students = {s1, s2, s3};
        Classroom fifthClass = new Classroom();
        fifthClass.students = students;      // list of students
        fifthClass.allStudentsStudy();       // access all students
    }
}
```

Output:

```
Priya is studying
Anu is studying
Riya is studying
```

### Reading the enhanced for loop

| Normal values | Objects |
|---------------|---------|
| `int[] numbers = {10, 20, 30, 40};` | `Student[] students = {s1, s2, s3};` |
| `for (int number : numbers)` | `for (Student student : students)` |
| `int` → data type | `Student` → data type (another class) |
| `number` → current element | `student` → current student reference (points to one object at a time) |
| `numbers` → array being traversed | `students` → array of objects |

### Naming conventions

| Thing | Convention | Example |
|-------|-----------|---------|
| Class | Capital first letter | `Student` |
| Multi-word class | PascalCase | `StudentDetails` |
| Variable | small first letter (camelCase) | `studentName` |
| Method | small first letter (camelCase) | `calculateMarks()` |
| Constant | UPPERCASE | `MAX_VALUE` |

> Java *allows* a lowercase class name, but the convention is an uppercase first letter. It helps us see easily that `Student` is a class/type.

---

## 3. Methods

- A **named block of code** that performs a task. Write it once, call it whenever needed.
- Avoids rewriting code and keeps code organised.

Syntax:

```java
accessModifier returnType methodName(parameters) {
    // method body / statements
    return value;
}
```

```java
public static int add(int a, int b) {     // a, b are parameters
    return a + b;
}

public static void main(String[] args) {
    int result = add(5, 3);               // 5, 3 are arguments; this is calling a method
    System.out.println(result);
}
```

### Advantages

| Advantage | Meaning |
|-----------|---------|
| Reusability | Write once, call many times |
| Organisation | Each method does one task, so code is easier to debug and maintain |
| Abstraction | The caller only needs to know what goes in and what comes out |
| Modularity | The internals can change without affecting other code |

> **Interview:** Methods let us write a block of logic once and reuse it, which makes code modular, reusable, easier to test and maintain.

### Parameters vs Arguments

- **Parameters**: the variables listed in the method definition. They act as placeholders (formal parameters).
- **Arguments**: the actual values you pass when you call the method.

### Methods based on parameters

**1. No parameters, no return.** The method does its job on its own. It needs nothing from the caller and gives nothing back (e.g. printing a menu or a welcome message).

```java
static void sayHi() {
    System.out.println("Hi");
}

public static void main(String[] args) {
    sayHi();
}
```

**2. With parameters, no return.** Takes input, doesn't return anything.

```java
public static void greet(String name) {
    System.out.println("Hello " + name);
}

public static void main(String[] args) {
    greet("Priya");
}
```

What happens when `greet("Priya")` runs:
1. The argument `"Priya"` is **copied** to the method as a parameter.
2. In the method header we have declared `String name`; when `"Priya"` is copied, the value is initialised.
3. Same with other data types.
4. The argument and parameter **data types and order must match**.
5. We can also declare/initialise in `main` and then pass it:

```java
public static void main(String[] args) {
    String name = "Priya";
    greet(name);
}
```

**3. No parameters, with return value.** The method needs no input, but hands a value back to the caller.

```java
public static int getNum() {
    return 10;
}

public static void main(String[] args) {
    int result = getNum();            // storing the return value in a variable
    System.out.println(result);
    // or
    System.out.println(getNum());     // using the method directly in println
}
```

**4. With parameters, with return value.** Takes input, processes it, returns the result.

```java
public static int add(int a, int b) {
    return a + b;
}

public static void main(String[] args) {
    int sum = add(5, 3);
    System.out.println(sum);
    // or
    System.out.println(add(10, 20));
}
```

### Methods based on how they belong to a class

```java
class Display {
    void display() {
        System.out.println("Hello");
    }
}

public static void main(String[] args) {
    Display s1 = new Display();
    s1.display();
}
```

See [Static and Instance Methods](#9-static-and-instance-methods).

### Based on special behaviour
→ OOP concepts.

### Based on access modifiers

| Modifier | Accessible from |
|----------|-----------------|
| `public` | Anywhere |
| `protected` | Same package and subclasses |
| default (none) | Same package only |
| `private` | Same class only |

---

## 4. Pass by Value

| Pass by value | Pass by reference |
|---------------|-------------------|
| A **copy** of the value is passed | The original variable's **address** is passed |
| Original is **not** affected by reassignment | Original **is** affected |
| **Java always uses this** | **Not supported in Java** (C++ has it) |

### Example with a String

```java
public static void main(String[] args) {
    String name = "Priya";
    changeName(name);
    System.out.println(name);     // Priya (still the original)
}

static void changeName(String nama) {
    nama = "Ravi";                // only the copy changed
}
```

- In `main` we have `name = "Priya"`. In the method the parameter is declared as `nama`.
- The method gets a **copy** of the argument. Changing it inside doesn't change the original; the output stays `Priya`.
- For **primitive data types** → pass by value (copy of the value).
- For **objects and arrays** → the copy is the **reference (address)**.

### Arrays: changing an element vs reassigning

**Changing an element through the reference → original IS changed**

```java
public static void main(String[] args) {
    int[] num = {1, 2, 3};
    changeNum(num);
    System.out.println(num[0]);   // 99
}

static void changeNum(int[] arr) {
    arr[0] = 99;                  // same array object in the heap
}
```

Step by step:
1. In `main`, `num = {1, 2, 3}`.
2. `changeNum(num)` copies the **address**, so `arr` points to the same array.
3. `arr[0] = 99` changes the array in the heap.
4. Back in `main`, `num` shows `{99, 2, 3}`. The variable names are different, but they point to the same object.

**Reassigning the parameter → original is NOT changed**

```java
public static void main(String[] args) {
    int[] num = {1, 2, 3};
    changeNum(num);
    System.out.println(num[0]);   // 1 (original not affected)
}

static void changeNum(int[] arr) {
    arr = new int[]{7, 8, 9};     // creates a NEW array; arr now points to it
}
```

- The parameter `arr` in the method and the local variable in `main` are **two completely independent variables** that happen to share a name (or not; it makes no difference).
- Each method has its own separate memory (its own **stack frame**), so reassigning in the method won't change the data in `main`.

---

## 5. Scope

> **Scope** is the part of the program where a variable can be accessed.

### 1. Local variable
A variable inside a method, constructor or block.

```java
public static void main(String[] args) {
    int a = 5;
    int b = 10;
    changeNum(a, b);
    // System.out.println(num);   // ERROR: num is not declared in main
}

static int changeNum(int a, int b) {
    a = 15;            // we can update the parameter...
    int temp = a;      // ...and declare a new local variable here
    return temp;
}
```

### 2. Block scope

```java
public static void main(String[] args) {
    int a = 5;
    int b = 10;
    System.out.println(a + ", " + b);       // 5, 10
    {
        a = 15;                 // update outer variable: allowed
        // int a = 25;          // ERROR: a is already declared in main
        System.out.println(a);  // 15  (updated a)
        int c = 100;            // c exists only inside this block
        System.out.println(c);  // 100
    }
    int c = 50;                 // fine: the block's c is gone
    System.out.println(c);      // 50
    System.out.println(a);      // 15
}
```

Points:
1. Inside a block we can **update** variables declared in the enclosing (main) block.
2. We **can't re-declare** a variable that is already declared in the enclosing block.
3. We can declare and use new variables inside a block that aren't in the main block.
4. Those variables are accessible **only inside the block** (like `c`).
5. After the block ends, the same variable name can be declared again with no error (different scope).

### 3. `for` / `if` scope

```java
for (int i = 0; i < 3; i++) {
    int sq = i * i;
}
System.out.println(i);    // ERROR
System.out.println(sq);   // ERROR

if (true) {
    int y = 5;
}
System.out.println(y);    // ERROR
```

### 4. Instance variable
Declared in the class, outside methods. **Each object has its own copy.**

```java
class Student {
    String name;
    int age;
}

Student s1 = new Student();   // s1: name = Priya, age = 21
Student s2 = new Student();   // s2: name = Riya,  age = 20
```

- `name`, `age` are instance variables for each object.
- Don't exist until you create an object with `new`.
- Created with the object; live as long as the object lives. If nothing points to the object any more, it becomes eligible for garbage collection.
- If you don't give a value, Java gives **default values**:

```java
Student s1 = new Student();
Student s2 = new Student();
System.out.println(s1.name);   // null
System.out.println(s1.age);    // 0
System.out.println(s2.name);   // null
```

No error occurs, because Java fills in the default.

### 5. Static variable
**Fixed**: one shared copy for all objects.

```java
class Student {
    static String college = "BVRIT";   // shared by all objects
    String name;
    int age;
}
```

All students have the same college name. It is fixed.

### Local variables do NOT get defaults

```java
public static void main(String[] args) {
    int x;
    System.out.println(x);   // ERROR: x is not initialised
}
```

**Why does Java do this?**
- Instance variables belong to an object and might be used by many methods, so Java makes sure they always hold a safe value.
- Local variables are used inside one method where you control the code, so Java forces you to initialise them and catches the mistake at **compile time**.

> **Interview:** Instance variables are created with the object and destroyed when it is garbage collected. They get default values (`0`, `null`, `false`) if not initialised, unlike local variables, which must be initialised before use.

---

## 6. Shadowing

- Happens when a variable in an **inner scope** has the **same name** as a variable in an **outer scope**, so the inner one **hides** the outer one.
- Inside that scope, the name refers to the inner variable.
- Mostly happens with parameters or local variables.

```java
class Demo {
    static int count = 5;

    void test() {
        int count = 1;                      // hides the static variable
        System.out.println(count);          // 1
        System.out.println(Demo.count);     // 5
    }
}
```

---

## 7. Variable-Length Arguments (varargs)

Used to take arguments when we **don't know how many** will be passed.

```java
public static void main(String[] args) {
    fun(2, 3, 4, 5, 6, 10, 25, 75);
}

static void fun(int... v) {
    System.out.println(Arrays.toString(v));
}
```

- `int... v` is a collection of arguments, stored as an **array**.

Multiple arguments with different data types:

```java
public static void main(String[] args) {
    fun(2, 3, "Priya", "Pooja");
}

static void fun(int a, int b, String... v) {
    // v holds "Priya", "Pooja"
}
```

- `String... v` is a **variable-length argument**.
- It must come **last** in the parameter list.

---

## 8. Method Overloading

- Defining **multiple methods with the same name in the same class** but with **different parameter lists**.
- Java decides which one to run based on the arguments you pass.

```java
class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
    String add(String name) {
        return name;
    }
    double add(double a, double b) {
        return a + b;
    }
}

public static void main(String[] args) {
    Calculator c = new Calculator();
    System.out.println(c.add(2, 3));         // 5
    System.out.println(c.add(2, 3, 4));      // 9
    System.out.println(c.add("Priya"));      // Priya
    System.out.println(c.add(2.5, 3.5));     // 6.0
}
```

### How can overloaded methods differ?
The parameter list must differ by one of:
1. **Number** of parameters
2. **Data types** of parameters
3. **Order** of types, e.g. `show(int a, String b)` or `show(String a, int b)`

> Java chooses at **compile time**, which is why overloading is called **compile-time polymorphism** (static binding).

---

## 9. Static and Instance Methods

| | Static method | Instance method |
|---|---------------|-----------------|
| Belongs to | the **class** | an **object** |
| How to call | without creating an object | you must create an object first |

```java
public class Calculator {
    static int add(int a, int b) {       // static method
        return a + b;
    }

    int sub(int a, int b) {              // instance method
        return a - b;
    }

    public static void main(String[] args) {
        int r1 = Calculator.add(5, 4);          // static call: no object needed
        System.out.println(r1);

        Calculator c = new Calculator();        // instance call: create object first,
        int r2 = c.sub(5, 4);                   // then call the method
        System.out.println(r2);
    }
}
```

### Rules

**1. Instance method can use everything** (instance variables and static variables).

```java
class Student {
    String name = "Priya";               // instance variable
    static String college = "BVRIT";     // static variable

    void show() {
        System.out.println(name);        // both values print
        System.out.println(college);
    }
}
```

**2. Static method cannot directly use an instance variable.**

```java
class Student {
    String name = "Priya";

    static void show() {
        // System.out.println(name);     // ERROR
        Student s = new Student();
        System.out.println(s.name);      // OK: through an object
    }
}
```

- Instance variables are created when the object is created, and then used to read.
- Without an object, the instance variable has no name to read.
- We need to **create the object** for the instance variable to use it in a static method.

> **Interview:** A static method belongs to the class and can be called without an object, but it can only directly access static members (variables). An instance method belongs to the object, needs an object to be called, and can access both instance and static members.

---

## 10. JVM Memory

- When a program runs, its data (variables, objects, method calls) must be stored in the computer's **RAM**.
- The JVM asks the OS for a block of RAM and divides it into areas. Each area stores a different kind of thing.

| Area | Stores |
|------|--------|
| **Stack** | local variables, method calls |
| **Heap** | objects, instance variables |
| **Method Area** | class info, static variables, constants |
| **PC Registers** | (shown in the JVM diagram) |

### Stack
- Stores **one frame per method call**.
- Each frame holds that method's **local variables and parameters**.
- Works in **LIFO** (last method called finishes first).
- Small and fast.
- Memory is **freed automatically** when the method returns.

### Heap
- Stores **objects** (everything created with `new`).
- Large, but slower than the stack.
- Objects stay until nothing refers to them; then the **garbage collector** removes them.

### Example: where does each thing live?

```java
class Student {
    String name;                          // instance variable  -> Heap (inside the object)
    static String college = "BVRIT";      // static variable    -> Method Area

    void display() {                      // instance method
        int year = 2026;                  // local variable     -> Stack
        System.out.println(name + " " + college + " " + year);
    }

    static void showCollege() {           // static method
        System.out.println(college);
    }
}

public class Main {
    public static void main(String[] args) {
        int age = 21;                         // local variable            -> Stack
        Student s = new Student();            // object -> Heap, reference variable s -> Stack
        s.name = "Priya";                     // instance variable
        s.display();                          // instance method call: via object
        Student.showCollege();                // static method call: via class
    }
}
```

> **Interview:** The JVM divides memory into areas. The **stack** stores method calls and local variables and is cleaned automatically when a method ends. The **heap** stores objects and is cleaned by the garbage collector. A reference variable lives on the stack and points to an object on the heap.

### Method Area

Stores **class-level data**: class structure, method bytecode, static variables, and the runtime constant pool. It is shared across threads and holds **one copy per class**.

| Item | What it holds |
|------|---------------|
| Class structure | class name, parent class, interfaces, modifiers |
| Method code | bytecode of every method (instance and static), constructors |
| Static variables | variables declared with `static` |
| Runtime constant pool | constants and symbolic references used by the class |
| Field and method info | names, types, access modifiers of fields and methods |

### String Pool

- The String Pool (String Constant Pool) is a special area **inside the heap** where Java stores **one copy of each unique string literal**, so it can be reused instead of creating duplicates.

```java
String a = "Priya";
String b = "Priya";
System.out.println(a == b);       // true  (both point to the same pooled string)
```

- Strings created with `new` are stored **outside the pool**.

```java
String a = "Priya";
String b = new String("Priya");
String c = new String("Priya");
System.out.println(a == b);       // false
System.out.println(a == c);       // false
```

> Java creates a **new object every time** with `new`, even if the same text already exists.

| Check | Compares |
|-------|----------|
| `a == c` | **addresses** (references) |
| `a.equals(c)` | **content** |

### Runtime Constant Pool (RCP)

- The class, field and method entries are called **symbolic references**, because they are stored as **names, not memory addresses**. The JVM converts them to a real address when first needed (this is called **resolution**).

Example for `class Main`:

| # | Entry |
|---|-------|
| #1 | Class: `Student` |
| #2 | Method: `Student.display()` |
| #3 | String: `"Priya"` |
| #4 | Integer: `1000` |

- When the bytecode says "call method #2", the JVM looks up that entry and finds that it means `Student.display()`.
- RCP is part of the **Method Area**.

> **Interview:** The RCP is a **per-class table in the method area**, created at **class loading**. It stores numeric constants, string literal references, and symbolic references to classes, fields and methods, which the JVM resolves to actual memory addresses at runtime.

### RCP vs String Pool

| Runtime Constant Pool | String Pool |
|-----------------------|-------------|
| **One per class** (3 classes → 3 separate RCPs) | **One for the whole JVM**, shared by every class |
| Lives in the Method Area | Lives in the Heap |

---

## 11. Garbage Collection

- The **automatic process** where the JVM finds objects in the heap that are **no longer used** and frees their memory.
- **Garbage**: an object is garbage when **no reference points to it** anymore.

### When does an object become garbage?

**1. Setting the reference to null**
```java
Student s = new Student();
s = null;          // no reference now: object is garbage
```

**2. Reassigning the reference**
```java
Student s1 = new Student("Priya", 21);
s1 = new Student("Ravi", 22);       // the Priya object loses its reference
```
- The `{Priya, 21}` object still exists in the heap, but there is **no way to reach it**. No variable holds its address, so the program can never use it again.
- That makes it **eligible for garbage collection**, and GC will remove it later.

**3. Method ends without a reference to the object**
```java
void test() {
    Student s = new Student();
}                                    // method ends -> object is garbage
```

**4. Anonymous object**
```java
new Student();
```

### Compare with changing a field

```java
Student s1 = new Student("Priya", 21);
s1.name = "Ravi";
```
The **same object** is modified, so there is **no garbage**.

### What if another variable also points to the old object?

```java
Student s1 = new Student("Priya", 21);   // 1. s1 -> object 101
Student s2 = s1;                         // 2. s1 and s2 point to the same object
s1 = new Student("Ravi", 22);            // 3. s1 moves to the new object 102
```
**No garbage is created**: `s2` still points to the Priya object.

> When a reference variable is reassigned to a new object, the old object loses that reference. If no other reference points to it, it becomes **unreachable** and **eligible for garbage collection**.

### Heap generations

Most objects die young, so the heap is divided to make GC faster.

| Region | Purpose |
|--------|---------|
| **Eden** | New objects are created here |
| **Survivor S0, S1** | Objects that survive a GC are moved here |
| **Old generation** | Objects that survive many GCs are promoted here (long-lived objects) |

Eden + S0 + S1 = **Young generation**.

| GC type | What it does |
|---------|--------------|
| **Minor GC** | Cleans the young generation; fast and frequent |
| **Major / Full GC** | Cleans the old generation; slower, can pause the program |

### Who cleans what?

| Area | How it is cleaned |
|------|-------------------|
| **Stack** | Freed automatically when the method returns |
| **Heap** | An object becomes eligible when it is unreachable, but the JVM removes it later, when GC runs (e.g. due to memory pressure). Exact timing is decided by the **JVM, not the programmer**. `System.gc()` is only a **request** |
| **Method Area** | Garbage collected only when a **class is unloaded**, which happens when its class loader becomes unreachable |

---

## 12. Anonymous Object

- An object created **without storing its address in any reference variable**.

```java
new Student().display();
```

- Used when the object is needed **only once**. It keeps the code short and lets the object become eligible for garbage collection immediately.
- It **cannot be reused**, because there is no reference to reach it.

| With reference variable | Without reference variable |
|-------------------------|----------------------------|
| `Student s = new Student("Priya", 21);` | `new Student("Priya", 21).display();` |
| `s.display();` | No reuse again |

---

## 13. Interview Answers in One Place

| Question | Answer |
|----------|--------|
| Why use methods? | They let us write a block of logic once and reuse it, making code modular, reusable, and easier to test and maintain. |
| Parameters vs arguments? | Parameters are the variables in the method definition (formal parameters). Arguments are the actual values passed when calling. |
| Is Java pass by value or reference? | Always **pass by value**. For objects and arrays, the value copied is the reference (address). |
| Instance variable lifecycle? | Created with the object, destroyed when garbage collected; default values (`0`, `null`, `false`) if not initialised. Local variables must be initialised before use. |
| Static vs instance method? | Static belongs to the class and can directly access only static members; instance belongs to the object and can access both. |
| What is method overloading? | Same method name, different parameter list (number, type, or order), resolved at compile time (compile-time polymorphism / static binding). |
| What is the Runtime Constant Pool? | A per-class table in the method area, created at class loading, storing constants and symbolic references that the JVM resolves to real addresses at runtime. |
| Stack vs heap? | Stack: method calls and local variables, auto-cleaned when a method ends. Heap: objects, cleaned by the garbage collector. The reference variable on the stack points to the object on the heap. |
| `==` vs `.equals()` for Strings? | `==` compares addresses; `.equals()` compares content. |

---

## Quick Revision Checklist

- [ ] for / while / do-while / enhanced for / nested loops
- [ ] Class vs object vs instance vs reference variable
- [ ] Naming conventions
- [ ] 4 types of methods by parameters and return
- [ ] Access modifiers
- [ ] Pass by value (primitives, String, arrays)
- [ ] Scope: local, block, for/if, instance, static
- [ ] Shadowing and varargs
- [ ] Method overloading (compile-time polymorphism)
- [ ] Static vs instance method rules
- [ ] Stack, Heap, Method Area
- [ ] String Pool and `==` vs `.equals()`
- [ ] Runtime Constant Pool
- [ ] Garbage collection and heap generations
- [ ] Anonymous object
