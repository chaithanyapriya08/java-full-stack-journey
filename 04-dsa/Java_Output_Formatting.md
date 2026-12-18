# Java Notes: Output Statements and Formatting

## 1. `System.out.print()`

- Prints output on the **same line**.
- Does not move the cursor to the next line.

```java
System.out.print("Hello");
System.out.print("Java");
```

**Output:**

```
HelloJava
```

---

## 2. `System.out.println()`

- Prints output and **moves the cursor to the next line**.
- Useful for normal, line-by-line output.

```java
System.out.println("Hello");
System.out.println("Java");
```

**Output:**

```
Hello
Java
```

---

## 3. `System.out.printf()`

- Prints **formatted output**.
- Lets you control alignment, field width, decimal places, and number padding.
- Does **not** automatically move to the next line. Use `%n` to start a new line.

```java
System.out.printf("Age: %d%n", 21);
```

**Output:**

```
Age: 21
```

**General syntax:**

```java
System.out.printf("format", values);
```

---

## 4. Format Specifiers

Format specifiers are placeholders used inside `printf()` to display values.

| Specifier | Description                               | Example     |
|-----------|-------------------------------------------|-------------|
| `%d`      | Integer                                   | `100`       |
| `%f`      | Floating-point number (`float` or `double`) | `10.500000` |
| `%s`      | String                                    | `Hello`     |
| `%c`      | Character                                 | `A`         |
| `%b`      | Boolean                                   | `true`      |
| `%n`      | New line                                  | Starts a new line |
| `%%`      | Literal percentage symbol                 | `%`         |

**Example:**

```java
int age = 21;
double price = 12.5;
String language = "Java";
char grade = 'A';
boolean passed = true;

System.out.printf("%d%n", age);
System.out.printf("%f%n", price);
System.out.printf("%s%n", language);
System.out.printf("%c%n", grade);
System.out.printf("%b%n", passed);
```

**Output:**

```
21
12.500000
Java
A
true
```

---

## 5. Width and Alignment

The **width** is the minimum number of character positions reserved for a value. It does **not** truncate a value that is longer than the width.

| Format  | Description                                 |
|---------|---------------------------------------------|
| `%10s`  | String right-aligned in a width of 10       |
| `%-10s` | String left-aligned in a width of 10        |
| `%10d`  | Integer right-aligned in a width of 10      |
| `%-10d` | Integer left-aligned in a width of 10       |
| `%05d`  | Integer padded with leading zeroes to a width of 5 |

**Example:**

```java
System.out.printf("|%10s|%n", "Java");
System.out.printf("|%-10s|%n", "Java");
System.out.printf("%05d%n", 25);
```

**Output:**

```
|      Java|
|Java      |
00025
```

> **Remember:**
> - `-` means **left alignment**. Without `-`, values are right-aligned by default.
> - `0` adds **leading zeroes** for numeric values.
> - Width is a **minimum**, not a maximum.

---

## 6. Decimal Formatting

Use `.number` to specify how many digits should appear after the decimal point.

For example, with `double number = 12.56789;`:

| Format | Output      |
|--------|-------------|
| `%f`   | `12.567890` |
| `%.1f` | `12.6`      |
| `%.2f` | `12.57`     |
| `%.3f` | `12.568`    |
| `%.0f` | `13`        |

**Example:**

```java
double price = 99.9876;
System.out.printf("%.2f%n", price);
```

**Output:**

```
99.99
```

> `printf()` rounds the **displayed** value to the requested number of decimal places. It does **not** change the original variable.

---

## 7. Difference between `print()`, `println()`, and `printf()`

| Feature                                | `print()` | `println()` | `printf()` |
|----------------------------------------|:---------:|:-----------:|:----------:|
| Displays output                        | Yes       | Yes         | Yes        |
| Automatically starts a new line        | No        | Yes         | No         |
| Supports format specifiers             | No        | No          | Yes        |
| Controls alignment and decimal places  | No        | No          | Yes        |

---

## 8. Common Examples

```java
System.out.printf("%d", 100);        // Integer: 100
System.out.printf("%s", "Java");     // String: Java
System.out.printf("%c", 'A');        // Character: A
System.out.printf("%.2f", 12.567);   // Decimal: 12.57
System.out.printf("%03d", 8);        // Zero padding: 008
System.out.printf("%-10s", "Java");  // Left-aligned String
System.out.printf("%n");             // New line
System.out.printf("Score: 90%%");    // Prints: Score: 90%
```

---

## 9. Quick Revision

| Format  | Remember                                       |
|---------|------------------------------------------------|
| `%d`    | Integer                                        |
| `%f`    | Floating-point number                          |
| `%s`    | String                                         |
| `%c`    | Character                                      |
| `%b`    | Boolean                                        |
| `%n`    | New line                                       |
| `%%`    | Percentage symbol                              |
| `%-10s` | Left-aligned String, width 10                  |
| `%10s`  | Right-aligned String, width 10                 |
| `%03d`  | Integer with minimum width 3 and leading zeroes |
| `%.2f`  | Two digits after the decimal point             |

---

**Printing Double Quotes and Escape Sequences**

To print double quotes (`"`) in the output, use the escape character `\`.

## Syntax

```java
System.out.println("\"Hello Java\"");
```

**Output:**

```
"Hello Java"
```

## Examples

```java
System.out.println("\"Java\"");
System.out.println("She said, \"Hello\"");
System.out.println("\"Welcome to Java Programming\"");
```

**Output:**

```
"Java"
She said, "Hello"
"Welcome to Java Programming"
```

## Important Escape Sequences

| Escape sequence | Meaning       |
|-----------------|---------------|
| `\"`            | Double quote  |
| `\'`            | Single quote  |
| `\\`            | Backslash     |
| `\n`            | New line      |
| `\t`            | Tab           |
| `\b`            | Backspace     |

> **Remember:** `\"` is used to print double quotes inside a Java String.
## Key Takeaway

Use `print()` for same-line output, `println()` for output followed by a new line, and `printf()` when you need formatted output.
