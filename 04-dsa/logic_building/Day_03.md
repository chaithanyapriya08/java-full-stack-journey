# Day 03: Number Problems and Arrays

**Date:** 16-12-2026
**Topics covered:** loops, digits, divisors, GCD and LCM, arrays (max, second max, reverse, count, sorted check)
**Problems solved:** 11
**Platform:** Practice and GeeksforGeeks

## Summary of the Day

Started with number problems (Armstrong, Perfect, Strong, GCD, LCM) and moved to arrays. The biggest lessons were **time limits** (use `sqrt(n)` or Euclid instead of looping to `n/2`), **loop conditions** (use the same variable you update), and **array bounds** (`i < arr.length - 1` when using `arr[i + 1]`).

---

## Problem 1: Print Numbers from 0 to n

**Difficulty:** Easy

**Example:** `n = 3` prints `0 1 2 3` (no space after the last number)

**Approach:** Print a space *before* every number except the first.

**My wrong code:**

```java
int i = 0;
while (i <= n) {
    System.out.print(i + " ");
    i++;
}
```

This prints `0 1 2 3 ` with a trailing space.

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

**Alternative:** print the number first, then print a space only if `i < n`.

**Complexity:** Time O(n), Space O(1)

**My mistake:** I printed a space after every number, so the output had an extra space at the end. A judge can mark a correct answer wrong because of it.

| | Output |
|---|---|
| Mine (n = 3) | `0 1 2 3 ` |
| Expected | `0 1 2 3` |

---

## Problem 2: Armstrong Number (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** A number is an Armstrong number if the sum of each digit raised to the power of the digit count equals the number.

**Example:** `153` gives `1^3 + 5^3 + 3^3 = 153`, so `true`. `100` gives `1`, so `false`.

**Approach:**

1. Save the original number and count its digits.
2. Take each digit with `n % 10`, raise it to the power of the count, and add it to `sum`.
3. Remove the digit with `n / 10`.
4. Compare `sum` with the original.

```java
class Solution {
    public boolean armstrongNumber(int n) {
        int original = n;
        int sum = 0;
        int count = 0;
        int temp = n;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        while (n > 0) {
            int dig = n % 10;
            sum = sum + (int) Math.pow(dig, count);
            n = n / 10;
        }
        return original == sum;
    }
}
```

**Dry run (n = 153):** count = 3.

| n | dig | dig^3 | sum |
|---|-----|-------|-----|
| 153 | 3 | 27 | 27 |
| 15 | 5 | 125 | 152 |
| 1 | 1 | 1 | 153 |

`153 == 153`, so it returns `true`.

**Complexity:** Time O(d) where d is the number of digits, Space O(1)

**My mistake:** My digit-counting loop was `while (n > 0)` but it divided `temp`, so `n` never changed and the loop never ended (infinite loop). **Fix:** `while (temp > 0)`. The condition must use the variable you update.

**Alternative for counting digits:**

```java
int digits = String.valueOf(n).length();
```

This needs no loop. Example: `1634` gives `4`.

**Remember:**

- Save `original` first, because the loop changes `n`.
- `Math.pow` returns a `double`, so cast with `(int)`. It is safe here because `n < 10^6`.

---

## Problem 3: Perfect Number (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** A perfect number equals the sum of its proper divisors (all divisors except itself). `28 = 1 + 2 + 4 + 7 + 14`.

**My first code (correct, but Time Limit Exceeded):**

```java
class Solution {
    static boolean isPerfect(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }
        return n == sum;
    }
}
```

**Faster code (loop to sqrt):**

```java
class Solution {
    static boolean isPerfect(int n) {
        if (n <= 1) {
            return false;
        }
        int sum = 1;                          // 1 divides every number
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                if (i != n / i) {             // do not add a square root twice
                    sum += n / i;
                }
            }
        }
        return sum == n;
    }
}
```

**Idea:** divisors come in pairs. For `28`, `2 x 14` and `4 x 7`. When `i` divides `n`, you also get `n / i`, so you only loop up to `sqrt(n)`.

**Dry run of my first code (n/2 loop), n = 28:** `i` runs from 1 to 14, `sum` starts at 0.

