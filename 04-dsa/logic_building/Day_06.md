# Day 06: Strings (Anagram and Unique Character)

**Date:** 19-12-2026
**Topics covered:** strings, sorting, counting characters
**Problems solved:** 2
**Platform:** LeetCode

## Summary of the Day

Two string problems. Both start with a brute-force idea and can be made faster by **sorting** or by **counting letters**. The mistakes were about **missing checks** (different string lengths), **wrong operators** (`||` instead of `&&`) and **returning in the wrong place**.

**How these notes are written:** each problem has the brute force approach (code and dry run), then the approach I coded myself (code and dry run). Other methods are only mentioned, with no code, until I write them myself.

---

## Problem 1: Valid Anagram (LeetCode 242)

**Difficulty:** Easy

**Goal:** `t` is an anagram of `s` if it uses exactly the same letters, the same number of times, in any order.

**Examples:** `s = "anagram"`, `t = "nagaram"` gives `true`. `s = "rat"`, `t = "car"` gives `false`.

### Approach 1: Brute force (cross out each letter)

**Idea:** for every letter in `s`, find it in `t` and remove it. If a letter is missing, return `false`. If everything is removed, it is an anagram.

```java
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        StringBuilder temp = new StringBuilder(t);
        for (int i = 0; i < s.length(); i++) {
            int index = temp.indexOf(String.valueOf(s.charAt(i)));
            if (index == -1) {
                return false;
            }
            temp.deleteCharAt(index);
        }
        return temp.length() == 0;
    }
}
```

**Dry run (s = "rat", t = "car"):** `temp` starts as `"car"`.

| i | s[i] | Found in temp at | temp after |
|---|------|------------------|------------|
| 0 | r | 1 | "ca" |
| 1 | a | 1 | "c" |
| 2 | t | -1 (not found) | **return false** |

**Dry run (s = "anagram", t = "nagaram"):** `temp` starts as `"nagaram"`.

| i | s[i] | Found at | temp after |
|---|------|----------|------------|
| 0 | a | 1 | "ngaram" |
| 1 | n | 0 | "garam" |
| 2 | a | 1 | "gram" |
| 3 | g | 0 | "ram" |
| 4 | r | 0 | "am" |
| 5 | a | 0 | "m" |
| 6 | m | 0 | "" |

`temp` is empty, so it returns **true**.

**Complexity:** Time O(n^2), because each `indexOf` and `deleteCharAt` scans the string. Space O(n) for `temp`.

### Approach 2: Sort both strings (my solution)

**Idea:** anagrams have the same letters, so after sorting both strings they look identical.

```java
import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] ch = s.toCharArray();
        char[] chars = t.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(chars);
        return Arrays.equals(ch, chars);
    }
}
```

`return Arrays.equals(ch, chars);` is shorter than `if (...) { return true; } return false;`. The code needs `import java.util.*;` in VS Code, because LeetCode adds it automatically.

**Dry run (s = "rat", t = "car"):**

| Step | ch | chars |
|------|----|-------|
| Start | [r, a, t] | [c, a, r] |
| After sort | [a, r, t] | [a, c, r] |

`[a, r, t]` is not equal to `[a, c, r]`, so it returns **false**.

**Dry run (s = "anagram", t = "nagaram"):**

| Step | ch | chars |
|------|----|-------|
| Start | [a, n, a, g, r, a, m] | [n, a, g, a, r, a, m] |
| After sort | [a, a, a, g, m, n, r] | [a, a, a, g, m, n, r] |

Both are equal, so it returns **true**.

**Complexity:** Time O(n log n) for the sorting, Space O(n) for the two char arrays.

### Other ways to solve it (no code yet)

- **Count the letters with an array of 26:** add 1 for each letter of `s` and subtract 1 for each letter of `t`. If every counter ends at 0, it is an anagram. Time O(n), Space O(1).
- **HashMap counting:** the same idea with a `HashMap<Character, Integer>`, which also works for any characters, not just `a-z`. Time O(n).

### Comparison

| Approach | Time | Space |
|---|---|---|
| Brute (cross out letters) | O(n^2) | O(n) |
| Sort both | O(n log n) | O(n) |
| Count with array of 26 (not coded yet) | O(n) | O(1) |

### My mistakes

| My mistake | Correction |
|---|---|
| Did not check whether the lengths are equal | Check `s.length() != t.length()` first |
| Used a separate `j` variable in the manual loop | Use `i` for both arrays |
| Wrote a manual comparison loop | Use `Arrays.equals(ch, chars)` |
| Did not consider strings of different length | Always handle a length mismatch |

