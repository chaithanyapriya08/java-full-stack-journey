# Day 05: Strings, Palindromes and Subarrays

**Date:** 18-12-2026
**Topics covered:** palindromes (number and string), two pointers, in-place reverse, Kadane's algorithm, vowels and consonants
**Problems solved:** 5
**Platform:** LeetCode and GeeksforGeeks

## Summary of the Day

Five problems, each written from **brute force to optimized** with a dry run for every approach. The main lessons were the **two-pointer pattern** (Reverse String, Valid Palindrome), **reversing only half** of a number to avoid overflow, and **Kadane's algorithm** ("start fresh or extend?").

---

## Problem 1: Palindrome Number (LeetCode 9)

**Difficulty:** Easy

**Goal:** a number is a palindrome if it reads the same forwards and backwards. Negative numbers are never palindromes (`-121` becomes `121-`).

### Approach 1: Brute force (convert to String)

**Idea:** turn the number into text, reverse the text, and compare.

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        String s = String.valueOf(x);
        String rev = new StringBuilder(s).reverse().toString();
        return s.equals(rev);
    }
}
```

**Dry run:**

| x | s | rev | Equal? | Result |
|---|---|-----|--------|--------|
| 121 | "121" | "121" | yes | true |
| 10 | "10" | "01" | no | false |
| -121 | - | - | `x < 0` | false |

**Complexity:** Time O(d), Space O(d), where d is the number of digits (the extra String).

### Approach 2: Better (reverse the whole number with math)

**Idea:** build the reversed number digit by digit, then compare it with the original (the same method as the Day 2 palindrome problem).

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int original = x;
        int rev = 0;
        while (x > 0) {
            int digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }
        return original == rev;
    }
}
```

**Dry run (x = 121):**

| x | digit = x % 10 | rev = rev * 10 + digit |
|---|----------------|------------------------|
| 121 | 1 | 1 |
| 12 | 2 | 12 |
| 1 | 1 | 121 |

`original == rev` (121 == 121), so **true**.

**Dry run (x = 10):**

| x | digit | rev |
|---|-------|-----|
| 10 | 0 | 0 |
| 1 | 1 | 1 |

`10 != 1`, so **false**.

**Complexity:** Time O(log x), Space O(1).

**Risk:** for numbers near 2,147,483,647, `rev` can overflow `int`. Declare it as `long rev = 0;` to be safe.

### Approach 3: Optimized (reverse only half the number)

