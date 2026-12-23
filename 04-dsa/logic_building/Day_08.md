# Day 08: Arrays and Math Logic

**Date:** 22-12-2026
**Topics covered:** counting, sorting, min and max, triangle rule, rectangle overlap
**Problems solved:** 5
**Platform:** LeetCode

## Summary of the Day

Five easy problems where **thinking before coding** saved work: count negatives instead of multiplying (overflow), sort and check only one triangle condition, and check when rectangles do **not** overlap. The main lessons were **integer overflow**, **strict vs non-strict comparisons** (`>` vs `>=`, `<=` vs `<`) and **comparing the right boundaries**.

**How these notes are written:** the brute force approach (code and dry run), then the approaches I coded myself (code and dry run). Other methods are only mentioned, with no code, until I write them myself.

---

## Problem 1: Sign of the Product of an Array (LeetCode 1822)

**Difficulty:** Easy

**Goal:** return `1` if the product of all numbers is positive, `-1` if negative, and `0` if it is zero.

**Examples:** `[-1,-2,-3,-4,3,2,1]` gives `1`. `[1,5,0,2,-3]` gives `0`. `[-1,1,-1,1,-1]` gives `-1`.

### Approach 1: Brute force (multiply everything, then check the sign)

```java
class Solution {
    public int arraySign(int[] nums) {
        int product = nums[0];
        for (int i = 1; i < nums.length; i++) {
            product = product * nums[i];
        }
        if (product > 0) {
            return 1;
        } else if (product < 0) {
            return -1;
        } else {
            return 0;
        }
    }
}
```

**Dry run (nums = [-1, -2, -3, -4, 3, 2, 1]):**

| i | nums[i] | product |
|---|---------|---------|
| start | - | -1 |
| 1 | -2 | 2 |
| 2 | -3 | -6 |
| 3 | -4 | 24 |
| 4 | 3 | 72 |
| 5 | 2 | 144 |
| 6 | 1 | 144 |

`144 > 0`, so it returns **1**.

**Dry run (nums = [1, 5, 0, 2, -3]):** the product goes 1, 5, 0, 0, 0. It is `0`, so it returns **0**.

**Complexity:** Time O(n), Space O(1).

**The problem: integer overflow.** An `int` holds only values from -2,147,483,648 to 2,147,483,647. With up to 1000 numbers of size up to 100, the real product is far too big, and the wrapped-around value can have the **wrong sign, or even become 0**.

A real failing case within the constraints is **16 copies of `100`**. The true product is positive, so the answer is `1`. But `100^16` is a multiple of 2^32, so the `int` result wraps around to **0**, and this code returns `0`.

(An example like `[100000, 100000, 100000]` also overflows, but it breaks the constraint `-100 <= nums[i] <= 100`.)

### Approach 2: Count the negatives (my solution)

**Idea:** the sign depends only on **zeros** and **how many numbers are negative**:

- If any element is `0`, the product is `0`.
- An **even** number of negatives gives a positive product, so return `1`.
- An **odd** number of negatives gives a negative product, so return `-1`.

```java
class Solution {
    public int arraySign(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                return 0;
            }
            if (nums[i] < 0) {
                count++;
            }
        }
        return count % 2 == 0 ? 1 : -1;
    }
}
```

**Dry run (nums = [-1, -2, -3, -4, 3, 2, 1]):**

| i | nums[i] | Action | count |
|---|---------|--------|-------|
| 0 | -1 | negative | 1 |
| 1 | -2 | negative | 2 |
| 2 | -3 | negative | 3 |
| 3 | -4 | negative | 4 |
| 4 | 3 | positive, skip | 4 |
| 5 | 2 | positive, skip | 4 |
| 6 | 1 | positive, skip | 4 |

`4 % 2 == 0`, so it returns **1**.

**Dry run (nums = [1, 5, 0, 2, -3]):** `1` and `5` are skipped. At `i = 2`, `nums[2] == 0`, so it returns **0** at once.

**Dry run (nums = [-1, 1, -1, 1, -1]):** the negatives are at indexes 0, 2 and 4, so `count = 3`. `3 % 2 == 1`, so it returns **-1**.

**Complexity:** Time O(n), Space O(1), with no overflow possible.

### Other ways to solve it (no code yet)

