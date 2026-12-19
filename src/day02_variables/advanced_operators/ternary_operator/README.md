# Ternary Operator (`? :`) in Java

## Overview

The **Ternary Operator (`? :`)** is a shorthand way of writing a simple `if-else` statement in Java. It evaluates 
a **boolean condition** and returns one of two values based on whether the condition is `true` or `false`.

It is called the **ternary** operator because it works with **three operands**:

1. A condition
2. A value to return if the condition is `true`
3. A value to return if the condition is `false`

The ternary operator is commonly used to make code shorter and more readable when making simple decisions.

---

# Syntax

```java
condition ? expressionIfTrue : expressionIfFalse;
```

### Syntax Breakdown

- **condition** → A boolean expression that evaluates to `true` or `false`.
- **?** → Separates the condition from the expression executed when the condition is `true`.
- **expressionIfTrue** → Returned if the condition is `true`.
- **:** → Separates the true and false expressions.
- **expressionIfFalse** → Returned if the condition is `false`.

---

# How It Works

```
              Condition
                  │
        ┌─────────┴─────────┐
        │                   │
      true               false
        │                   │
        ▼                   ▼
 Return First Value   Return Second Value
```

---

# Equivalent `if-else`

The ternary operator:

```java
String result = (age >= 18) ? "Adult" : "Minor";
```

is equivalent to:

```java
String result;

if (age >= 18) {
    result = "Adult";
} else {
    result = "Minor";
}
```

---

# Demo Example

### Problem

Determine whether a student has passed or failed based on their marks.

### Java Program

```java
public class TernaryOperatorExample {

    public static void main(String[] args) {

        int marks = 68;

        String result = (marks >= 40) ? "Pass" : "Fail";

        System.out.println("Marks: " + marks);
        System.out.println("Result: " + result);
    }
}
```

### Output

```
Marks: 68
Result: Pass
```

---

# Advantages

- Shorter than an `if-else` statement.
- Improves readability for simple conditions.
- Returns a value, making it useful for variable assignments.
- Reduces unnecessary lines of code.

---

# Limitations

- Best suited for **simple conditions**.
- Avoid nested ternary operators because they make code difficult to read.
- Use `if-else` for complex business logic.

---

# Summary

The **Ternary Operator (`? :`)** provides a concise way to perform simple conditional checks in Java. 
It evaluates a condition and returns one of two values, making it an efficient alternative to an `if-else` statement 
when the logic is straightforward.