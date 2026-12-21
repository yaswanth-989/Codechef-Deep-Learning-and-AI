# To Lower Case

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, return *the string after replacing every uppercase letter with the same lowercase letter*.

 

Original
Java
 **Example 1:** 

```
Input: s = "Hello"
Output: "hello"

```

 **Example 2:** 

```
Input: s = "here"
Output: "here"

```

 **Example 3:** 

```
Input: s = "LOVELY"
Output: "lovely"

```

 

 **Constraints:** 

- `1 <= s.length <= 100`
- `s` consists of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 45.68%)  
**Memory:** 42.5 MB (beats 33.01%)  
**Submitted:** 2026-12-21T06:04:05.904Z  

```java
class Solution {
    public String toLowerCase(String s) {
        return s.toLowerCase();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/to-lower-case/)