**Idea:** reverse only the **second half** and compare it with the first half. There is no full reverse, so it cannot overflow.

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int rev = 0;
        while (x > rev) {
            rev = rev * 10 + x % 10;
            x = x / 10;
        }
        return x == rev || x == rev / 10;
    }
}
```

- `x % 10 == 0 && x != 0` rejects numbers like `10` and `120`, which end in 0 (a reversed number would start with 0).
- `x > rev` stops when we reach the middle.
- `x == rev` is for an even number of digits. `x == rev / 10` is for an odd number of digits (it drops the middle digit).

**Dry run (x = 1221, even length):**

| x | rev | Loop? |
|---|-----|-------|
| 1221 | 0 | 1221 > 0, run: rev = 1, x = 122 |
| 122 | 1 | 122 > 1, run: rev = 12, x = 12 |
| 12 | 12 | 12 > 12 is false, stop |

`x == rev` (12 == 12), so **true**.

**Dry run (x = 121, odd length):**

| x | rev | Loop? |
|---|-----|-------|
| 121 | 0 | run: rev = 1, x = 12 |
| 12 | 1 | run: rev = 12, x = 1 |
| 1 | 12 | 1 > 12 is false, stop |

`x == rev` is false, but `x == rev / 10` (1 == 1) is true, so **true**.

**Dry run (x = 10):** `x % 10 == 0 && x != 0` is true, so it returns **false** at once. For `x = 0`, the loop does not run and `x == rev` (0 == 0), so **true**.

**Complexity:** Time O(log x), Space O(1).

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (String) | O(d) | O(d) | Easiest to write |
| Better (full reverse) | O(log x) | O(1) | Possible overflow |
| Optimized (half reverse) | O(log x) | O(1) | No overflow |

**My mistake:** none, but the full reverse can overflow, so use `long` or the half-reverse.

---

## Problem 2: Reverse String (LeetCode 344)

**Difficulty:** Easy

**Goal:** reverse the `char` array in place, using `O(1)` extra memory.

### Approach 1: Brute force (extra array)

**Idea:** write the characters into a new array from the back, then copy it back.

```java
class Solution {
    public void reverseString(char[] s) {
        char[] newS = new char[s.length];
        int j = 0;
        for (int i = s.length - 1; i >= 0; i--) {
            newS[j] = s[i];
            j++;
        }
        for (int i = 0; i < s.length; i++) {
            s[i] = newS[i];
        }
    }
}
```

**Dry run (s = [h, e, l, l, o]):**

| i | s[i] | j | newS after |
|---|------|---|------------|
| 4 | o | 0 | [o, _, _, _, _] |
| 3 | l | 1 | [o, l, _, _, _] |
| 2 | l | 2 | [o, l, l, _, _] |
| 1 | e | 3 | [o, l, l, e, _] |
| 0 | h | 4 | [o, l, l, e, h] |

Then `newS` is copied back into `s`, so the answer is **[o, l, l, e, h]**.

**Complexity:** Time O(n), Space **O(n)**. This breaks the problem's `O(1)` memory rule. It passes on LeetCode, but an interviewer would not accept it.

### Approach 2: Optimized (two pointers)

**Idea:** swap the first and last characters, then move both pointers inward until they meet.

```java
class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while (left < right) {
            char temp = s[right];
            s[right] = s[left];
            s[left] = temp;
            left++;
            right--;
        }
    }
}
```

**Dry run (s = [h, e, l, l, o]):**

| left | right | Swap | Array after |
|------|-------|------|-------------|
| 0 | 4 | h and o | [o, e, l, l, h] |
| 1 | 3 | e and l | [o, l, l, e, h] |
| 2 | 2 | `left < right` false, stop | [o, l, l, e, h] |

**Dry run (s = [H, a, n, n, a, h]):**

| left | right | Swap | Array after |
|------|-------|------|-------------|
| 0 | 5 | H and h | [h, a, n, n, a, H] |
| 1 | 4 | a and a | [h, a, n, n, a, H] |
| 2 | 3 | n and n | [h, a, n, n, a, H] |
| 3 | 2 | stop | [h, a, n, n, a, H] |

The answer is **[h, a, n, n, a, H]**.

**Complexity:** Time O(n), Space **O(1)**.

| Approach | Time | Space |
|---|---|---|
| Brute (extra array) | O(n) | O(n) |
| Optimized (two pointers) | O(n) | O(1) |

**My mistake:** I used an extra array (O(n) space) and left an unused variable `int n`. The commented two-pointer code was the correct one to submit.

---

## Problem 3: Maximum Subarray (LeetCode 53)

**Difficulty:** Medium

**Goal:** find the contiguous part of the array with the largest sum, and return that sum.

I use `[1, -2, 3]` to compare the first two approaches (the answer is **3**), then the LeetCode example for the last one.

### Approach 1: Brute force (every subarray, add its elements each time), O(n^3)

**Idea:** pick a start `i` and an end `j`, add up all the numbers between them with a third loop, and keep the biggest sum.

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum = sum + nums[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}
```

**Dry run (nums = [1, -2, 3]):**

| i | j | Subarray | sum | maxSum |
|---|---|----------|-----|--------|
| 0 | 0 | [1] | 1 | 1 |
| 0 | 1 | [1, -2] | -1 | 1 |
| 0 | 2 | [1, -2, 3] | 2 | 2 |
| 1 | 1 | [-2] | -2 | 2 |
| 1 | 2 | [-2, 3] | 1 | 2 |
| 2 | 2 | [3] | 3 | **3** |

The answer is **3**.

**Complexity:** Time O(n^3), Space O(1).

### Approach 2: Better (keep a running sum), O(n^2)