| i | 28 % i | Divides? | sum |
|---|--------|----------|-----|
| 1 | 0 | yes | 1 |
| 2 | 0 | yes | 3 |
| 3 | 1 | no | 3 |
| 4 | 0 | yes | 7 |
| 5 | 3 | no | 7 |
| 6 | 4 | no | 7 |
| 7 | 0 | yes | 14 |
| 8 | 4 | no | 14 |
| 9 | 1 | no | 14 |
| 10 | 8 | no | 14 |
| 11 | 6 | no | 14 |
| 12 | 4 | no | 14 |
| 13 | 2 | no | 14 |
| 14 | 0 | yes | 28 |

`28 == 28`, so `true`. This took **14 iterations**.

**Dry run of the sqrt version, n = 28:** `Math.sqrt(28) = 5.29`, so `i` runs from 2 to 5. `sum` starts at 1.

| i | 28 % i | Added | sum |
|---|--------|-------|-----|
| 2 | 0 | `2` and `14` | 17 |
| 3 | 1 | nothing | 17 |
| 4 | 0 | `4` and `7` | 28 |
| 5 | 3 | nothing | 28 |

`28 == 28`, so `true`. This took only **4 iterations**.

**Dry run with `Math.sqrt`, n = 36:** `Math.sqrt(36) = 6.0`, so `i` runs from 2 to 6. `sum` starts at 1.

| i | 36 % i | Added | sum |
|---|--------|-------|-----|
| 2 | 0 | `2` and `18` | 21 |
| 3 | 0 | `3` and `12` | 36 |
| 4 | 0 | `4` and `9` | 49 |
| 5 | 1 | nothing | 49 |
| 6 | 0 | only `6`, because `6 == 36/6` | 55 |

`55 != 36`, so `false`. Without the `i != n / i` check, `6` would be added twice.

**Complexity:** Time goes from O(n) to **O(sqrt n)**, Space O(1).

**My mistake:** Time Limit Exceeded. I looped up to `n / 2`, which is O(n). For `n = 10^9` that is about 500 million steps.

### Concept notes: why `n / 2` and `sqrt(n)`

**Why no proper factor exists after `n / 2`:**

- Every factor pair multiplies to `n`. Leaving out `1 x n`, the smallest multiplier is 2, so the largest proper factor is `n / 2`.
- Dividing `n` by any `i` between `n / 2` and `n` gives a value between 1 and 2, so `n % i` is never 0.
- The only factor above `n / 2` is `n` itself, which is excluded.

(`n / 2` is an upper limit, not always a factor. For odd `n`, the largest proper factor is at most `n / 3`.)

**Three loop limits:**

| Loop limit | Idea | Time |
|---|---|---|
| `i < n` | Check every number below `n` | O(n) |
| `i <= n / 2` | Stop at the halfway point | O(n) |
| `i <= Math.sqrt(n)` with `sum = 1` | Divisors come in pairs `(i, n / i)` | O(sqrt n) |

**Comparison for n = 10,000:**

| Loop limit | Iterations | Speed | Best for |
|---|---|---|---|
| `i < n` | 9,999 | Slowest | Basic understanding |
| `i <= n / 2` | 5,000 | Moderate | Beginners and exams |
| `i <= Math.sqrt(n)` | 99 | Fastest | Large numbers and interviews |

**`Math.sqrt(n)` vs `i * i <= n`:** both are O(sqrt n). `i * i <= n` uses only integer math and avoids calculating `sqrt` every step. Use `(long) i * i` for very large `n` to avoid overflow.

---

## Problem 4: Strong Number (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** A number is a Strong Number if it equals the sum of the factorials of its digits. `145 = 1! + 4! + 5! = 1 + 24 + 120`.

**Approach:**

1. Save the original number.
2. Take the last digit with `n % 10` and calculate its factorial with an inner loop.
3. Add it to `sum`, then remove the digit with `n / 10`.
4. Compare `original == sum`.

```java
class Solution {
    public boolean isStrong(int n) {
        int original = n;
        int sum = 0;
        while (n > 0) {
            int f = 1;
            int dig = n % 10;
            while (dig >= 1) {
                f = f * dig;
                dig--;
            }
            sum = sum + f;
            n = n / 10;
        }
        return original == sum;
    }
}
```

