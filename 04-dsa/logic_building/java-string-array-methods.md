# Java String, Arrays and Character Methods (DSA Quick Reference)

Important methods for coding interviews and LeetCode, with what each one does, its syntax and an example.

**Remember:** a Java `String` is **immutable**. Methods like `toLowerCase()`, `replace()` and `trim()` do **not** change the original string. They return a **new** string, so you must store the result: `s = s.toLowerCase();`

---

## 1. Java String Methods

| Method | Purpose | Example | Result |
|---|---|---|---|
| `length()` | Returns the string length | `"Hello".length()` | `5` |
| `charAt(i)` | Returns the character at an index | `"Hello".charAt(1)` | `'e'` |
| `toCharArray()` | Converts the string to a char array | `"abc".toCharArray()` | `['a', 'b', 'c']` |
| `equals()` | Compares string contents | `"abc".equals("abc")` | `true` |
| `equalsIgnoreCase()` | Compares ignoring case | `"Java".equalsIgnoreCase("JAVA")` | `true` |
| `compareTo()` | Lexicographical (dictionary) comparison | `"apple".compareTo("banana")` | negative number |
| `contains()` | Checks for a substring | `"Hello Java".contains("Java")` | `true` |
| `substring()` | Extracts part of the string | `"Hello".substring(1, 4)` | `"ell"` |
| `indexOf()` | Finds the first occurrence | `"banana".indexOf('a')` | `1` |
| `lastIndexOf()` | Finds the last occurrence | `"banana".lastIndexOf('a')` | `5` |
| `startsWith()` | Checks the starting characters | `"Java".startsWith("Ja")` | `true` |
| `endsWith()` | Checks the ending characters | `"Java".endsWith("va")` | `true` |
| `toLowerCase()` | Converts to lowercase | `"Java".toLowerCase()` | `"java"` |
| `toUpperCase()` | Converts to uppercase | `"Java".toUpperCase()` | `"JAVA"` |
| `trim()` | Removes leading and trailing spaces | `"  hi  ".trim()` | `"hi"` |
| `replace()` | Replaces characters or text | `"banana".replace('a', 'b')` | `"bbnbnb"` |
| `isEmpty()` | Checks if the length is zero | `"".isEmpty()` | `true` |
| `split()` | Splits the string into an array | `"a b c".split(" ")` | `["a", "b", "c"]` |

**Notes:**

- `substring(start, end)`: the `start` index is included and the `end` index is **excluded**. `"Hello".substring(1, 4)` gives `"ell"` (indexes 1, 2, 3).
- `compareTo()` returns a **negative number** if the first string comes first, `0` if they are equal, and a **positive number** if it comes later.
- `indexOf()` and `lastIndexOf()` return `-1` if nothing is found.

### Important example

```java
String s = "Hello Java";

System.out.println(s.length());          // 10
System.out.println(s.charAt(0));         // H
System.out.println(s.substring(0, 5));   // Hello
System.out.println(s.contains("Java"));  // true
System.out.println(s.indexOf('a'));      // 7
System.out.println(s.toLowerCase());     // hello java
```

---

## 2. Java Arrays Methods

**Import:**

```java
import java.util.Arrays;
```

| Method | Purpose | Example | Result |
|---|---|---|---|
| `Arrays.sort()` | Sorts the array | `Arrays.sort(arr)` | `{5, 2, 4}` becomes `{2, 4, 5}` |
| `Arrays.equals()` | Compares array elements | `Arrays.equals(a, b)` | `true` or `false` |
| `Arrays.toString()` | Converts the array to a printable string | `Arrays.toString(arr)` | `"[1, 2, 3]"` |
| `Arrays.copyOf()` | Copies the array to a new length | `Arrays.copyOf({1, 2, 3}, 5)` | `[1, 2, 3, 0, 0]` |
| `Arrays.copyOfRange()` | Copies a range | `Arrays.copyOfRange(arr, 1, 4)` | elements at indexes 1, 2, 3 |
| `Arrays.fill()` | Fills the array with a value | `Arrays.fill(arr, 0)` | all elements become `0` |
| `Arrays.binarySearch()` | Searches a **sorted** array | `Arrays.binarySearch({1, 3, 5, 7}, 5)` | `2` (the index) |
| `Arrays.deepEquals()` | Compares nested (2D) arrays | `Arrays.deepEquals(a, b)` | `true` or `false` |
| `Arrays.deepToString()` | Prints nested arrays | `Arrays.deepToString(grid)` | `"[[1, 2], [3, 4]]"` |
| `Arrays.mismatch()` | Finds the first index that differs (Java 9+) | `Arrays.mismatch({1, 2, 3}, {1, 2, 4})` | `2` |
| `Arrays.compare()` | Lexicographically compares arrays (Java 9+) | `Arrays.compare({1, 2, 3}, {1, 2, 4})` | negative number |