- **Keep a sign variable:** start with `sign = 1`, flip it (`sign = -sign`) for every negative number, and return `0` on a zero. It is the same idea as counting, with one variable.

### Comparison

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (multiply all) | O(n) | O(1) | Overflows, so it can give the wrong sign or `0` |
| Count negatives (my solution) | O(n) | O(1) | Safe, with an early exit on `0` |

### My mistake

| Mistake | Correction |
|---|---|
| Multiplying all the numbers to find the sign | Integer overflow can give a wrong result. Count the negatives instead. |

**What I learned:**

1. Avoid unnecessary multiplication when only the **sign** is needed.
2. Know the limits of `int` (about plus or minus 2.1 billion).
3. Counting is safer than calculating the whole product.
4. Writing the brute force first is fine for understanding the problem, but always check its limits (like overflow) before trusting it.

**Edge cases:**

| Input | Result |
|---|---|
| `[0]` | 0 |
| `[-5]` | -1 |
| `[7]` | 1 |
| `[-1, -1]` | 1 (two negatives) |

---

## Problem 2: Fizz Buzz (LeetCode 412)

**Difficulty:** Easy

**Goal:** for each number from 1 to `n`, add `"FizzBuzz"` if it is divisible by both 3 and 5, `"Fizz"` if by 3, `"Buzz"` if by 5, otherwise the number as a string.

### Approach 1: Brute force (check each number with if-else), my solution

```java
import java.util.*;

class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                result.add("FizzBuzz");
            } else if (i % 3 == 0) {
                result.add("Fizz");
            } else if (i % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }
}
```

The imports are needed in VS Code, because LeetCode adds them for you.

**Dry run (n = 15):**

| i | i % 3 == 0 | i % 5 == 0 | Added |
|---|------------|------------|-------|
| 1 | no | no | "1" |
| 2 | no | no | "2" |
| 3 | yes | no | "Fizz" |
| 4 | no | no | "4" |
| 5 | no | yes | "Buzz" |
| 6 | yes | no | "Fizz" |
| 7 | no | no | "7" |
| 8 | no | no | "8" |
| 9 | yes | no | "Fizz" |
| 10 | no | yes | "Buzz" |
| 11 | no | no | "11" |
| 12 | yes | no | "Fizz" |
| 13 | no | no | "13" |
| 14 | no | no | "14" |
| 15 | yes | yes | "FizzBuzz" |

The result matches Example 3: `["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]`.

**Complexity:** Time O(n), Space O(n) for the answer list.

**Remember:** the **FizzBuzz** check (`i % 3 == 0 && i % 5 == 0`) must come **first**. If you check `i % 3 == 0` first, `15` would give `"Fizz"` and the `FizzBuzz` branch would never run.

### Other ways to solve it (no code yet)

- **Shorter check:** use `i % 15 == 0` instead of `i % 3 == 0 && i % 5 == 0`, since a number divisible by both 3 and 5 is divisible by 15.
- **StringBuilder method:** start with an empty text, append `"Fizz"` if divisible by 3, append `"Buzz"` if divisible by 5, and use the number if the text is still empty. This makes it easy to add more rules later.
- **Counters instead of `%`:** keep two counters that count up to 3 and 5 and reset to 0, which avoids the modulo operator.

All of these are O(n) too, so Approach 1 is already optimal in time. The other versions only make the code shorter or easier to extend.

**My mistake:** none reported.

**Edge cases:**

| Input | Result |
|---|---|
| `n = 1` | `["1"]` |
| `n = 3` | `["1","2","Fizz"]` |
| `n = 5` | `["1","2","Fizz","4","Buzz"]` |

---

## Problem 3: Average Salary Excluding the Minimum and Maximum Salary (LeetCode 1491)

**Difficulty:** Easy

**Goal:** find the average of all salaries after removing the one smallest and the one largest.

**Examples:** `[4000, 3000, 1000, 2000]` gives `2500.0`. `[1000, 2000, 3000]` gives `2000.0`.

### Approach 1: Brute force (sort, then add the middle numbers), my solution

**Idea:** after sorting, the minimum is first and the maximum is last, so add everything from index `1` to `length - 2`.