**Dry run (n = 145):**

| n | dig | Factorial | sum |
|---|-----|-----------|-----|
| 145 | 5 | 120 | 120 |
| 14 | 4 | 24 | 144 |
| 1 | 1 | 1 | 145 |

`145 == 145`, so `true`.

**Dry run (n = 5314):** factorials are 24, 1, 6, 120, so `sum = 151`. `151 != 5314`, so `false`.

**Complexity:** Time O(d), Space O(1)

**My mistake:** None reported.

**Remember:**

- `int f = 1;` must be **inside** the outer loop so it resets for every digit.
- `0! = 1`: when the digit is 0, the inner loop does not run and `f` stays 1, which is correct.

**Faster version (store factorials of 0 to 9):**

```java
int[] fact = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
int original = n, sum = 0;
while (n > 0) {
    sum += fact[n % 10];
    n /= 10;
}
return original == sum;
```

---

## Problem 5: GCD of Two Numbers (GeeksforGeeks)

**Difficulty:** Basic

**Problem:** Find the GCD of `a` and `b` without the built-in function. Constraints: `1 <= a, b <= 10^9`.

**Approach (Euclidean algorithm):** GCD(a, b) = GCD(b, a % b). Repeat until `b` is 0. The answer is `a`.

```java
class Solution {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
}
```

**Brute-force version (too slow for large values):**

```java
int gcd = 1;
int min = Math.min(a, b);
for (int i = 1; i <= min; i++) {
    if (a % i == 0 && b % i == 0) {
        gcd = i;
    }
}
return gcd;
```

**Dry run (a = 20, b = 28):**

| Step | a | b | rem = a % b |
|------|---|---|-------------|
| 1 | 20 | 28 | 20 |
| 2 | 28 | 20 | 8 |
| 3 | 20 | 8 | 4 |
| 4 | 8 | 4 | 0 |
| 5 | 4 | 0 | stop |

GCD = **4**.

**Case 1: first number larger (a = 36, b = 24)**

| Step | a | b | a % b |
|------|---|---|-------|
| 1 | 36 | 24 | 12 |
| 2 | 24 | 12 | 0 |
| 3 | 12 | 0 | stop |

GCD = 12.

**Case 2: first number smaller (a = 24, b = 36)**

| Step | a | b | a % b |
|------|---|---|-------|
| 1 | 24 | 36 | 24 |
| 2 | 36 | 24 | 12 |
| 3 | 24 | 12 | 0 |
| 4 | 12 | 0 | stop |

GCD = 12.

**Why the same code works for both cases:** if `a < b`, then `a % b = a`, so the first step swaps the two numbers. No `if` is needed.

| | Brute force | Euclidean |
|---|---|---|
| Time | O(min(a, b)) | O(log(min(a, b))) |
| For values near 10^9 | About 10^9 steps (TLE) | About 45 steps |

**Remember:** any number that divides both `a` and `b` also divides `a % b`, so the common divisors stay the same while the numbers shrink.

**My mistake:** None reported.

---

## Problem 6: LCM of Two Numbers

**Difficulty:** Easy

**Formula:** LCM(a, b) = (a x b) / GCD(a, b)

### Approach 1: using GCD

```java
class Solution {
    public static int lcm(int a, int b) {
        int x = a;
        int y = b;

        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }

        int gcd = a;

        return (x / gcd) * y;
    }
}
```

I saved `a` and `b` in `x` and `y` first, because the GCD loop changes them.

**Dry run (a = 4, b = 6):**

| Step | a | b | rem |
|------|---|---|-----|
| 1 | 4 | 6 | 4 |
| 2 | 6 | 4 | 2 |
| 3 | 4 | 2 | 0 |
| 4 | 2 | 0 | stop |

`gcd = 2`, so LCM = `(4 / 2) * 6 = 12`.

**Remember:**

- **Divide first:** `(x / gcd) * y` avoids overflow that `(x * y) / gcd` could cause.
- If the constraints allow values up to 10^9, the LCM can reach 10^18, so use `long`.

**Complexity:** Time O(log(min(a, b))), Space O(1)

### Approach 2: brute force

