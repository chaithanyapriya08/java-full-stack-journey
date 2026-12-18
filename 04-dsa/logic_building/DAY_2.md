# Day 02: Logic Building (Loops and Math)

**Date:** 14-12-2026
**Topics covered:** while loop, for loop, digits of a number, basic formulas, Fibonacci, prime numbers
**Problems solved:** 12

## Summary of the Day

Practised digit-based problems using `% 10` and `/ 10`, and basic formulas. Most errors came from setup, not logic: the `package` line, variable names that did not match, and declaring one variable twice.

---

## Problem 1: Reverse a Number

**Difficulty:** Easy

**Example:** `123` gives `321`

**Approach:**

1. Take the last digit with `n % 10`.
2. Build the answer with `rev = rev * 10 + dig`.
3. Remove the last digit with `n = n / 10`.
4. Repeat until `n` is 0.

```java
int n = sc.nextInt();
int rev = 0;
while (n != 0) {
    int dig = n % 10;
    rev = rev * 10 + dig;
    n = n / 10;
}
System.out.println(rev);
```

**Complexity:** Time O(log n), Space O(1)

**My mistake:** None in the logic.

---

## Problem 2: Celsius to Fahrenheit

**Difficulty:** Easy

**Formula:** `F = (C * 9 / 5) + 32`

```java
double c = sc.nextDouble();
double f = (c * 9 / 5) + 32;
System.out.println("c to f:" + f);
```

**Complexity:** Time O(1), Space O(1)

**Note:** Use `double`. With `int`, `9 / 5` becomes `1` and the answer is wrong.

---

## Problem 3: Fahrenheit to Celsius

**Difficulty:** Easy

**Formula:** `C = (F - 32) * 5 / 9`

```java
double fahrenheit = sc.nextDouble();
double celsius = (fahrenheit - 32) * 5 / 9;
System.out.println("f to c:" + celsius);
```

**Complexity:** Time O(1), Space O(1)

**My mistake:** I spelled the variable `celcius`. The correct spelling is `celsius`. It still runs, but use the correct spelling.

---

## Problem 4: Sum of N Natural Numbers

**Difficulty:** Easy

**Example:** `n = 5` gives `1 + 2 + 3 + 4 + 5 = 15`

```java
int n = sc.nextInt();
int sum = 0;
for (int i = 1; i <= n; i++) {
    sum += i;
}
System.out.println("sum of n natural numbers: " + sum);
```

**Shortcut formula:** `n * (n + 1) / 2`, which is O(1).

**Complexity:** Time O(n), Space O(1)

**My mistake:** My loop started at `i = 0`. It still gives the right answer because adding 0 changes nothing, but natural numbers start from 1.

---

## Problem 5: Factorial

**Difficulty:** Easy

**Example:** `5! = 5 * 4 * 3 * 2 * 1 = 120`

```java
int n = sc.nextInt();
int original = n;
int f = 1;
while (n >= 1) {
    f = f * n;
    n--;
}
System.out.println("Factorial of " + original + " is " + f);
```

**Complexity:** Time O(n), Space O(1)

**My mistake:** I wrote `"Factorial of n" + original + "is"` with no spaces, so the output was `Factorial of n5is120`. Add spaces inside the strings.

**Edge cases:** `0! = 1` (the loop does not run and `f` stays 1, which is correct). `int` overflows after `12!`; use `long` for bigger values.

---

## Problem 6: Count Digits of a Number

**Difficulty:** Easy

**Example:** `12345` gives `5`

```java
int n = sc.nextInt();
int count = 0;
while (n != 0) {
    count++;
    n /= 10;
}
System.out.println("number of digits is " + count);
```

**Complexity:** Time O(log n), Space O(1)

**My mistake:** I created `int digits = n % 10;` but never used it. Remove variables you do not use.

**Edge cases:** For `0` this prints `0`, but the answer should be `1`. Fix: `if (n == 0) count = 1;`

---

## Problem 7: Palindrome Number

**Difficulty:** Easy

**Example:** `121` is a palindrome, `123` is not.

