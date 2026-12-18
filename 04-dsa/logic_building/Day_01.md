# Day 01: Conditions and Basic Logic

**Date:** (add date)
**Topics covered:** if-else, ternary operator, `Math.max`, leap year, even or odd, vowel or consonant
**Problems solved:** 4
**File:** `Day_1.java`

## Summary of the Day

Practised decision-making with `if`, `else if`, `else`, and the logical operators `&&` and `||`. Most problems were solved in several ways. The mistakes were in **conditions** (equal values, operator precedence) and **missing cases** (negative numbers, uppercase letters).

---

## Problem 1: Largest of Three Numbers

**Difficulty:** Easy

**Example:** `10 30 20` gives `30`

### Approach 1: if-else

```java
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();
if (a > b && a > c) {
    System.out.println("The Largest number of Three Digits is " + a);
} else if (b > a && b > c) {
    System.out.println("The Largest number of Three Digits is " + b);
} else {
    System.out.println("The Largest number of Three Digits is " + c);
}
```

**Dry run (a = 10, b = 30, c = 20):**

| Check | Result |
|---|---|
| `a > b && a > c` (10 > 30) | false |
| `b > a && b > c` (30 > 10 and 30 > 20) | **true**, prints 30 |

**My mistake (equal values):** for `a = 5, b = 5, c = 3`:

| Check | Result |
|---|---|
| `a > b` (5 > 5) | false |
| `b > a` (5 > 5) | false |
| `else` | prints `c = 3`, which is **wrong** |

**Fix:** use `>=` so equal values still count:

```java
if (a >= b && a >= c) {
    System.out.println(a);
} else if (b >= a && b >= c) {
    System.out.println(b);
} else {
    System.out.println(c);
}
```

### Approach 2: ternary operator

```java
int largest = (a > b) ? a : b;
largest = (largest > c) ? largest : c;
System.out.println("Largest number: " + largest);
```

First find the larger of `a` and `b`, then compare it with `c`. This works for equal values too.

### Approach 3: `Math.max`

```java
int largest = Math.max(a, Math.max(b, c));
System.out.println("Largest number: " + largest);
```

### Approach 4: sort the array

```java
int[] arr = {a, b, c};
Arrays.sort(arr);
System.out.println("Largest number: " + arr[2]);
```

The largest value is at the last index after sorting. This needs `import java.util.*;`.

| Approach | Handles equal values? | Notes |
|---|---|---|
| if-else with `>` | No | Needs `>=` |
| Ternary | Yes | Short |
| `Math.max` | Yes | Shortest and easiest to read |
| Sort | Yes | Slower, because it sorts the whole array |

**Complexity:** Time O(1), Space O(1)

---

## Problem 2: Leap Year

**Difficulty:** Easy

**Correct rules:**

1. If the year is divisible by **400**, it is a leap year.
2. Otherwise, if it is divisible by **100**, it is **not** a leap year.
3. Otherwise, if it is divisible by **4**, it is a leap year.
4. Otherwise, it is not a leap year.

**Examples:** `2000` leap, `1900` not leap, `2024` leap, `2023` not leap.

**My code (wrong):**

```java
int a = sc.nextInt();
if (a % 400 == 0 || a % 4 == 0 && a % 400 == 0) {
    System.out.println("Leap Year");
} else {
    System.out.println("Leap Year");
}
```

**Correct code:**

```java
int year = sc.nextInt();
if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
    System.out.println("Leap Year");
} else {
    System.out.println("Not a Leap Year");
}
```

**Dry run:**

| Year | `% 400 == 0` | `% 4 == 0 && % 100 != 0` | Result |
|------|--------------|--------------------------|--------|
| 2000 | true | - | Leap Year |
| 1900 | false | `% 4 == 0` true, `% 100 != 0` false, so false | Not a Leap Year |
| 2024 | false | `% 4 == 0` true, `% 100 != 0` true, so true | Leap Year |
| 2023 | false | `% 4 == 0` false | Not a Leap Year |

**My mistakes:**

1. **Both branches printed "Leap Year".** The `else` must print "Not a Leap Year", so every year gave the same output.
2. **Wrong condition.** `a % 4 == 0 && a % 400 == 0` is redundant, because anything divisible by 400 is already caught by the first part. The real second rule is `divisible by 4 and NOT divisible by 100` (for example `2024`).
3. **Rule 2 in my notes was misleading.** "Divisible by 100 means not a leap year" is only true when the year is **not** also divisible by 400 (1900 is not leap, 2000 is).

**Remember:** `&&` runs before `||`, but add brackets so the condition is easy to read.

**Complexity:** Time O(1), Space O(1)

---

## Problem 3: Even or Odd

**Difficulty:** Basic

