---
name: java-unit-test-writer
description: Write unit tests for Java classes. ALWAYS use this skill whenever the user asks to write, add, create or improve tests, unit tests or JUnit tests for any Java class.
---

# Java Unit Test Writer

Follow these steps when writing unit tests:

1. Read the class under test fully before writing any test.
2. Use JUnit 5 and Mockito. Mock all dependencies of the class.
3. For EVERY public method, write exactly 3 tests:
   - happy path
   - edge case (empty, null, zero, boundary values)
   - error case (exception or not-found)
4. Put `@DisplayName` on every test with a plain-English sentence.
5. Add this comment as the first line inside the test class:
   // Tests written using java-unit-test-writer skill
6. After writing tests, run `mvn test` in that project folder and fix any failures.
7. At the end, print a summary table: method name | number of tests | passed/failed.