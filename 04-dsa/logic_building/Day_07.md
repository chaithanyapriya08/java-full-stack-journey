# Day 07: Strings (Longest Common Prefix)

**Date:** 22-12-2026
**Topics covered:** strings, prefix, nested loops
**Problems solved:** 1
**Platform:** LeetCode

## Summary of the Day

One string problem: finding the longest starting part shared by every string. The main lessons were **array length vs String length** (`strs.length` vs `strs[i].length()`), using the **shortest length** to avoid going out of bounds, and **appending only after every string matches**.

**How these notes are written:** the brute force approach (code and dry run), then the approach I coded myself (code and dry run). Other methods are only mentioned, with no code, until I write them myself.

---

## Problem 1: Longest Common Prefix (LeetCode 14)

**Difficulty:** Easy

**Goal:** find the longest starting part that **every** string shares. Return `""` if there is none.

**Examples:** `["flower", "flow", "flight"]` gives `"fl"`. `["dog", "racecar", "car"]` gives `""`.

### Approach 1: Brute force (shorten the prefix until each string starts with it)

**Idea:** start with the whole first string as the prefix. For each next string, cut one letter off the end of the prefix until the string starts with it.

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }
}
```

**Dry run (strs = ["flower", "flow", "flight"]):** `prefix` starts as `"flower"`.

| i | strs[i] | Starts with prefix? | prefix after |
|---|---------|---------------------|--------------|
| 1 | flow | "flower"? no | "flowe" |
| 1 | flow | "flowe"? no | "flow" |
| 1 | flow | "flow"? yes | "flow" |
| 2 | flight | "flow"? no | "flo" |
| 2 | flight | "flo"? no | "fl" |
| 2 | flight | "fl"? yes | "fl" |

The answer is **"fl"**.

**Dry run (strs = ["dog", "racecar", "car"]):** `prefix` starts as `"dog"`.

| i | strs[i] | Starts with prefix? | prefix after |
|---|---------|---------------------|--------------|
| 1 | racecar | "dog"? no | "do" |
| 1 | racecar | "do"? no | "d" |
| 1 | racecar | "d"? no | "", so **return ""** |

**Complexity:** Time O(S), where S is the total number of characters in all strings. Space O(1) apart from the substrings.

### Approach 2: Vertical scan, column by column (my solution)

**Idea:** find the shortest length, because the prefix cannot be longer than that. Then, for each position `i`, compare the first string's letter with the same position in every other string. If all match, add the letter. At the first mismatch, stop.

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        int min = strs[0].length();

        for (int i = 1; i < strs.length; i++) {
            if (strs[i].length() < min) {
                min = strs[i].length();
            }
        }
        String rs = "";
        for (int i = 0; i < min; i++) {
            boolean match = true;
            for (int j = 1; j < strs.length; j++) {
                if (strs[0].charAt(i) != strs[j].charAt(i)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                rs = rs + strs[0].charAt(i);
            } else {
                break;
            }
        }
        return rs;
    }
}
```

**Dry run (strs = ["flower", "flow", "flight"]):** the shortest length `min` is 4 (`"flow"`).

| i | strs[0].charAt(i) | Compared with the others | match | rs |
|---|-------------------|--------------------------|-------|----|
| 0 | f | flow: f, flight: f | true | "f" |
| 1 | l | flow: l, flight: l | true | "fl" |
| 2 | o | flow: o, flight: **i** | false, **break** | "fl" |

The answer is **"fl"**.

**Dry run (strs = ["dog", "racecar", "car"]):** `min` is 3.

| i | strs[0].charAt(i) | Compared with the others | match | rs |
|---|-------------------|--------------------------|-------|----|
| 0 | d | racecar: **r** | false, **break** | "" |

The answer is **""**.

**Complexity:** Time O(n x m), where n is the number of strings and m is the shortest length. Space O(m) for the result.

**Why `min` matters:** without it, `strs[j].charAt(i)` goes past the end of a shorter string and throws `StringIndexOutOfBoundsException`.

**Small improvement:** `rs = rs + ch` creates a new String every time. Using a `StringBuilder`, or returning `strs[0].substring(0, i)` when the mismatch happens, is cleaner.

### Other ways to solve it (no code yet)

- **Sort the array:** after sorting, only the **first and last** strings can differ the most, so compare just those two. Time O(n log n x m).
- **Binary search on the prefix length:** check whether a prefix of length `mid` is common to all strings, then halve the range.
- **Trie (prefix tree):** insert every string, then walk down while each node has exactly one child.
- **Divide and conquer:** find the common prefix of the left half and the right half, then take the common prefix of those two.

### Comparison

| Approach | Time | Space |
|---|---|---|
| Brute (shorten the prefix) | O(S) | O(1) |
| Vertical scan (my solution) | O(n x m) | O(m) |
| Sort, then compare first and last (not coded yet) | O(n log n x m) | O(1) |

### My mistakes

My submitted code is correct. These are the mistakes I made in earlier versions of it:

| Mistake | Correction |
|---|---|
| `strs.length()` on an array | Array: `strs.length`. String: `strs[i].length()` |
| Comparing `strs[i].charAt(i)` (wrong index) | Compare `strs[0].charAt(i)` with `strs[j].charAt(i)` |
| Comparing only against one string | Check the first string against **every** other string (`j` from 1) |
| Appending a character right after one comparison | Append only **after** the inner loop finishes and `match` is still true |
| Not stopping at a mismatch | Use `break` in the inner loop, and `break` in the outer loop when `match` is false |

**Remember:**

```java
strs.length       // Array length (no brackets)
strs[i].length()  // String length (with brackets)
```

**Correct logic to remember:**

1. Find the minimum string length.
2. Go through each character position.
3. Compare the first string's character with the same position in all the other strings.
4. If a mismatch occurs, stop.
5. If all match, add the character to the result.

**Edge cases:**

| Input | Result |
|---|---|
| `["a"]` | `"a"` (one string is its own prefix) |
| `["", "abc"]` | `""` (`min = 0`, so the loop does not run) |
| `["abc", "abc"]` | `"abc"` |
| `["ab", "a"]` | `"a"` (`min = 1`) |

---

## Key Learnings of the Day

- **Array vs String length:** `strs.length` for an array, `strs[i].length()` for a String.
- A common prefix can never be longer than the **shortest** string, so find `min` first to avoid an out-of-bounds error.
- Compare the first string's character with **every** other string at the same index (`strs[0].charAt(i)` vs `strs[j].charAt(i)`).
- Add a character to the result only **after** all strings match, and stop (`break`) at the first mismatch.
- `startsWith()` and `substring()` give a short brute-force solution that shortens the prefix step by step.
- Test edge cases: one string, an empty string, and strings of different lengths.

## Revise Again

- [ ] Problem 1: Longest Common Prefix (vertical scan, then try the sorting method)
