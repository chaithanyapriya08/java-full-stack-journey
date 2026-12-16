# Day 04: Arrays (Two Pointers, Math and Rotation)

**Date:** 17-12-2026
**Topics covered:** two pointers, in-place array changes, sum formula, XOR, array rotation
**Problems solved:** 4
**Platform:** LeetCode

## Summary of the Day

Four LeetCode array problems, each solved in more than one way. The main lessons were the **two-pointer pattern** (Move Zeroes, Remove Duplicates), **comparing positions instead of values** (`i != j`), **Time Limit Exceeded** from rotating one step at a time, and the rule **Store, then shift, then place**.

---

## Problem 1: Move Zeroes (LeetCode 283)

**Difficulty:** Easy

**Problem:** Move all `0`s to the end in place, keeping the order of the non-zero elements.

**Example:** `[0, 1, 0, 3, 12]` becomes `[1, 3, 12, 0, 0]`

**Approach (two pointers):**

1. `i` scans every element.
2. `j` points to the next spot where a non-zero number should go.
3. When `nums[i]` is not 0, swap it with `nums[j]`, then do `j++`.

**Correct code:**

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = 0;
        while (i < nums.length) {
            if (nums[i] != 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }
            i++;
        }
    }
}
```

**Dry run (nums = [0, 1, 0, 3, 12]):**

| i | nums[i] | Action | Array after | j |
|---|---------|--------|-------------|---|
| 0 | 0 | skip | [0, 1, 0, 3, 12] | 0 |
| 1 | 1 | swap nums[0] and nums[1] | [1, 0, 0, 3, 12] | 1 |
| 2 | 0 | skip | [1, 0, 0, 3, 12] | 1 |
| 3 | 3 | swap nums[1] and nums[3] | [1, 3, 0, 0, 12] | 2 |
| 4 | 12 | swap nums[2] and nums[4] | [1, 3, 12, 0, 0] | 3 |

**Complexity:** Time O(n), Space O(1)

**My mistake:** I tried to skip useless swaps like this:

```java
if (nums[i] != 0) {
    if (nums[i] != nums[j]) {      // wrong: compares values
        int temp = nums[j];
        nums[j] = nums[i];
        nums[i] = temp;
        j++;                        // wrong: j++ is inside the check
    }
}
i++;
```

I compared the **values** (`nums[i] != nums[j]`) instead of the **positions** (`i != j`), and I put `j++` inside that check. When two values are equal, `j` does not move and falls behind.

| Input | My output | Expected |
|---|---|---|
| `[1, 0, 1]` | `[1, 0, 1]` | `[1, 1, 0]` |
| `[1, 2, 0, 3]` | `[2, 3, 0, 1]` | `[1, 2, 3, 0]` |

**Fixed version (skips the useless swap correctly):**

```java
for (int i = 0; i < nums.length; i++) {
    if (nums[i] != 0) {
        if (i != j) {
            int temp = nums[j];
            nums[j] = nums[i];
            nums[i] = temp;
        }
        j++;                        // runs for every non-zero number
    }
}
```

(Declare `int j = 0;` before the loop.)

**Another version (copy forward, then fill zeros):**

```java
int j = 0;
for (int i = 0; i < nums.length; i++) {
    if (nums[i] != 0) {
        nums[j++] = nums[i];
    }
}
while (j < nums.length) {
    nums[j++] = 0;
}
```

**Remember:**

- `j` counts how many non-zero numbers are already placed at the front, so it moves for **every** non-zero number.
- To skip a useless swap, compare the **indices** (`i != j`), not the values.
- Test with **duplicate values** like `[1, 0, 1]`.

**Edge cases:** `[0]` stays `[0]`. `[1, 2, 3]` (no zeros) stays the same. `[0, 0, 0]` stays the same.

---

## Problem 2: Remove Duplicates from Sorted Array (LeetCode 26)

**Difficulty:** Easy

**Problem:** The array is sorted. Modify it in place so the first `k` elements are the distinct values, and return `k`.

**Example:** `[0, 0, 1, 1, 1, 2, 2, 3, 3, 4]` gives `k = 5` with the first 5 elements `[0, 1, 2, 3, 4]`.

### Approach 1: two pointers (best)

**Idea:** the array is sorted, so duplicates sit next to each other. `i` scans the array, and `k` is where the next unique number goes. The first element is always unique, so both start at 1.

```java
class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
```

**Dry run ([0, 0, 1, 1, 1, 2, 2, 3, 3, 4]):**

| i | nums[i] | nums[i-1] | Different? | Action | k |
|---|---------|-----------|------------|--------|---|
| 1 | 0 | 0 | no | skip | 1 |
| 2 | 1 | 0 | yes | nums[1] = 1 | 2 |
| 3 | 1 | 1 | no | skip | 2 |
| 4 | 1 | 1 | no | skip | 2 |
| 5 | 2 | 1 | yes | nums[2] = 2 | 3 |
| 6 | 2 | 2 | no | skip | 3 |
| 7 | 3 | 2 | yes | nums[3] = 3 | 4 |
| 8 | 3 | 3 | no | skip | 4 |
| 9 | 4 | 3 | yes | nums[4] = 4 | 5 |

The first 5 elements are `[0, 1, 2, 3, 4]`, and it returns `k = 5`.

**Complexity:** Time O(n), Space O(1)

### Approach 2: LinkedHashSet

```java
import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int k = 0;
        for (int num : set) {
            nums[k] = num;
            k++;
        }
        return k;
    }
}
```

**Dry run ([1, 1, 2, 2, 3]):** the set becomes `[1]`, `[1]` (duplicate), `[1, 2]`, `[1, 2]` (duplicate), `[1, 2, 3]`. Copying back gives `[1, 2, 3, 2, 3]` with `k = 3`.

**Complexity:** Time O(n) average, Space **O(n)** for the set, so it is not truly in place. It also ignores the fact that the array is sorted. A plain `HashSet` would lose the order, so `LinkedHashSet` is needed.

### Approach 3: nested loops (brute force)

```java
class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                for (int j = i + 1; j < n - 1; j++) {
                    nums[j] = nums[j + 1];
                }
                n--;
                i--;
            }
        }
        return n;
    }
}
```

**Dry run ([1, 1, 2, 2, 3]):**

1. `i = 0`: `1 == 1`, so shift left. The array is `[1, 2, 2, 3, 3]` and `n = 4`. `i--` makes `i = -1`, and the loop adds 1 to get back to `0`.
2. `i = 0`: `1 != 2`, so move on.
3. `i = 1`: `2 == 2`, so shift left. The array is `[1, 2, 3, 3, 3]` and `n = 3`. `i--` and the loop bring `i` back to `1`.
4. `i = 1`: `2 != 3`, and the loop ends.

The answer is `n = 3` with the first 3 elements `[1, 2, 3]`.

**Correction to my notes:** after the first shift `n = 4`, so the inner loop condition `j < n - 1` is `j < 3`. The shift stops earlier than I wrote, but the array result is the same.

**Why `i--`:** after a shift, a new element sits at position `i + 1`, so the same position must be checked again.

**Complexity:** Time **O(n^2)** in the worst case (such as `[1, 1, 1, 1, ...]`), Space O(1)

### Comparison

| | Approach 1 | Approach 2 | Approach 3 |
|---|---|---|---|
| Technique | Two pointers | LinkedHashSet | Nested loops |
| Time | O(n) | O(n) average | O(n^2) |
| Extra space | O(1) | O(n) | O(1) |
| Uses sorted order | Yes | No | Yes |
| Recommended | Yes | No | No |

**Edge cases:** `[2]` gives `k = 1`. `[2, 2, 2]` gives `k = 1`. `[1, 2, 3]` stays unchanged with `k = 3`.

**My mistake:** None reported.

**Remember:** `i` checks every element, and `k` moves only when a new unique element is found.

---

## Problem 3: Missing Number (LeetCode 268)

**Difficulty:** Easy

**Problem:** `nums` has `n` distinct numbers from the range `[0, n]`. Return the one number that is missing.

**Example:** `[3, 0, 1]` gives `2`. `[0, 1]` gives `2`. `[9, 6, 4, 2, 3, 5, 7, 0, 1]` gives `8`.

### Approach 1: brute force

For each `i` from `0` to `n`, search the array for `i`. The first `i` that is not found is the answer.

```java
class Solution {
    public int missingNumber(int[] nums) {
        for (int i = 0; i <= nums.length; i++) {
            boolean found = false;

            for (int j = 0; j < nums.length; j++) {
                if (nums[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return i;
            }
        }
        return -1;
    }
}
```

**Dry run ([3, 0, 1]):** `0` found, `1` found, `2` not found, so the answer is `2`. The `return -1` never runs.

**Complexity:** Time O(n^2), Space O(1)

### Approach 2: sorting

```java
Arrays.sort(nums);
for (int i = 0; i < nums.length; i++) {
    if (nums[i] != i) {
        return i;
    }
}
return nums.length;
```

**Dry run ([3, 0, 1], sorted to [0, 1, 3]):** index 0 holds 0 (match), index 1 holds 1 (match), index 2 holds 3 (**no match**), so the answer is `2`. If every index matches (like `[0, 1]`), the missing number is `nums.length`.

**Variation (check from the end):** start with `n = nums.length` and walk back from the last index. While `nums[i] == n`, do `n--`. Stop at the first mismatch and return `n`. For `[0, 1, 3]`: `3 == 3` makes `n = 2`, then `1 != 2`, so it returns `2`.

**Complexity:** Time O(n log n), Space O(1). It needs `import java.util.*;` in VS Code.

### Approach 3: sum formula (my submitted code)

The sum of `0` to `n` is `n(n+1)/2`. Subtract the actual sum, and what is left is the missing number.

```java
class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < nums.length; i++) {
            actualSum += nums[i];
        }
        return expectedSum - actualSum;
    }
}
```

**Dry run ([3, 0, 1]):** `n = 3`, so expected sum = `3 x 4 / 2 = 6`. Actual sum = `3 + 0 + 1 = 4`. Missing = `6 - 4 = 2`.

**Dry run ([9, 6, 4, 2, 3, 5, 7, 0, 1]):** `n = 9`, expected = `45`, actual = `37`, missing = `8`.

**Complexity:** Time O(n), Space O(1)

**Watch out:** `n * (n + 1)` can overflow `int` for large `n`. It is safe here because `n <= 10^4`.

### Approach 4: XOR

`a ^ a = 0` and `a ^ 0 = a`. XOR all numbers from `0` to `n` together with all array elements. Numbers that appear twice cancel out, and only the missing number remains.

```java
class Solution {
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ i ^ nums[i];
        }
        return xor;
    }
}
```

**Dry run ([3, 0, 1]):** `xor` starts at `3`. Then `3 ^ 0 ^ 3 = 0`, then `0 ^ 1 ^ 0 = 1`, then `1 ^ 2 ^ 1 = 2`. The answer is `2`.

**Complexity:** Time O(n), Space O(1), and XOR cannot overflow.

### Comparison

| Approach | Time | Space | Notes |
|---|---|---|---|
| Brute force | O(n^2) | O(1) | Too slow for large input |
| Sorting | O(n log n) | O(1) | Changes the array |
| Sum formula | O(n) | O(1) | Easiest optimal solution |
| XOR | O(n) | O(1) | Optimal, no overflow, common in interviews |

LeetCode's follow-up asks for O(1) space and O(n) time, which the sum formula and XOR both meet.

**Edge cases:** `[0]` gives `1`. `[1]` gives `0`. `[0, 1]` gives `2`.

**My mistake:** None reported.

---

## Problem 4: Rotate Array (LeetCode 189)

**Difficulty:** Medium

**Problem:** Rotate the array to the right by `k` steps.

**Example:** `[1, 2, 3, 4, 5, 6, 7]` with `k = 3` becomes `[5, 6, 7, 1, 2, 3, 4]`.

**Why `k = k % n`:** rotating by `n` steps returns the same array, so only `k % n` steps matter.

### Approach 1: extra array (my submitted code)

**Idea:** the element at index `i` moves to `(i + k) % n`. The `% n` wraps around to the start.

```java
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        if (n == 0) {
            return;
        }
        k = k % n;

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int newIndex = (i + k) % n;
            arr[newIndex] = nums[i];
        }

        for (int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }
    }
}
```

**Dry run ([1, 2, 3, 4, 5, 6, 7], k = 3):**

| i | nums[i] | newIndex = (i + 3) % 7 | arr after |
|---|---------|------------------------|-----------|
| 0 | 1 | 3 | [_, _, _, 1, _, _, _] |
| 1 | 2 | 4 | [_, _, _, 1, 2, _, _] |
| 2 | 3 | 5 | [_, _, _, 1, 2, 3, _] |
| 3 | 4 | 6 | [_, _, _, 1, 2, 3, 4] |
| 4 | 5 | 0 | [5, _, _, 1, 2, 3, 4] |
| 5 | 6 | 1 | [5, 6, _, 1, 2, 3, 4] |
| 6 | 7 | 2 | [5, 6, 7, 1, 2, 3, 4] |

**Complexity:** Time O(n), Space O(n)

### Approach 2: rotate one step, `k` times (brute force)

**Idea:** save the last element, shift everything one place right, then put the saved element at the front. Repeat `k` times.

```java
int n = nums.length;
if (n == 0) {
    return;
}
k = k % n;
for (int i = 0; i < k; i++) {
    int dig = nums[n - 1];              // 1. store the last element once
    for (int j = n - 1; j > 0; j--) {   // 2. shift everything right by one
        nums[j] = nums[j - 1];
    }
    nums[0] = dig;                      // 3. place it at the front, after the loop
}
```

**Dry run ([1, 2, 3, 4, 5, 6, 7], k = 3):**

| Step | dig | Array after |
|------|-----|-------------|
| 1 | 7 | [7, 1, 2, 3, 4, 5, 6] |
| 2 | 6 | [6, 7, 1, 2, 3, 4, 5] |
| 3 | 5 | [5, 6, 7, 1, 2, 3, 4] |

**Complexity:** Time **O(n x k)**, Space O(1). With `n` and `k` near 10^5, that is about 10^10 steps, which gives Time Limit Exceeded.

**My mistakes in this brute-force version** (example: `nums = [1, 2, 3]`, `k = 1`, expected `[3, 1, 2]`):

| My mistake | Correction | Why |
|---|---|---|
| `i <= k` | `i < k` | `<=` does `k + 1` rotations: `[1, 2, 3]` becomes `[3, 1, 2]`, then `[2, 3, 1]` |
| `j >= 0` | `j > 0` | At `j = 0`, `nums[j - 1]` is `nums[-1]`, which throws `ArrayIndexOutOfBoundsException` |
| `nums[0] = dig` inside the inner loop | Place it **after** the inner loop | Otherwise the first element is overwritten again and again, giving `[3, 3, 2]` |
| Not saving the last element first | Store `nums[n - 1]` once before shifting | The shift overwrites the last element, so its value would be lost |

**Key learning:** **Store, then shift, then place.**

### Approach 3: reverse three times (best, O(1) space)

**Idea:**

1. Reverse the whole array.
2. Reverse the first `k` elements.
3. Reverse the remaining `n - k` elements.

```java
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}
```

**Dry run ([1, 2, 3, 4, 5, 6, 7], k = 3):**

| Step | Array |
|------|-------|
| Start | [1, 2, 3, 4, 5, 6, 7] |
| Reverse all | [7, 6, 5, 4, 3, 2, 1] |
| Reverse first 3 | [5, 6, 7, 4, 3, 2, 1] |
| Reverse the other 4 | [5, 6, 7, 1, 2, 3, 4] |

This reuses the two-pointer swap from the Reverse Array problem (Day 3).

**Complexity:** Time O(n), Space O(1)

### Comparison

| Approach | Time | Space | Result on LeetCode |
|---|---|---|---|
| Rotate one step, `k` times | O(n x k) | O(1) | Time Limit Exceeded for large input |
| Extra array | O(n) | O(n) | Accepted |
| Reverse three times | O(n) | O(1) | Accepted, best for interviews |

### Edge cases

| Situation | What I learned |
|---|---|
| Empty array | Check `n == 0` **before** `k % n`, or it divides by zero. LeetCode guarantees `n >= 1`, but it is a good habit. |
| `k` greater than `n` | Use `k = k % n` |
| `k = 0` or a multiple of `n` | The array stays unchanged |
| Single-element array | No rotation is needed |
| Index 0 | Never access `nums[-1]` |

**Remember:** rotate right by `k` means the element at `i` goes to `(i + k) % n`, and always use `k % n` first.

---

## Key Learnings of the Day

- **Two pointers** solve many in-place array problems: one pointer scans (`i`), the other marks where the next valid element goes (`j` or `k`).
- To skip a useless swap, compare the **indices** (`i != j`), not the values. Move the write pointer for **every** valid element.
- A sorted array puts duplicates next to each other, so compare `nums[i]` with `nums[i - 1]`.
- A `Set` removes duplicates but uses O(n) extra space, so it is not in place.
- Missing number: the sum formula and XOR are both O(n) time and O(1) space. The sum formula can overflow for very large `n`.
- Rotation: always use `k % n`. Looping one step at a time is O(n x k) and gets Time Limit Exceeded. Use an extra array or three reversals.
- For loop mistakes: `i < k` (not `<=`), `j > 0` when using `nums[j - 1]`, and **Store, then shift, then place**.
- Test with duplicate values and edge cases such as `[0]`, `[1]` and `k = 0`.

## Revise Again

- [ ] Problem 1: Move Zeroes (compare indices, `j++` for every non-zero)
- [ ] Problem 2: Remove Duplicates (two pointers, no set)
- [ ] Problem 3: Missing Number (XOR and the sum formula)
- [ ] Problem 4: Rotate Array (three reversals, without looking)