**Why the length check matters in a manual loop:** it loops only over the first array's length. For `s = "ab"` and `t = "abc"`, the first two characters match, so it would wrongly return `true`. `Arrays.equals` returns `false` for different lengths, but the early `return false` is still a good habit, because it skips the sorting.

**Edge cases:**

| Input | Result |
|---|---|
| `"a"`, `"a"` | true |
| `"ab"`, `"abc"` | false (different lengths) |
| `"aab"`, `"abb"` | false (same letters, different counts) |

---

## Problem 2: First Unique Character in a String (LeetCode 387)

**Difficulty:** Easy

**Goal:** find the first character that appears **only once** in `s`, and return its index. Return `-1` if there is none.

**Examples:** `"leetcode"` gives `0`. `"loveleetcode"` gives `2`. `"aabb"` gives `-1`.

### Approach 1: Brute force (compare each letter with all others), my solution

**Idea:** for each position `i`, look through the whole string for the same letter at a different position `j`. If no other copy exists, `i` is the answer.

```java
class Solution {
    public int firstUniqChar(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean found = false;
            for (int j = 0; j < s.length(); j++) {
                char chars = s.charAt(j);
                if (ch == chars && i != j) {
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

**Dry run (s = "loveleetcode"):** the indexes are `l0 o1 v2 e3 l4 e5 e6 t7 c8 o9 d10 e11`.

| i | ch | Another copy found at j | found | Action |
|---|----|-------------------------|-------|--------|
| 0 | l | 4 | true | skip |
| 1 | o | 9 | true | skip |
| 2 | v | none | false | **return 2** |

**Dry run (s = "aabb"):**

| i | ch | Another copy found at j | found |
|---|----|-------------------------|-------|
| 0 | a | 1 | true |
| 1 | a | 0 | true |
| 2 | b | 3 | true |
| 3 | b | 2 | true |

The loop ends without returning, so the answer is **-1**.

**Complexity:** Time O(n^2), Space O(1). In the worst case, this is about 10^10 steps for `n = 10^5`, so it can get Time Limit Exceeded.

**Short variant:** `s.indexOf(ch) == s.lastIndexOf(ch)` means the letter appears only once. It is shorter, but still O(n^2).

### Other ways to solve it (no code yet)

- **Count with a HashMap:** pass 1 counts every letter, pass 2 returns the first index whose count is 1. Time O(n), Space O(1).
- **Count with an array of 26:** the same two passes, using `int[26]` and `s.charAt(i) - 'a'` as the index. Fastest, but only for lowercase letters. Time O(n), Space O(1).

### Comparison

| Approach | Time | Space |
|---|---|---|
| Brute (compare all pairs) | O(n^2) | O(1) |
| HashMap count (not coded yet) | O(n) | O(1) |
| Array of 26 count (not coded yet) | O(n) | O(1) |

### My mistakes

| My mistake | Correction |
|---|---|
| Used `\|\|` instead of `&&` | Use `ch == chars && i != j` |
| Used `continue` without properly identifying repeated characters | Use a boolean variable (`found`) to track repetition |
| Placed `return i` in the wrong place | Return only **after** the inner loop finishes (inside the outer loop, outside the inner loop) |
| Did not check whether the character appeared elsewhere | Compare each character with all other indices |
| Did not use `break` after finding a duplicate | Use `break` to stop unnecessary comparisons |

**Why `||` is wrong:** `ch == chars || i != j` is true for **every** `j` that is not `i`, so every letter looks repeated and the method returns `-1` every time. You need **both** conditions: same letter **and** a different position.

**Edge cases:**

| Input | Result |
|---|---|
| `"a"` | 0 (one character, unique) |
| `"aa"` | -1 |
| `"aabb"` | -1 |
| `"abab"` | -1 |

---

## Key Learnings of the Day

- **Anagram:** same letters, same counts, any order. Check the lengths first.
- Sorting both strings and comparing is a short solution (O(n log n)). `Arrays.equals(a, b)` replaces a manual loop.
- When comparing two items, use `&&` if **both** conditions must be true (same letter **and** a different position). `||` makes the condition true almost always.
- Return only after the inner loop has finished checking everything, and use `break` to stop early.
- Counting letters (an array of 26 or a HashMap) turns many O(n^2) string problems into O(n).
- A fixed-size count array works only for lowercase letters. For other characters, use a HashMap.

## Revise Again

- [ ] Problem 1: Valid Anagram (length check, sorting, then try the 26-counter method)
- [ ] Problem 2: First Unique Character (`&&` and the `found` flag, then try counting)