```java
import java.util.Arrays;

class Solution {
    public double average(int[] salary) {
        Arrays.sort(salary);

        double sum = 0;

        for (int i = 1; i < salary.length - 1; i++) {
            sum += salary[i];
        }

        return sum / (salary.length - 2);
    }
}
```

**Dry run (salary = [4000, 3000, 1000, 2000]):** after sorting, it is `[1000, 2000, 3000, 4000]`.

| i | salary[i] | sum |
|---|-----------|-----|
| 1 | 2000 | 2000 |
| 2 | 3000 | 5000 |

The loop stops at `i = 3`. The count is `4 - 2 = 2`, so `5000 / 2 =` **2500.0**.

**Dry run (salary = [1000, 2000, 3000]):** it is already sorted.

| i | salary[i] | sum |
|---|-----------|-----|
| 1 | 2000 | 2000 |

The count is `3 - 2 = 1`, so `2000 / 1 =` **2000.0**.

**Complexity:** Time O(n log n) because of the sorting, Space O(1) extra. `Arrays.sort` changes the input array.

### Approach 2: Optimized (find min and max in one pass, then add the rest), my solution

**Idea:** find the smallest and largest salary with one loop. Then add every salary that is neither of them, and count how many were added.

```java
class Solution {
    public double average(int[] salary) {
        int min = salary[0];
        int max = salary[0];
        for (int i = 1; i < salary.length; i++) {
            if (salary[i] < min) {
                min = salary[i];
            }
            if (salary[i] > max) {
                max = salary[i];
            }
        }
        double sum = 0;
        int count = 0;
        for (int j = 0; j < salary.length; j++) {
            if (salary[j] != min && salary[j] != max) {
                sum = sum + salary[j];
                count++;
            }
        }
        return sum / count;
    }
}
```

**Dry run (salary = [4000, 3000, 1000, 2000]):** `min` and `max` both start at `4000`.

| i | salary[i] | min | max |
|---|-----------|-----|-----|
| 1 | 3000 | 3000 | 4000 |
| 2 | 1000 | 1000 | 4000 |
| 3 | 2000 | 1000 | 4000 |

Second loop:

| j | salary[j] | Not min and not max? | sum | count |
|---|-----------|----------------------|-----|-------|
| 0 | 4000 | no (it is max) | 0 | 0 |
| 1 | 3000 | yes | 3000 | 1 |
| 2 | 1000 | no (it is min) | 3000 | 1 |
| 3 | 2000 | yes | 5000 | 2 |

`5000 / 2 =` **2500.0**.

**Dry run (salary = [1000, 2000, 3000]):** the first loop gives `min = 1000` and `max = 3000`. In the second loop, `1000` and `3000` are skipped, and only `2000` is added, so `sum = 2000` and `count = 1`. The answer is `2000 / 1 =` **2000.0**.

**Complexity:** Time O(n) with two passes, Space O(1).

**Why `!= min && != max` works:** the problem says all salaries are **unique**, so exactly one element equals the minimum and exactly one equals the maximum. With duplicates, this code would remove **every** copy of the min and max, and the answer would be wrong. The sorting approach has no such limit.

### Other ways to solve it (no code yet)

- **One pass with totals:** add all salaries and find `min` and `max` in the same loop, then compute `(total - min - max) / (n - 2)`. This needs only one loop.

### Comparison

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (sort, add the middle) | O(n log n) | O(1) | Shortest to write, changes the array |
| Optimized (min and max, then sum) | O(n) | O(1) | Needs unique values |

### My mistake

| Mistake | Correction |
|---|---|
| Typed `mport java.util.Arrays;` | It must be `import java.util.Arrays;` (a typo like this causes a compile error) |

**Remember:**

- Keep `sum` as a `double` (or cast with `(double) sum / count`). If both `sum` and `count` are `int`, then `sum / count` does **integer division** and loses the decimal part. For example, `5 / 2` gives `2`, not `2.5`.
- The count is `n - 2`, because one minimum and one maximum are removed.

**Edge cases:**

| Input | Result |
|---|---|
| `[1000, 2000, 3000]` | `2000.0` (only one middle number) |
| `[1000, 2000, 3000, 4000, 5000]` | `3000.0` (the middle three are `2000 + 3000 + 4000 = 9000`, and `9000 / 3 = 3000`) |

---