**Idea:** for each start `i`, don't add everything again. Keep adding one more element to the sum from the last step.

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum = currentSum + nums[j];
                maxSum = Math.max(maxSum, currentSum);
            }
        }
        return maxSum;
    }
}
```

**Dry run (nums = [1, -2, 3]):**

| i | j | nums[j] | currentSum | maxSum |
|---|---|---------|------------|--------|
| 0 | 0 | 1 | 1 | 1 |
| 0 | 1 | -2 | -1 | 1 |
| 0 | 2 | 3 | 2 | 2 |
| 1 | 1 | -2 | -2 | 2 |
| 1 | 2 | 3 | 1 | 2 |
| 2 | 2 | 3 | 3 | **3** |

The answer is **3**.

**Complexity:** Time O(n^2), Space O(1). With `n` up to 10^5, this can get Time Limit Exceeded.

### Approach 3: Optimized (Kadane's algorithm), O(n)

**Idea:** at every number, ask one question: *"Is it better to start a new subarray here, or to extend the one I had?"* Take the larger: `currentSum = max(nums[i], currentSum + nums[i])`. If the old sum has become negative, it only hurts, so start fresh.

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}
```

**Dry run (nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]):** start with `currentSum = -2` and `maxSum = -2`.

| i | nums[i] | currentSum = max(nums[i], currentSum + nums[i]) | maxSum |
|---|---------|--------------------------------------------------|--------|
| 1 | 1 | max(1, -1) = 1 | 1 |
| 2 | -3 | max(-3, -2) = -2 | 1 |
| 3 | 4 | max(4, 2) = 4 | 4 |
| 4 | -1 | max(-1, 3) = 3 | 4 |
| 5 | 2 | max(2, 5) = 5 | 5 |
| 6 | 1 | max(1, 6) = 6 | 6 |
| 7 | -5 | max(-5, 1) = 1 | 6 |
| 8 | 4 | max(4, 5) = 5 | 6 |

The answer is **6** (the subarray `[4, -1, 2, 1]`).

**Dry run (nums = [-3, -1, -2], all negative):** start with `-3`. At `-1`: `max(-1, -4) = -1`, so `maxSum = -1`. At `-2`: `max(-2, -3) = -2`, so `maxSum` stays `-1`. The answer is **-1**. This is why you start with `nums[0]`, not `0`.

**Complexity:** Time O(n), Space O(1).