**Approach:**

1. Save the original number in `original`, because the loop destroys `n`.
2. Reverse the number as in Problem 1.
3. If `original == rev`, it is a palindrome.

```java
int n = sc.nextInt();
int original = n;
int rev = 0;
while (n != 0) {
    int dig = n % 10;
    rev = rev * 10 + dig;
    n /= 10;
}
if (original == rev) {
    System.out.println("Palindrome Number");
} else {
    System.out.println("Not Palindrome Number");
}
```

**Complexity:** Time O(log n), Space O(1)

**My mistakes:**

1. I declared `int newRev = 0;` but used `reverse` in the loop. Use one variable name everywhere.
2. Several programs were pasted into one `main` method, so `rev` was declared twice (`variable rev is already defined`). Use one problem per file, or comment out the others.

**Edge cases:** A negative number such as `-121` should be "Not Palindrome". Add a check for `n < 0` first.

---

## Problem 8: Print Numbers from 0 to n

**Difficulty:** Easy

**Example:** `n = 3` prints `0 1 2 3` (no space after the last number)

**Approach:**

1. Start with `i = 0` and loop while `i <= n`.
2. Print a space before every number except the first.
3. Print the number, then do `i++`.

**My wrong code:**

```java
int i = 0;
while (i <= n) {
    System.out.print(i + " ");
    i++;
}
```

This prints `0 1 2 3 ` with a **trailing space** after the last number.

**Correct code:**

```java
int i = 0;
while (i <= n) {
    if (i > 0) {
        System.out.print(" ");
    }
    System.out.print(i);
    i++;
}
```

**Alternative:** print the number first, then add a space only if `i < n`.

**Complexity:** Time O(n), Space O(1)

**My mistake:** I printed a space after every number, so the output had an extra space at the end.

| | My output | Expected output |
|---|---|---|
| n = 3 | `0 1 2 3 ` | `0 1 2 3` |

**Remember:** Print spaces before the numbers (except the first), not after them. Online judges such as HackerRank and LeetCode may mark a correct answer wrong because of a trailing space.

---

## Problem 9: Fibonacci Series (first n numbers)

**Difficulty:** Easy

**Example:** `n = 5` prints `0 1 1 2 3`

**Approach:**

1. Start with `a = 0` and `b = 1`.
2. Print `a`.
3. Calculate the next number: `next = a + b`.
4. Shift forward: `a = b`, then `b = next`.
5. Repeat `n` times.

**My first code (wrong output):**

```java
int sum = 0;
int a = 0;
int b = 1;
for (int i = 1; i <= n; i++) {
    System.out.print(a);
    sum = a + b;
    a = b;
    b = sum;
}
```

For `n = 5` this prints `01123`, because there is **no space** between the numbers.

**Corrected code:**

```java
int a = 0;
int b = 1;
int i = 1;
while (i <= n) {
    System.out.print(a + " ");
    int next = a + b;
    a = b;
    b = next;
    i++;
}
```

**Complexity:** Time O(n), Space O(1)

**My mistakes:**

1. I printed `a` with no separator, so the numbers ran together.
2. The corrected version prints a **trailing space** after the last number (same mistake as Problem 8). Print the space before each number except the first.
3. The variable `sum` is a confusing name for the next Fibonacci number; `next` says what it is.

**Edge cases:** `n = 1` prints `0`. `int` overflows after about the 46th Fibonacci number; use `long` for bigger values.

---

## Problem 10: Check if a Number is Prime

**Difficulty:** Easy

**Example:** `7` is prime, `9` is not prime.

**Approach:**

1. Numbers `0` and `1` (and negatives) are not prime.
2. Check divisors from `2` up to `sqrt(n)`. If any divides `n`, it is not prime.
3. If none divides it, it is prime.

**My first code (bug):**

```java
for (int i = 2; i < Math.sqrt(n); i++) {
    if (n % i == 0) {
        isPrime = false;
        break;
    }
}
```

**Corrected code:**