## Problem 4: Largest Perimeter Triangle (LeetCode 976)

**Difficulty:** Easy

**Goal:** pick three lengths that form a triangle with non-zero area, and return the largest possible perimeter. Return `0` if no triangle is possible.

**Examples:** `[2, 1, 2]` gives `5`. `[1, 2, 1, 10]` gives `0`. `[2, 3, 4, 5, 10]` gives `12`.

**Triangle rule:** three sides form a triangle only if **each** side is smaller than the sum of the other two. If `a + b == c`, the triangle is flat and has zero area, so the check must be strictly `>`.

### Approach 1: Brute force (try every triple)

**Idea:** try every group of three sides, check all three triangle conditions, and keep the largest perimeter.

```java
class Solution {
    public int largestPerimeter(int[] nums) {
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    int a = nums[i];
                    int b = nums[j];
                    int c = nums[k];
                    if (a + b > c && a + c > b && b + c > a) {
                        max = Math.max(max, a + b + c);
                    }
                }
            }
        }
        return max;
    }
}
```

**Dry run (nums = [2, 1, 2]):** there is only one triple.

| Triple (a, b, c) | a + b > c | a + c > b | b + c > a | Valid? | max |
|------------------|-----------|-----------|-----------|--------|-----|
| (2, 1, 2) | 3 > 2 yes | 4 > 1 yes | 3 > 2 yes | yes | **5** |

The answer is **5**.

**Dry run (nums = [1, 2, 1, 10]):**

| Triple (a, b, c) | Check | Valid? | max |
|------------------|-------|--------|-----|
| (1, 2, 1) | 1 + 1 > 2 is false | no | 0 |
| (1, 2, 10) | 1 + 2 > 10 is false | no | 0 |
| (1, 1, 10) | 1 + 1 > 10 is false | no | 0 |
| (2, 1, 10) | 2 + 1 > 10 is false | no | 0 |

The answer is **0**.

**Complexity:** Time O(n^3), Space O(1). With `n` up to 10^4, that is about 10^11 steps, so it gives Time Limit Exceeded.

### Approach 2: Sort, check every consecutive triple, keep the maximum (my commented code)

**Idea:** sort the array. Then three neighbours `nums[i], nums[i+1], nums[i+2]` have `a <= b <= c`, so `c` is the largest side and only `a + b > c` needs checking. Check all triples from right to left and keep the largest perimeter.

```java
import java.util.*;

class Solution {
    public int largestPerimeter(int[] nums) {
        int perimeter = 0;
        int sum = 0;
        Arrays.sort(nums);
        for (int i = nums.length - 3; i >= 0; i--) {
            int a = nums[i];
            int b = nums[i + 1];
            int c = nums[i + 2];
            if (a + b > c) {
                sum = a + b + c;
            }
            perimeter = Math.max(perimeter, sum);
        }
        return perimeter;
    }
}
```

**Dry run (nums = [2, 3, 4, 5, 10], already sorted):**

| i | (a, b, c) | a + b > c | sum | perimeter |
|---|-----------|-----------|-----|-----------|
| 2 | (4, 5, 10) | 9 > 10 no | 0 | 0 |
| 1 | (3, 4, 5) | 7 > 5 yes | 12 | 12 |
| 0 | (2, 3, 4) | 5 > 4 yes | 9 | 12 |

The answer is **12**. The loop kept going after finding `12`, which wastes time.

**Dry run (nums = [1, 2, 1, 10]):** after sorting, it is `[1, 1, 2, 10]`.

| i | (a, b, c) | a + b > c | sum | perimeter |
|---|-----------|-----------|-----|-----------|
| 1 | (1, 2, 10) | 3 > 10 no | 0 | 0 |
| 0 | (1, 1, 2) | 2 > 2 no | 0 | 0 |

The answer is **0**.

**A small point:** `sum` is never reset when a triple is invalid, so it can keep an older value. This is harmless here, because `Math.max` ignores it, but it is confusing. Returning at the first valid triple (Approach 3) avoids it.

**Complexity:** Time O(n log n) for the sorting, Space O(1).

### Approach 3: Sort, then return at the first valid triple (my final code)

**Idea:** the same as Approach 2, but stop immediately. We start from the three **largest** numbers, so the **first valid triple has the largest perimeter**. Every triple to its left has smaller sides and a smaller perimeter.