**Example:** `4` gives `Even`, `7` gives `Odd`

### Approach 1: modulus (best)

```java
int a = sc.nextInt();
if (a % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

Works for negative numbers too: `-4 % 2 = 0` (even) and `-3 % 2 = -1` (odd). So check `== 0` for even, and use `else` for odd. Do not check `== 1`.

### Approach 2: subtract 2 repeatedly

```java
while (a > 0) {
    a = a - 2;
}
if (a == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

**Dry run (a = 5):** 5 becomes 3, then 1, then -1. The loop stops, `a != 0`, so `Odd`.

**Dry run (a = 4):** 4 becomes 2, then 0. The loop stops, `a == 0`, so `Even`.

**Limitation:** for a **negative even** number such as `-4`, the loop never runs and `a != 0`, so it wrongly prints `Odd`. It also takes O(n) steps.

### Approach 3: bitwise AND

**My code (compile error):**

```java
if (a & 1 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

**Why it fails:** `==` has higher precedence than `&`, so Java first evaluates `1 == 0` (a boolean) and then tries `a & false`, which is an `int & boolean` error.

**Correct code:**

```java
if ((a & 1) == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

**Idea:** the last binary digit of an even number is 0, and of an odd number is 1. `a & 1` gives that last digit. For `6 = 110`, `6 & 1 = 0`, so even. For `7 = 111`, `7 & 1 = 1`, so odd.

### Approach 4: recursion (works for negative numbers)

```java
static boolean isEven(int a) {
    if (a == 0) {
        return true;
    }
    if (a == 1 || a == -1) {
        return false;
    }
    return isEven(a > 0 ? a - 2 : a + 2);
}
```

**My mistake:** I wrote this method inside `main`. A method must be declared **outside** `main`, inside the class, and called as `isEven(a)`.

**Dry run (a = -4):** `isEven(-4)` calls `isEven(-2)`, then `isEven(0)`, which returns `true`.

**Limitation:** it makes about `|a| / 2` calls, so a large value can cause a `StackOverflowError`.

| Approach | Negative numbers | Speed |
|---|---|---|
| `a % 2 == 0` | Works | O(1) |
| Subtract 2 loop | Wrong for negative even | O(n) |
| `(a & 1) == 0` | Works | O(1) |
| Recursion | Works | O(n) and uses stack |

**Complexity:** the `%` and `&` versions take Time O(1) and Space O(1).

---

## Problem 4: Vowel or Consonant

**Difficulty:** Basic

**Example:** `e` gives `vowel`, `k` gives `consonant`

**My code:**

```java
char ch = sc.next().charAt(0);
if (ch == 'a' || ch == 'i' || ch == 'e' || ch == 'o' || ch == 'u') {
    System.out.println("vowels");
} else {
    System.out.println("consonants");
}
```

**Dry run (ch = 'e'):** `ch == 'e'` is true, so it prints `vowels`.

**My mistakes:**

1. **Uppercase letters.** `'A'` is not equal to `'a'`, so `A` is wrongly called a consonant.
2. **Non-letters.** A digit like `5` or a symbol like `#` is printed as a consonant.
3. **Wording.** One character is a "vowel", not "vowels".

**Correct code:**

```java
char ch = Character.toLowerCase(sc.next().charAt(0));
if (!Character.isLetter(ch)) {
    System.out.println("Not an alphabet");
} else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
    System.out.println("Vowel");
} else {
    System.out.println("Consonant");
}
```

**Remember:**

- `sc.next().charAt(0)` reads a word and takes its first character, because `Scanner` has no `nextChar()`.
- `Character.toLowerCase(ch)` makes `'A'` into `'a'`, so you only compare lowercase letters.
- `Character.isLetter(ch)` checks that the input is an alphabet.

**Complexity:** Time O(1), Space O(1)

---

## Key Learnings of the Day

- Use `>=` when equal values must also be handled (largest of three).
- `Math.max` and the ternary operator are shorter and safer than long if-else chains.
- Check **every** branch of an if-else, since both branches printed the same text in the leap year code.
- Leap year: `year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)`.
- Bitwise: always put brackets, `(a & 1) == 0`, because `==` runs before `&`.
- In Java, `-3 % 2` is `-1`, so check for `== 0`, not `== 1`.
- A method must be declared outside `main`.
- Test edge cases: equal values, negative numbers, uppercase letters, non-letters.

## Revise Again

- [ ] Problem 1: Largest of three (equal values with `>=`)
- [ ] Problem 2: Leap year (full rule and the `else` branch)
- [ ] Problem 3: Even or odd (bitwise brackets, negative numbers)
- [ ] Problem 4: Vowel or consonant (uppercase and non-letters)