| Approach | Time | Space |
|---|---|---|
| Brute (3 loops) | O(n^3) | O(1) |
| Better (running sum) | O(n^2) | O(1) |
| Optimized (Kadane's) | O(n) | O(1) |

**My mistake:** none, but the brute-force version is too slow for large input, so submit Kadane's.

**Remember:** start with `nums[0]`, not `0`, so all-negative arrays give the right answer.

---

## Problem 4: Check Consonants and Vowels (GeeksforGeeks)

**Difficulty:** Easy

**Goal:** count vowels and consonants in a lowercase string. Return `1` if vowels are more, `-1` if consonants are more, `0` if equal.

Every character must be looked at once, so **O(n) is already the best possible time**. The two approaches only differ in how simple the code is.

### Approach 1: Brute force (count both with if-else)

```java
class Solution {
    static int checkString(String s) {
        int vowelCount = 0;
        int consonantsCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            } else {
                consonantsCount++;
            }
        }

        if (vowelCount > consonantsCount) {
            return 1;
        } else if (vowelCount < consonantsCount) {
            return -1;
        } else {
            return 0;
        }
    }
}
```

**Dry run (s = "abab"):**

| i | ch | Vowel? | vowelCount | consonantsCount |
|---|----|--------|------------|-----------------|
| 0 | a | yes | 1 | 0 |
| 1 | b | no | 1 | 1 |
| 2 | a | yes | 2 | 1 |
| 3 | b | no | 2 | 2 |

`2 == 2`, so it returns **0**.

**Dry run (s = "aaaaaa"):** every letter is a vowel, so `vowelCount = 6` and `consonantsCount = 0`. It returns **1**.

**Complexity:** Time O(n), Space O(1).

### Approach 2: Optimized (one counter and a vowel string)

**Idea:** count only the vowels, then `consonants = length - vowels`. The check `"aeiou".indexOf(ch) != -1` means "this letter is in the vowel list", so you do not need five `||` conditions.

```java
class Solution {
    static int checkString(String s) {
        int vowels = 0;

        for (int i = 0; i < s.length(); i++) {
            if ("aeiou".indexOf(s.charAt(i)) != -1) {
                vowels++;
            }
        }

        int consonants = s.length() - vowels;

        if (vowels > consonants) {
            return 1;
        } else if (vowels < consonants) {
            return -1;
        } else {
            return 0;
        }
    }
}
```

**Dry run (s = "abab"):**

| i | ch | `"aeiou".indexOf(ch)` | In vowel list? | vowels |
|---|----|-----------------------|----------------|--------|
| 0 | a | 0 | yes | 1 |
| 1 | b | -1 | no | 1 |
| 2 | a | 0 | yes | 2 |
| 3 | b | -1 | no | 2 |

`consonants = 4 - 2 = 2`, and `2 == 2`, so it returns **0**.

**Dry run (s = "aaaaaa"):** `vowels = 6`, `consonants = 6 - 6 = 0`, so it returns **1**.

**Complexity:** Time O(n), Space O(1).

**Note:** the `else` (or `length - vowels`) is safe only because the constraint says the string has **only lowercase letters**. With digits or capitals, they would be counted as consonants.

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (two counters, five `||`) | O(n) | O(1) | Clear but long |
| Optimized (one counter, `indexOf`) | O(n) | O(1) | Shorter code |

**My mistake:** none.

---

## Problem 5: Valid Palindrome (LeetCode 125)

**Difficulty:** Easy

**Goal:** ignore capital letters and every character that is not a letter or digit. Then check whether the cleaned text reads the same forwards and backwards.

I use `"Ab, a"` (it becomes `aba`, so **true**) and `"race a car"` (it becomes `raceacar`, so **false**).

### Approach 1: Brute force (clean, reverse, compare)

**Idea:** build a clean lowercase string, reverse a copy of it, and compare the two.

```java
class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder clean = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                clean.append(Character.toLowerCase(ch));
            }
        }

        String original = clean.toString();
        String reversed = clean.reverse().toString();
        return original.equals(reversed);
    }
}
```

**Dry run (s = "Ab, a"):**

| i | ch | Letter or digit? | clean after |
|---|----|------------------|-------------|
| 0 | A | yes | "a" |
| 1 | b | yes | "ab" |
| 2 | , | no, skip | "ab" |
| 3 | (space) | no, skip | "ab" |
| 4 | a | yes | "aba" |

`original = "aba"`, `reversed = "aba"`, so they are equal and it returns **true**.

**Dry run (s = "race a car"):** the clean string is `"raceacar"` and the reversed string is `"racaecar"`. They are different, so it returns **false**.

**Complexity:** Time O(n), Space O(n) (the new string and its reversed copy).

### Approach 2: Better (my code: clean with regex, then two pointers)

**Idea:** make the string lowercase, remove everything that is not `a-z` or `0-9`, then compare the first and last characters and move inward.

```java
class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");
        int l = 0;
        int r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
```

- `toLowerCase()` must come **before** `replaceAll`, because the regex keeps only lowercase `a-z`. Capital letters would be deleted otherwise.
- `[^a-z0-9]` means "anything that is not a lowercase letter or digit".

**Dry run (s = "Ab, a"):** after `toLowerCase`, `s = "ab, a"`. After `replaceAll`, `s = "aba"`.

| l | r | s[l] | s[r] | Equal? |
|---|---|------|------|--------|
| 0 | 2 | a | a | yes, move inward |
| 1 | 1 | - | - | `l < r` false, stop |

It returns **true**.

**Dry run (s = "race a car"):** the cleaned string is `"raceacar"` (indexes 0 to 7).

| l | r | s[l] | s[r] | Equal? |
|---|---|------|------|--------|
| 0 | 7 | r | r | yes |
| 1 | 6 | a | a | yes |
| 2 | 5 | c | c | yes |
| 3 | 4 | e | a | **no, return false** |

**Complexity:** Time O(n), Space O(n) (the cleaned string). This is shorter than Approach 1 and has no second string, but regex is a little slow.

### Approach 3: Optimized (two pointers on the original string, no cleaning)

**Idea:** don't build a new string. Put one pointer at each end, **skip** any character that is not a letter or digit, and compare the rest in lowercase.

```java
class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) {
                r--;
            }
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
```

- The two inner `while` loops skip spaces, commas and other symbols.
- `l < r` inside the inner loops stops the pointers from crossing each other.

**Dry run (s = "Ab, a"):** the indexes are `0 = A`, `1 = b`, `2 = ,`, `3 = space`, `4 = a`.

| Step | l | r | What happens |
|------|---|---|--------------|
| 1 | 0 | 4 | Both are letters. `a == a`, so move: l = 1, r = 3 |
| 2 | 1 | 3 | `s[1] = b` is fine. `s[3]` is a space, so r goes to 2, then `,` so r goes to 1 |
| 3 | 1 | 1 | The inner loops stop (`l < r` is false). It compares `b` with `b`, which is equal. Then l = 2, r = 0 |
| End | 2 | 0 | `l < r` is false, stop |

It returns **true**.

**Dry run (s = "race a car"):** the indexes are `r0 a1 c2 e3 (space)4 a5 (space)6 c7 a8 r9`.

| l | r | s[l] | s[r] | Equal? |
|---|---|------|------|--------|
| 0 | 9 | r | r | yes |
| 1 | 8 | a | a | yes |
| 2 | 7 | c | c | yes |
| 3 | 6 | e | (space), so r goes to 5 and `s[5]` is a | **no, return false** |

**Dry run (s = " "):** `l = 0`, `r = 0`, so `l < r` is false and the loop never runs. It returns **true**, which matches Example 3.

**Complexity:** Time O(n), Space **O(1)**.

### Comparison

| Approach | Time | Space | Note |
|---|---|---|---|
| Brute (clean, reverse, compare) | O(n) | O(n) | Easiest to understand |
| Better (regex clean, two pointers) | O(n) | O(n) | Short code |
| Optimized (skip in place) | O(n) | O(1) | Best for interviews |

### Edge cases

| Input | Result | Why |
|---|---|---|
| `" "` | true | Empty after cleaning |
| `"0P"` | false | Digits count, so `"0p"` is not a palindrome |
| `".,"` | true | Everything is removed, so it is empty |
| `"a"` | true | One character |

**My mistake:** none.

**Remember:** convert to lowercase before the regex, because capital letters are not in `[^a-z0-9]`, and digits count as valid characters.

---

## Key Learnings of the Day

- **Two pointers** (one at each end, moving inward) solve Reverse String and Valid Palindrome in O(1) extra space.
- Reversing a number fully can overflow `int`. Reverse only **half** of it, or use `long`.
- The problem's memory rule matters: Reverse String asks for `O(1)` extra memory, so an extra array is not acceptable in an interview.
- **Kadane's algorithm:** at each number, either start fresh or extend: `currentSum = max(nums[i], currentSum + nums[i])`. Start with `nums[0]`, not `0`.
- A brute force with 3 loops is O(n^3), a running sum makes it O(n^2), and Kadane's makes it O(n).
- For strings: `toLowerCase()` before the regex, and remember digits count as valid characters.
- `"aeiou".indexOf(ch) != -1` is a short way to check for a vowel.
- Always write approaches in order: brute force, then better, then optimized, with a dry run for each.

## Revise Again

- [ ] Problem 1: Palindrome Number (half-reverse, odd and even length)
- [ ] Problem 2: Reverse String (two pointers, without looking)
- [ ] Problem 3: Maximum Subarray (Kadane's, all-negative case)
- [ ] Problem 4: Check Consonants and Vowels
- [ ] Problem 5: Valid Palindrome (skip non-alphanumeric in place)