```java
import java.util.*;

class Solution {
    public int largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        for (int i = nums.length - 3; i >= 0; i--) {
            int a = nums[i];
            int b = nums[i + 1];
            int c = nums[i + 2];
            if (a + b > c) {
                return a + b + c;
            }
        }
        return 0;
    }
}
```

**Dry run (nums = [2, 3, 4, 5, 10]):**

| i | (a, b, c) | a + b > c | Action |
|---|-----------|-----------|--------|
| 2 | (4, 5, 10) | 9 > 10 no | move left |
| 1 | (3, 4, 5) | 7 > 5 yes | **return 12** |

**Dry run (nums = [2, 1, 2]):** after sorting, it is `[1, 2, 2]`. At `i = 0`: `(1, 2, 2)`, `1 + 2 > 2` is true, so it returns **5**.

**Dry run (nums = [1, 2, 1, 10]):** after sorting, it is `[1, 1, 2, 10]`. At `i = 1`: `(1, 2, 10)`, `3 > 10` is false. At `i = 0`: `(1, 1, 2)`, `2 > 2` is false. The loop ends, so it returns **0**.

**Complexity:** Time O(n log n) (the sorting is the slowest step), Space O(1).

### Why this works (my notes, checked)

1. **Only one check is needed.** After sorting, `a <= b <= c`. Then `a + c > b` and `b + c > a` are always true for positive lengths, because `c` is at least as big as `b`, and `a` is positive. Only `a + b > c` can fail.
2. **Why neighbours are enough.** For a fixed largest side `c`, the best partners are the two biggest numbers just below it. If those two fail (`a + b <= c`), any smaller pair fails too.
3. **Why return immediately.** We start with the three largest numbers, so the first valid triple has the largest perimeter.
4. **Why `>` and not `>=`.** `a + b == c` gives a flat shape with zero area, which the problem does not allow.

**Overflow check:** the biggest perimeter is `3 x 10^6`, which fits in an `int`.

### Other ways to solve it (no code yet)

- **Max-heap (priority queue):** repeatedly take the three largest values and check the triangle rule. It is the same idea as sorting, with O(n log n) time.

### Comparison

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (all triples) | O(n^3) | O(1) | Too slow for `n = 10^4` |
| Sort, check all neighbours, keep max | O(n log n) | O(1) | Correct, but keeps looping |
| Sort, return at the first valid triple | O(n log n) | O(1) | Best of the three |

### My mistakes

| Mistake | Correction |
|---|---|
| `Arrays.sort` is used without `import java.util.*;` | VS Code needs the import. LeetCode adds it for you. |
| `sum` is not reset in the commented version | Use `return a + b + c` at the first valid triple instead |

**Edge cases:**

| Input | Result | Why |
|---|---|---|
| `[1, 1, 2]` | 0 | `1 + 1 > 2` is false (flat triangle) |
| `[3, 3, 3]` | 9 | equilateral |
| `[1, 2, 3, 4]` | 9 | `(2, 3, 4)`: `5 > 4` is true |
| `[5, 5, 10]` | 0 | `5 + 5 > 10` is false |

---

## Problem 5: Rectangle Overlap (LeetCode 836)

**Difficulty:** Easy

**Goal:** return `true` if two rectangles share an area bigger than zero. Touching only at an edge or a corner does **not** count.

**How to read each rectangle:** `[x1, y1, x2, y2]` is `[left, bottom, right, top]`.

| Index | Meaning |
|-------|---------|
| `rec[0]` | x1, **left** |
| `rec[1]` | y1, **bottom** |
| `rec[2]` | x2, **right** |
| `rec[3]` | y2, **top** |

**Remember:** X is horizontal (left and right), Y is vertical (bottom and top).

**Examples:** `[0,0,2,2]` and `[1,1,3,3]` gives `true`. `[0,0,1,1]` and `[1,0,2,1]` gives `false`. `[0,0,1,1]` and `[2,2,3,3]` gives `false`.

### Approach 1: Brute force (build the overlap region and check its size)

**Idea:** the overlap, if it exists, is a rectangle with:

- left edge = the **larger** of the two left edges
- right edge = the **smaller** of the two right edges
- bottom edge = the **larger** of the two bottom edges
- top edge = the **smaller** of the two top edges