```java
public static void main(String[] args) {
    int a = 3, b = 6;

    int lcm = Math.max(a, b);

    while (true) {
        if (lcm % a == 0 && lcm % b == 0) {
            System.out.println("LCM of " + a + " and " + b + " = " + lcm);
            break;
        }
        lcm++;
    }
}
```

The LCM is at least `max(a, b)`, so start there and go up until a number is divisible by both.

**Dry run (a = 4, b = 6):**

| lcm | lcm % 4 == 0 | lcm % 6 == 0 | Both? |
|-----|--------------|--------------|-------|
| 6 | no | yes | no |
| 7 | no | no | no |
| 8 | yes | no | no |
| 9 | no | no | no |
| 10 | no | no | no |
| 11 | no | no | no |
| 12 | yes | yes | **yes, print 12** |

For `a = 3, b = 6`, the first value `6` passes both checks, so it prints `6` at once.

**Faster tweak:** use `lcm += Math.max(a, b);` so you only check multiples of the larger number.

**Complexity:** Time up to O(a x b) in the worst case, Space O(1)

| | GCD method | Brute force |
|---|---|---|
| Time | O(log(min(a, b))) | O(a x b) worst case |
| Inputs up to 10^9 | Works | Time Limit Exceeded |

**My mistake:** None reported.

---

## Problem 7: Largest in Array (GeeksforGeeks)

**Difficulty:** Basic

**Problem:** Return the largest element of an array. Values can be negative (`-10^6 <= arr[i] <= 10^6`).

**Note:** I pasted my `isSorted` code under this problem by mistake, so I need to write my own solution for it. Below is the standard solution to compare with.

```java
int max = arr[0];
for (int i = 1; i < arr.length; i++) {
    if (arr[i] > max) {
        max = arr[i];
    }
}
return max;
```

**Remember:** start with `arr[0]`, not `0`. If every element is negative, a starting value of `0` would be wrongly returned.

**Complexity:** Time O(n), Space O(1)

---

## Problem 8: Second Largest (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** Return the second largest element. It must not equal the largest. Return `-1` if it does not exist.

**Approach:** One pass, tracking `firstMax` and `secondMax`.

```java
class Solution {
    public int getSecondLargest(int[] arr) {
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > firstMax) {
                secondMax = firstMax;
                firstMax = arr[i];
            } else if (arr[i] > secondMax && arr[i] < firstMax) {
                secondMax = arr[i];
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            return -1;
        }
        return secondMax;
    }
}
```

**Dry run (arr = [12, 35, 1, 10, 34, 1]):**

| arr[i] | What happens | firstMax | secondMax |
|--------|--------------|----------|-----------|
| 12 | bigger than first | 12 | MIN |
| 35 | bigger than first, old first becomes second | 35 | 12 |
| 1 | not > 12 | 35 | 12 |
| 10 | not > 12 | 35 | 12 |
| 34 | > 12 and < 35 | 35 | **34** |
| 1 | no change | 35 | 34 |

The answer is **34**. For `[10, 10, 10]`, `secondMax` stays `MIN_VALUE`, so it returns `-1`.

**Complexity:** Time O(n), Space O(1)

**My mistakes:**

| Mistake | Correct |
|---|---|
| `int *arr, int n` (C syntax) | `int[] arr` and `arr.length` (Java syntax) |
| `arr[i] < secondMax` | `arr[i] > secondMax` |
| `secondMax == 0` to check "not found" | Start with `Integer.MIN_VALUE` and check `secondMax == Integer.MIN_VALUE` |

With the wrong `<` check, the `1` in the example would replace `12` as second largest, and the final answer would be `1`, not `34`.

**Warning about the `found` flag version:** setting `found = true` on the very first element means `[10, 10, 10]` returns `Integer.MIN_VALUE` instead of `-1`. Use the `secondMax == Integer.MIN_VALUE` check above.

**Remember:**

1. `Integer.MIN_VALUE` handles negative numbers.
2. `arr[i] > secondMax` finds a bigger second-largest candidate.
3. `arr[i] < firstMax` stops duplicates of the largest from becoming the second largest.

---

## Problem 9: Reverse Array (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** Reverse the array in place.

**Approach (two pointers):** swap the first and last elements, then move both pointers inward.