**Notes:**

- `copyOfRange(arr, from, to)`: `from` is included and `to` is **excluded**, the same as `substring`.
- `binarySearch` works only on a **sorted** array. If the value is not found, it returns a negative number.
- `mismatch` returns `-1` if both arrays are equal.
- `Arrays.equals()` compares contents. A plain `a == b` compares only whether both names point to the same array.

### Important example

```java
int[] arr = {5, 2, 4, 1, 3};

Arrays.sort(arr);
System.out.println(Arrays.toString(arr));
// [1, 2, 3, 4, 5]

Arrays.fill(arr, 0);
System.out.println(Arrays.toString(arr));
// [0, 0, 0, 0, 0]
```

---

## 3. String vs Array: Important Differences

| Operation | String | Array |
|---|---|---|
| Length | `s.length()` | `arr.length` |
| Access an element | `s.charAt(i)` | `arr[i]` |
| Compare contents | `s.equals(t)` | `Arrays.equals(a, b)` |
| Sort | `char[] c = s.toCharArray();` then `Arrays.sort(c);` | `Arrays.sort(arr)` |
| Convert to array | `s.toCharArray()` | Already an array |
| Print contents | `System.out.println(s)` | `System.out.println(Arrays.toString(arr))` |

**Remember:**

- `length()` has brackets for a **String**, and `length` has **no** brackets for an **array**. (`size()` is for lists like `ArrayList`.)
- Sorting a String needs a char array first, because a String cannot be sorted directly. `Arrays.sort(s.toCharArray())` sorts only a temporary copy, so keep the array in a variable:

```java
String s = "dcba";
char[] c = s.toCharArray();
Arrays.sort(c);
String sorted = new String(c);   // "abcd"
```

- Printing an array with `System.out.println(arr)` shows an address like `[I@1b6d3586`, not the elements. Use `Arrays.toString(arr)`.

---

## 4. Character Methods (very useful in String problems)

These are in `java.lang`, so **no import is needed**.

| Method | Purpose | Example | Result |
|---|---|---|---|
| `Character.isLetter(ch)` | Checks for an alphabet | `Character.isLetter('a')` | `true` |
| `Character.isDigit(ch)` | Checks for a digit | `Character.isDigit('5')` | `true` |
| `Character.isLetterOrDigit(ch)` | Checks for a letter or digit | `Character.isLetterOrDigit('#')` | `false` |
| `Character.isUpperCase(ch)` | Checks for uppercase | `Character.isUpperCase('A')` | `true` |
| `Character.isLowerCase(ch)` | Checks for lowercase | `Character.isLowerCase('A')` | `false` |
| `Character.toLowerCase(ch)` | Converts to lowercase | `Character.toLowerCase('A')` | `'a'` |
| `Character.toUpperCase(ch)` | Converts to uppercase | `Character.toUpperCase('a')` | `'A'` |
| `Character.isWhitespace(ch)` | Checks for whitespace | `Character.isWhitespace(' ')` | `true` |

### Example (from the Valid Palindrome problem)

```java
char ch = s.charAt(i);
if (Character.isLetterOrDigit(ch)) {
    clean.append(Character.toLowerCase(ch));
}
```

---

## 5. Common Mistakes to Avoid

| Mistake | Correct way |
|---|---|
| Comparing strings with `==` | Use `s.equals(t)`. `==` checks whether both names point to the same object, not whether the text is the same. |
| Writing `s.toLowerCase();` and expecting `s` to change | Store the result: `s = s.toLowerCase();` |
| Writing `arr.length()` or `s.length` | Array: `arr.length`. String: `s.length()`. |
| Printing an array directly | Use `Arrays.toString(arr)` |
| Using `substring(1, 4)` and expecting index 4 | The end index is **excluded** |
| Using `binarySearch` on an unsorted array | Sort first with `Arrays.sort(arr)` |
| Forgetting `import java.util.*;` for `Arrays` in VS Code | Add the import (LeetCode adds it for you) |

---

## 6. Also Useful in DSA Problems

| Code | Purpose | Example |
|---|---|---|
| `s.charAt(i) - 'a'` | Turns a lowercase letter into an index 0 to 25 | `'c' - 'a'` is `2` |
| `new StringBuilder(s).reverse().toString()` | Reverses a string | `"abc"` becomes `"cba"` |
| `String.valueOf(x)` | Converts a number or char to a String | `String.valueOf(121)` is `"121"` |
| `new String(charArray)` | Converts a char array back to a String | `new String(c)` |
