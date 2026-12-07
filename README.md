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

# Iteration 3

## Final behavior:
- findResult returns the largest integer in the array. If the array is empty, it returns Integer.MIN_VALUE instead of crashing. Running main prints "Result: 9".

## What was fixed:
- Added a check at the start of the method: if values.length == 0, return Integer.MIN_VALUE. This happens before values[0] is accessed, so the ArrayIndexOutOfBoundsException from Iteration 2 no longer occurs. All 7 tests now pass.

## What you learned:
- AI only handles what you ask for. It didn't handle the empty-array case until the prompt mentioned it directly. Edge cases have to be thought about and requested explicitly, and tests are what expose the ones you miss.

## Commit message:
- Iteration 3: Final version passing all tests

---

# Final Reflection

## How did AI responses change across prompts?
- The first prompt only gave a method signature, so the AI guessed and returned the sum, which passed just 1 test by coincidence. The second prompt stated the goal, and the AI wrote a correct largest-value method that passed 6 of 7 tests but crashed on an empty array. The third prompt named the edge case directly, and the AI added the check that made all tests pass. The more specific the prompt, the closer the code came to what was needed.

## How did testing affect your changes?
-  The JUnit tests defined what "correct" meant. Without them, I could have accepted the first version because it compiled and ran. Each test failure showed exactly what was wrong, with the expected and actual values, so I knew what to fix in the next iteration instead of guessing.

## What did version control help you understand?
- Each commit saved one iteration, so the Git history shows how the code changed from summing, to finding the largest value, to handling empty arrays. I can compare any two versions to see exactly which lines changed and which change fixed which test.
