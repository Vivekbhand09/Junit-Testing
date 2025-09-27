# JUnit Testing in Java
![Java](https://img.shields.io/badge/Language-Java-orange)
![JUnit](https://img.shields.io/badge/Testing-JUnit-blue)
![Build](https://img.shields.io/badge/Build-Passing-brightgreen)
## Overview

This project demonstrates my learning of **JUnit**, a widely used framework for **unit testing in Java**. Unit testing ensures that individual methods or components of a program work as expected, making code more reliable, maintainable, and easier to debug.  

In this project, I implemented a `CalculatorService` class with several mathematical operations and wrote **JUnit test cases** to validate each method, covering **normal inputs, edge cases, invalid inputs, and exceptions**.


---

## CalculatorService Methods

1. **`addTwoNumbers(int a, int b)`**  
   Returns the sum of two numbers.  

2. **`productTwoNumbers(int a, int b)`**  
   Returns the product of two numbers.  

3. **`divideTwoNumbers(int a, int b)`**  
   Returns the result of dividing `a` by `b`. Throws `ArithmeticException` for division by zero.  

4. **`sumAnyNumbers(int... numbers)`**  
   Returns the sum of a variable number of integers (supports empty input as well).  

---

## Key Concepts Learned

### 1. Assertions

Assertions are used to **validate actual results against expected results**. In JUnit 5:

- `assertEquals(expected, actual)` – Checks equality.
- `assertArrayEquals(expectedArray, actualArray)` – Compares arrays.
- `assertSame(expected, actual)` – Checks if both references point to the same object.
- `assertNull(object)` / `assertNotNull(object)` – Checks for null values.
- `assertTrue(condition)` / `assertFalse(condition)` – Checks boolean conditions.
- `assertIterableEquals(expected, actual)` – Compares collections or lists.
- `assertThrows(Exception.class, executable)` – Verifies that a method throws an exception.

---

### 2. JUnit 4 vs JUnit 5

#### **JUnit 4** Annotations

- `@Test` – Marks a method as a test.
- `@BeforeClass` – Runs once before all tests.
- `@AfterClass` – Runs once after all tests.
- `@Before` – Runs before each test method.
- `@After` – Runs after each test method.
- `@Test(timeout = millis)` – Fails test if it exceeds specified time.

#### **JUnit 5** Annotations

- `@Test` – Marks a method as a test.
- `@BeforeAll` – Runs once before all tests (static method required).
- `@AfterAll` – Runs once after all tests (static method required).
- `@BeforeEach` – Runs before each test method.
- `@AfterEach` – Runs after each test method.
- `@DisplayName("description")` – Adds a custom display name for the test.
- `@Disabled` – Skips a test method.
- Additional features: `@Tag`, `@Nested`, `@TestFactory` (for advanced testing).

---

## 🛠️ Unit Testing Concepts Demonstrated
I practiced testing different scenarios 
The tests are structured to cover three main categories:

### 1. Normal/Happy Path Cases

Testing the methods under typical, expected conditions.

| Method | Test Case | Expected Result |
| :--- | :--- | :--- |
| `addTwoNumbers(3, 4)` | Standard Addition | $7$ |
| `addTwoNumbers(3, -4)` | Addition with Negatives | $-1$ |

### 2. Edge Cases (Boundary Conditions)

Testing boundary conditions or unusual inputs to ensure robustness.

* **Empty Input:**
    ```java
    assertEquals(0, CalculatorService.sumAnyNumbers()); // Sum of an empty array should be 0
    ```
* **Multiplying by Zero:**
    ```java
    assertEquals(0, CalculatorService.productTwoNumbers(5, 0)); 
    ```
* **Negative Numbers:**
    ```java
    assertEquals(-12, CalculatorService.productTwoNumbers(-3, 4));
    assertEquals(-6, CalculatorService.sumAnyNumbers(-1, -2, -3));
    ```

### 3. Invalid Input / Exceptions

Testing scenarios where the method is expected to throw an exception to maintain integrity.

* **Division by Zero:**
    ```java
    // Division by zero should throw ArithmeticException
    assertThrows(ArithmeticException.class, () -> CalculatorService.divideTwoNumbers(10, 0));
    ```

---

## 📂 Example Test Case (JUnit 5 Syntax)

This is an example of a simple test method using the `@Test` annotation and the `assertEquals` assertion.

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorServiceTest {

    @Test
    void testAddTwoNumbers() {
        // Standard positive addition
        assertEquals(7, CalculatorService.addTwoNumbers(3, 4));
        
        // Addition involving a negative number
        assertEquals(-1, CalculatorService.addTwoNumbers(3, -4)); 
    }
}
```

---

## ✅ Assertions in Action
The tests utilize various assertion methods provided by JUnit 5's Assertions class to validate results.
```java
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AssertionExamplesTest {

    @Test
    void testAssertions() {
        // Simple value comparison
        int actual = 12;
        int expected = 12;
        Assertions.assertEquals(expected, actual); // Passes

        // Array comparison
        int[] actualArray = {1,2,3,4,5};
        int[] expectedArray = {1,2,3,4,5};
        Assertions.assertArrayEquals(expectedArray, actualArray); // Passes

        // Exception testing (ensuring a specific exception is thrown)
        Assertions.assertThrows(RuntimeException.class, () -> {
            throw new RuntimeException("Exception Test"); // Passes if RuntimeException is thrown
        });
    }
}
```
---

# Dependencies Used
Here is the complete pom.xml snippet containing the necessary JUnit 5 (Jupiter) dependencies:
```Java
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>junit-calculator-tests</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <junit.jupiter.version>5.10.2</junit.jupiter.version> <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>${junit.jupiter.version}</version>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-engine</artifactId>
            <version>${junit.jupiter.version}</version>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-params</artifactId>
            <version>${junit.jupiter.version}</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.2.5</version>
            </plugin>
        </plugins>
    </build>
</project>

```
---

# 💡 Key Learnings and Conclusion from Unit Testing Practice

This section summarizes the knowledge and skills gained from practicing unit testing with JUnit.

## Key Learnings

Through this practice, the following competencies were achieved:

* **Automated Testing:** Gained proficiency in using JUnit to write automated tests for every method, ensuring comprehensive coverage.
* **Annotation Knowledge:** Successfully learned and practiced the key annotations for both JUnit 4 and the modern JUnit 5 framework.
* **Assertion Mastery:** Practiced a wide range of assertions for validation, including:
    * Simple values (primitives).
    * Arrays and collections.
    * Null checks.
    * Exception handling (`assertThrows`).
* **Testing Strategy:** Developed a systematic approach to testing, focusing on:
    * **Normal Inputs** (Happy Path).
    * **Edge Cases** (Boundary Conditions).
    * **Invalid Inputs** (Error Handling).
* **Code Quality:** Gained confidence in writing clean, reusable, and maintainable unit tests.

## Conclusion

The practical application of JUnit provides significant benefits to the software development process:

1.  **Correctness:** I can now reliably ensure the correctness and expected behavior of my Java methods.
2.  **Early Error Detection:** I am equipped to catch errors and regressions early during the development cycle.
3.  **Documentation:** Test cases serve as living documentation, clearly defining the expected behavior of each method.
4.  **Future Development:** This practice successfully lays a strong foundation for adopting **Test Driven Development (TDD)** methodologies in future projects.
---





