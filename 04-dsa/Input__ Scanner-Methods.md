
# Java Scanner – `next()` vs `nextLine()`

## 1. Scanner Methods

| Method | Purpose | Example Input |
|---|---|---|
| `nextInt()` | Reads an integer | `25` |
| `nextDouble()` | Reads a decimal number | `3.14` |
| `next()` | Reads only one word | `Hello` |
| `nextLine()` | Reads an entire line, including spaces | `Hello Java World` |

## 2. What is the Newline Problem?

When you use `nextInt()` or `nextDouble()`, Scanner reads the value but leaves the newline character (`\n`) in the input buffer.

If you immediately use `nextLine()`, it consumes that leftover newline and returns an empty String.

### Example – Problem

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int age = scan.nextInt();
        String name = scan.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);

        scan.close();
    }
}
```

**Input:**
```text
21
Priya
```

**Output:**
```text
Age: 21
Name:
```

Why? `nextLine()` consumes the leftover newline instead of reading `Priya`.

## 3. How to Solve the Newline Problem?

Use an extra `nextLine()` to consume the leftover newline.

### Correct Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int age = scan.nextInt();
        scan.nextLine(); // Consume leftover newline

        String name = scan.nextLine(); // Read actual String

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);

        scan.close();
    }
}
```

**Input:**
```text
21
Priya
```

**Output:**
```text
Age: 21
Name: Priya
```

## 4. Remember This Flow

When taking different types of input:

```java
int i = scan.nextInt();
double d = scan.nextDouble();

scan.nextLine(); // Consume leftover newline

String s = scan.nextLine(); // Read actual String
```

| Step | Method | Purpose |
|---|---|---|
| 1 | `nextInt()` | Reads integer |
| 2 | `nextDouble()` | Reads decimal |
| 3 | `nextLine()` | Consumes leftover newline |
| 4 | `nextLine()` | Reads actual String |

## 5. Quick Difference

| `next()` | `nextLine()` |
|---|---|
| Reads one word | Reads entire line |
| Stops at whitespace | Stops at Enter |
| Cannot read spaces as part of one input | Can read spaces |

**Example:**

Input:
```text
Hello Java World
```

- `next()` → `Hello`
- `nextLine()` → `Hello Java World`

---

## Key Point to Remember

**Whenever you use `nextInt()`, `nextDouble()`, or other token-based methods before `nextLine()`, remember to consume the leftover newline when necessary.**