```java
class Solution {
    public void reverseArray(int arr[]) {
        int l = 0;
        int j = arr.length - 1;
        while (l < j) {
            int temp = arr[l];
            arr[l] = arr[j];
            arr[j] = temp;
            l++;
            j--;
        }
    }
}
```

**Dry run (arr = [1, 4, 3, 2, 6, 5]):**

| l | j | Swap | Array after |
|---|---|------|-------------|
| 0 | 5 | arr[0] and arr[5] | [5, 4, 3, 2, 6, 1] |
| 1 | 4 | arr[1] and arr[4] | [5, 6, 3, 2, 4, 1] |
| 2 | 3 | arr[2] and arr[3] | [5, 6, 2, 3, 4, 1] |
| 3 | 2 | `l < j` is false, stop | [5, 6, 2, 3, 4, 1] |

**Complexity:** Time O(n), Space O(1) (in place)

**My mistake:** None. Tip: name the pointers `left` and `right`, because `l` looks like the number `1`.

---

## Problem 10: Count Odd and Even (GeeksforGeeks)

**Difficulty:** Basic

**Problem:** Return the count of odd elements first, then the count of even elements.

```java
class Solution {
    public int[] countOddEven(int[] arr) {
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        return new int[]{oddCount, evenCount};
    }
}
```

**Dry run (arr = [1, 2, 3, 4, 5]):** odd count goes 1, 2, 3 and even count goes 1, 2, so the result is `[3, 2]`.

**Complexity:** Time O(n), Space O(1)

**My mistake:** None.

**Remember:**

- The return order is `{oddCount, evenCount}`.
- Using `else` is safer than `arr[i] % 2 == 1`, because in Java `-3 % 2` is `-1`, so that check would miss negative odd numbers.

---

## Problem 11: Check Sorted Array (GeeksforGeeks)

**Difficulty:** Easy

**Problem:** Return `true` if the array is sorted in non-decreasing order.

```java
class Solution {
    public boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i + 1] < arr[i]) {
                return false;
            }
        }
        return true;
    }
}
```

**Dry run (arr = [90, 80, 100, 70, 40, 30]):** at `i = 0`, `arr[1] = 80 < arr[0] = 90`, so it returns `false` at once. For `[10, 20, 30, 40, 50]`, no pair is out of order, so it returns `true`.

**Complexity:** Time O(n), Space O(1)

**My mistake:**

| My code | Correct code |
|---|---|
| `i < arr.length` | `i < arr.length - 1` |
| `arr[i + 1]` goes out of bounds on the last index | `arr[i + 1]` stays inside the array |

`arr.length = 5`, so the last valid index is 4. Since I use `arr[i + 1]`, I must stop when `i = 3`.

**Remember:** when accessing `arr[i + 1]`, use `i < arr.length - 1`.

**Edge cases:** a single element returns `true`. Equal neighbours are allowed, because only `<` is checked.

---

## Key Learnings of the Day

- Print separators **before** items (except the first) to avoid a trailing space.
- A loop condition must use the variable that the loop updates (`while (temp > 0)`, not `n > 0`).
- Looping to `n / 2` is too slow for big `n`. Use `sqrt(n)` for divisors and the Euclidean algorithm for GCD.
- Divisors come in pairs, so skip the repeat for perfect squares (`i != n / i`).
- LCM = `(a / gcd) * b`. Divide first and use `long` for large values.
- Arrays are zero-indexed. With `arr[i + 1]`, stop at `i < arr.length - 1`.
- Start a max search with `arr[0]` (or `Integer.MIN_VALUE`), not `0`.
- Use Java syntax (`int[] arr`, `arr.length`), not C syntax.

## Revise Again

- [ ] Problem 2: Armstrong (the `temp` loop)
- [ ] Problem 3: Perfect Number (sqrt method and the `i != n / i` check)
- [ ] Problem 5: GCD (do it without looking)
- [ ] Problem 6: LCM (`long` overflow)
- [ ] Problem 7: Largest in Array (write my own code)
- [ ] Problem 8: Second Largest (`>` vs `<`, `MIN_VALUE`)
- [ ] Problem 11: Check Sorted Array (loop bound)