```java
int n = sc.nextInt();
boolean isPrime = true;
if (n <= 1) {
    isPrime = false;
} else {
    for (int i = 2; i <= Math.sqrt(n); i++) {
        if (n % i == 0) {
            isPrime = false;
            break;
        }
    }
}
if (isPrime) {
    System.out.println("Prime");
} else {
    System.out.println("Not Prime");
}
```

**Complexity:** Time O(sqrt n), Space O(1)

**My mistakes:**

1. I used `i < Math.sqrt(n)` instead of `i <= Math.sqrt(n)`. For `n = 4`, the loop never checks `2` (because `2 < 2` is false), so `4` was wrongly shown as Prime. Same for `9`, `25`, `49`: **perfect squares need `<=`**.
2. I printed with `System.err.println`. `err` is the error stream; use `System.out.println` so the answer counts as normal output.

**Edge cases:** `0`, `1`, `2` (prime), `4`, `9` (perfect squares), a large prime.

---

## Problem 11: Print All Prime Numbers from 2 to n

**Difficulty:** Easy

**Example:** `n = 10` prints `2 3 5 7`

**Approach:**

1. Loop `i` from `2` to `n`.
2. For each `i`, assume it is prime, then try dividing by `j` from `2` to `sqrt(i)`.
3. If any `j` divides `i`, mark it not prime and stop that inner loop.
4. Print `i` if it is still prime.

```java
int n = sc.nextInt();
for (int i = 2; i <= n; i++) {
    boolean isPrime = true;
    for (int j = 2; j <= Math.sqrt(i); j++) {
        if (i % j == 0) {
            isPrime = false;
            break;
        }
    }
    if (isPrime) {
        System.out.print(i + " ");
    }
}
```

**Complexity:** Time O(n * sqrt n), Space O(1)

**My mistake:** I tested this with a small range (2 to 4) after the `<` bug in Problem 10. The `<=` fix is what makes `4` get rejected correctly. The output also has a **trailing space** after the last prime.

**Note:** `boolean isPrime = true;` must be declared **inside** the outer loop, so it resets to `true` for every number.

---

## Problem 12: `isPrime` Method (GeeksforGeeks style)

**Difficulty:** Easy

**Problem:** Write a method that returns `true` if `n` is prime, otherwise `false`.

```java
class Solution {
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
```

**Complexity:** Time O(sqrt n), Space O(1)

**My mistake:** I wrote `class Solution` **inside** the `main` method in `Practice.java`, and I never called `isPrime`. Put `class Solution` outside `main` (below the `Practice` class or in its own file), and call it like `Solution.isPrime(7)`. On GeeksforGeeks and LeetCode, you submit only the `Solution` class.

**Tip:** Returning early with `return false` is cleaner than using a flag variable, and this method can be reused in Problem 11.

---

## Setup Mistakes (VS Code)

- VS Code added `package Day_02;`. Delete the `package` line; folder names like `04-dsa` are not valid package names.
- The file name must match the class name: `Reverse.java` for `public class Reverse`.
- Click **Skip Changes** when the Java extension offers refactoring after a file move.

## Key Learnings of the Day

- `n % 10` gives the last digit and `n / 10` removes it.
- Save the original value before a loop changes it.
- Declare each variable with its type only once in a method.
- For a prime check, loop up to `sqrt(n)` with `<=`, not `<`, or perfect squares like 4 and 9 look prime.
- Use `System.out`, not `System.err`, for answers.
- Put helper classes and methods outside `main`, and call them.
- Check the output text for missing or extra spaces. A trailing space can fail a judge.

## Revise Again

- [ ] Problem 5: Factorial (overflow with `long`)
- [ ] Problem 6: Count digits (the `0` case)
- [ ] Problem 7: Palindrome (negative numbers)
- [ ] Problem 8: Print 0 to n (no trailing space)
- [ ] Problem 9: Fibonacci (separator and trailing space)
- [ ] Problem 10: Prime check (`<=` sqrt, perfect squares)
- [ ] Problem 11: Primes in a range
- [ ] Problem 12: `isPrime` method outside `main`