The rectangles overlap only if both its width and its height are **greater than 0**. (Checking every point is not possible, because the coordinates go up to 10^9.)

```java
class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        int left = Math.max(rec1[0], rec2[0]);
        int right = Math.min(rec1[2], rec2[2]);
        int bottom = Math.max(rec1[1], rec2[1]);
        int top = Math.min(rec1[3], rec2[3]);

        int width = right - left;
        int height = top - bottom;

        return width > 0 && height > 0;
    }
}
```

**Dry run (Example 1: rec1 = [0,0,2,2], rec2 = [1,1,3,3]):**

| Value | Calculation | Result |
|-------|-------------|--------|
| left | max(0, 1) | 1 |
| right | min(2, 3) | 2 |
| bottom | max(0, 1) | 1 |
| top | min(2, 3) | 2 |
| width | 2 - 1 | 1 |
| height | 2 - 1 | 1 |

`width > 0 && height > 0` is true, so it returns **true**.

**Dry run (Example 2: rec1 = [0,0,1,1], rec2 = [1,0,2,1]):**

| Value | Calculation | Result |
|-------|-------------|--------|
| left | max(0, 1) | 1 |
| right | min(1, 2) | 1 |
| bottom | max(0, 0) | 0 |
| top | min(1, 1) | 1 |
| width | 1 - 1 | **0** |
| height | 1 - 0 | 1 |

The width is 0, so the rectangles only touch along an edge, and it returns **false**.

**Dry run (Example 3: rec1 = [0,0,1,1], rec2 = [2,2,3,3]):** `left = 2`, `right = 1`, so `width = -1`. A negative width means a gap, so it returns **false**.

**Complexity:** Time O(1), Space O(1).

**Overflow check:** the biggest difference is `10^9 - (-10^9) = 2 x 10^9`, which still fits in an `int` (max about 2.14 x 10^9).

### Approach 2: Optimized (check for separation), my solution

**Idea:** it is easier to ask **"when do they NOT overlap?"** Two rectangles do not overlap if one is completely to the left, right, below or above the other. If **any** of these four is true, return `false`. Otherwise they overlap.

```java
class Solution {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {
        if (rec1[2] <= rec2[0] ||
            rec2[2] <= rec1[0] ||
            rec1[3] <= rec2[1] ||
            rec2[3] <= rec1[1]) {
            return false;
        }
        return true;
    }
}
```

| Condition | Meaning |
|-----------|---------|
| `rec1[2] <= rec2[0]` | Right edge of 1 is left of (or touching) the left edge of 2 |
| `rec2[2] <= rec1[0]` | Right edge of 2 is left of (or touching) the left edge of 1 |
| `rec1[3] <= rec2[1]` | Top of 1 is below (or touching) the bottom of 2 |
| `rec2[3] <= rec1[1]` | Top of 2 is below (or touching) the bottom of 1 |

**Dry run (Example 1: rec1 = [0,0,2,2], rec2 = [1,1,3,3]):**

| Check | Values | Result |
|-------|--------|--------|
| `rec1[2] <= rec2[0]` | 2 <= 1 | false |
| `rec2[2] <= rec1[0]` | 3 <= 0 | false |
| `rec1[3] <= rec2[1]` | 2 <= 1 | false |
| `rec2[3] <= rec1[1]` | 3 <= 0 | false |

No separation condition is true, so it returns **true**.

**Dry run (Example 2: rec1 = [0,0,1,1], rec2 = [1,0,2,1]):** `rec1[2] <= rec2[0]` is `1 <= 1`, which is true, so it returns **false** at once.

**Dry run (Example 3: rec1 = [0,0,1,1], rec2 = [2,2,3,3]):** `rec1[2] <= rec2[0]` is `1 <= 2`, which is true, so it returns **false**.

**Dry run (corner touching: rec1 = [0,0,1,1], rec2 = [1,1,2,2]):** `rec1[2] <= rec2[0]` is `1 <= 1`, which is true, so it returns **false**. This is why the check uses `<=`, not `<`.

**Dry run (plus shape: rec1 = [0,1,3,2], rec2 = [1,0,2,3]):** one rectangle is wide and the other is tall, and they cross each other.

