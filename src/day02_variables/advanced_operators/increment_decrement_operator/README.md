# Increment (`++`) and Decrement (`--`) Operators in Java

## Overview

The **Increment (`++`)** and **Decrement (`--`)** operators are **unary operators** in Java that 
increase or decrease the value of a variable by **1**.

- The **Increment (`++`)** operator adds **1** to the current value of a variable.
- The **Decrement (`--`)** operator subtracts **1** from the current value of a variable.

These operators are commonly used in:

- Loops (`for`, `while`, `do-while`)
- Counters
- Array traversal
- Game score tracking
- Inventory management
- Visitor counters

---

# Syntax

## Increment Operator

```java
variable++;
```

or

```java
++variable;
```

---

## Decrement Operator

```java
variable--;
```

or

```java
--variable;
```

---

# Types of Increment and Decrement Operators

There are two ways to use these operators:

### 1. Pre-Increment (`++variable`)

The variable is incremented **before** its value is used.

```java
++count;
```

---

### 2. Post-Increment (`variable++`)

The current value is used **first**, and then the variable is incremented.

```java
count++;
```

---

### 3. Pre-Decrement (`--variable`)

The variable is decremented **before** its value is used.

```java
--count;
```

---

### 4. Post-Decrement (`variable--`)

The current value is used **first**, and then the variable is decremented.

```java
count--;
```

---

# How It Works

### Increment

```
Current Value

5

↓

Increment (++)

↓

6
```

---

### Decrement

```
Current Value

5

↓

Decrement (--)

↓

4
```

---

# Equivalent Statements

Increment

```java
count++;
```

is equivalent to

```java
count = count + 1;
```

---

Decrement

```java
count--;
```

is equivalent to

```java
count = count - 1;
```

---

# Demo Example

### Problem

A website keeps track of the number of visitors. Every new visitor increases the visitor count by one.

### Java Program

```java
public class VisitorCounter {

    public static void main(String[] args) {

        int visitors = 100;

        System.out.println("Initial Visitors: " + visitors);

        visitors++;

        System.out.println("After One Visitor: " + visitors);

        visitors--;

        System.out.println("After One Visitor Leaves: " + visitors);
    }
}
```

### Output

```
Initial Visitors: 100
After One Visitor: 101
After One Visitor Leaves: 100
```

---

# Advantages

- Short and easy to read.
- Simplifies increasing or decreasing values.
- Frequently used in loops and counters.
- Improves code readability compared to `variable = variable + 1`.

---

# Limitations

- Can sometimes cause confusion between **pre** and **post** forms.
- Avoid using multiple increment/decrement operators in the same expression, as it reduces readability.

---

# Summary

The **Increment (`++`)** and **Decrement (`--`)** operators provide a simple and efficient way to increase or 
decrease a variable by **1**.

They are widely used for:

- Loop counters
- Counting events
- Traversing arrays
- Tracking scores
- Managing inventory
- Visitor counters

Understanding the difference between **pre-increment/decrement** and **post-increment/decrement** is essential for 
writing correct and readable Java programs.
