# unit8_lab2


# Reflection – AI Number Program Lab

##  Student Name:
Ash Heimbach

##  GitHub Repository Link:
[(Insert your repository URL here)](https://github.com/AshsCSWork/cmsc115_unit8_lab2)

# Iteration 1

## What the AI code does:
- Returns the sum of all the integers in the array. The prompt only gave the method name and signature, so the AI guessed that "result" meant the sum.

Tests passed/failed:
- 1 passed, 6 failed. Only testSingleElement passed, because the sum of a one-element array is that element. testTypicalArray, testLargestAtStart, testLargestAtEnd, testAllNegative, testDuplicates and testEmptyArray failed.

What surprised you:
- The code compiled and looked correct, but it solved a different problem than the tests expected. One test passed only by coincidence, which shows that a passing test doesn't prove the logic is right.

Commit message:
- Iteration 1: AI-generated implementation

---

# Iteration 2

## What changed:
- The method now finds the largest value instead of the sum. It starts with the first element and loops through the rest, updating the largest value whenever it finds a bigger one. I renamed the AI's method from findLargest to findResult to match the tests.


## What improved:
- 6 of 7 tests now pass, up from 1 in Iteration 1: typical array, largest at start, largest at end, all negative, single element and duplicates. Starting from values[0] instead of 0 means arrays of all negative numbers work correctly.

## What still failed and why:
- testEmptyArray failed with ArrayIndexOutOfBoundsException. The code reads values[0] before checking whether the array has any elements, and an empty array has no index 0. The prompt never mentioned empty arrays, so the AI didn't handle them.

## Commit message:
- Iteration 2: largest value implementation

---

## Iteration 3

Final behavior:
-

What was fixed:
-

What you learned:
-

Commit message:
-

---

## Final Reflection

- How did AI responses change across prompts?
- How did testing affect your changes?
- What did version control help you understand?