| Check | Values | Result |
|-------|--------|--------|
| `rec1[2] <= rec2[0]` | 3 <= 1 | false |
| `rec2[2] <= rec1[0]` | 2 <= 0 | false |
| `rec1[3] <= rec2[1]` | 2 <= 0 | false |
| `rec2[3] <= rec1[1]` | 3 <= 1 | false |

It returns **true**, which is correct, since they share the area `[1, 2] x [1, 2]`.

**Complexity:** Time O(1), Space O(1).

### Other ways to solve it (no code yet)

- **Shorter version:** return the opposite conditions in one line, using `<` and `&&` instead of `<=` and `||`. It means the same as the code above.
- **Check the x-range and y-range separately:** the rectangles overlap only if their x-intervals overlap **and** their y-intervals overlap, each with positive length. This is the same idea as Approach 1.

### Comparison

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (build the overlap region) | O(1) | O(1) | Easy to see and draw |
| Optimized (check for separation) | O(1) | O(1) | Shortest, no extra variables |

### My mistakes

| Mistake | Correction |
|---|---|
| Thought `x2` is the top | `rec[2]` is x2 (**right**) and `rec[3]` is y2 (**top**). X is horizontal (left and right), Y is vertical (bottom and top). |
| Compared the same indexes of both rectangles (`rec1[0] <= rec2[0]`, `rec1[1] <= rec2[1]`, and so on) | Compare **opposite** boundaries: right of one with left of the other, top of one with bottom of the other |
| Not sure about touching edges and corners | Touching does not overlap, so use `<=`, not `<` |
| Not sure about `\|\|` | If **even one** separation condition is true, the rectangles do not overlap. Use `\|\|`, then return `false`. |

**Proof that the same-index comparison was wrong:** take the overlapping Example 1 (`[0,0,2,2]` and `[1,1,3,3]`). The old check `rec1[0] <= rec2[0]` is `0 <= 1`, which is true, so the code returns `false`. But the rectangles do overlap, so the answer is wrong.

**Remember:**

- Boundaries: **Right of 1 vs Left of 2**, **Right of 2 vs Left of 1**, **Top of 1 vs Bottom of 2**, **Top of 2 vs Bottom of 1**.
- Positive shared area gives `true`. Only edge touching gives `false`. Only corner touching gives `false`.
- A common wrong idea is "check whether a corner of one rectangle lies inside the other". The plus-shape example above shows why it fails: they overlap, but no corner is inside the other rectangle.

**Edge cases:**

| Input | Result | Why |
|---|---|---|
| `[0,0,2,2]` and `[0,0,2,2]` (same rectangle) | true | fully overlapping |
| `[0,0,4,4]` and `[1,1,2,2]` (one inside the other) | true | the inner one is the overlap |
| `[0,0,1,1]` and `[1,1,2,2]` (corner touch) | false | zero area |
| `[0,0,1,1]` and `[1,0,2,1]` (edge touch) | false | zero width |

---

## Key Learnings of the Day

- When only the **sign** is needed, count the negatives (and check for zero). Multiplying can overflow `int` and give a wrong sign.
- Know the limits of `int`: about plus or minus 2.1 billion.
- In Fizz Buzz, check the **both** condition first (`i % 3 == 0 && i % 5 == 0`), or `Fizz` will catch every multiple of 15.
- `sum / count` with two `int` values is integer division. Keep one of them a `double`.
- After sorting, only one triangle condition (`a + b > c`) is needed, and the first valid triple from the right gives the largest perimeter.
- Triangle and rectangle edge cases depend on **strict** vs **non-strict** comparisons: `a + b > c` (not `>=`) and `<=` for separated rectangles.
- Rectangles: `[left, bottom, right, top]`. Compare **opposite** boundaries, and if any "separated" condition is true, they do not overlap.
- Always add `import java.util.*;` (or the exact import) in VS Code, and spell `import` correctly.

## Revise Again

- [ ] Problem 1: Sign of the Product (overflow and the negative count)
- [ ] Problem 2: Fizz Buzz (order of the conditions)
- [ ] Problem 3: Average Salary (integer vs double division)
- [ ] Problem 4: Largest Perimeter Triangle (why one check is enough)
- [ ] Problem 5: Rectangle Overlap (opposite boundaries and `<=`)
