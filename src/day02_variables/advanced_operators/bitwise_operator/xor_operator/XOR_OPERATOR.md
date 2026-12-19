# Understanding the XOR (`^`) Operator in Java

## Overview

The **Bitwise XOR (Exclusive OR)** operator (`^`) compares the binary bits of two numbers.

Unlike other bitwise operators, **XOR returns `1` only when the two bits are different**.

It is one of the most useful bitwise operators because it can be used to:

- Toggle values (ON ↔ OFF)
- Enable/disable features
- Encryption and decryption
- Error detection
- Swapping numbers without a temporary variable
- Finding unique numbers in arrays

---

# XOR Truth Table

The XOR operator compares each bit individually.

| A | B | A ^ B |
|---|---|-------|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

### Rule

- If both bits are **the same**, the result is **0**.
- If the bits are **different**, the result is **1**.

---

# Binary Example

Suppose we have:

```
12 = 1100
10 = 1010
```

Perform XOR:

```
1100
1010
----
0110
```

Binary `0110` equals **6**.

```java
int result = 12 ^ 10;

System.out.println(result);
```

**Output**

```
6
```

---

# Real-Life Example: Toggle Notifications

Imagine you're building a mobile application.

Users can enable or disable notifications.

Instead of using:

```java
boolean notification = true;
```

Suppose the application stores the notification state as a bit.

```
1 = Notification ON
0 = Notification OFF
```

---

## Java Example

```java
public class ToggleNotification {

    public static void main(String[] args) {

        int notification = 1;

        notification ^= 1;

        System.out.println(notification);
    }
}
```

---

# Step-by-Step Explanation

## Step 1: Initial State

```java
int notification = 1;
```

Binary:

```
1
```

This means:

```
Notification = ON
```

---

## Step 2: Toggle Using XOR

```java
notification ^= 1;
```

This is equivalent to:

```java
notification = notification ^ 1;
```

Binary calculation:

```
1

1

---

0
```

Result:

```
Notification = OFF
```

Output:

```
0
```

---

## Running It Again

Current value:

```
0
```

Apply XOR again:

```
0

1

---

1
```

Result:

```
Notification = ON
```

Output:

```
1
```

---

# Visual Representation

### Initial State

```
Notification = ON

1
```

↓

Apply XOR

```
1 ^ 1

↓

0
```

↓

```
Notification = OFF
```

Run it again

```
0 ^ 1

↓

1
```

↓

```
Notification = ON
```

Every time the same statement executes, the value switches between **0** and **1**.

---

# Why Does XOR Work for Toggling?

XOR has a unique property:

```
Value ^ 1  → Flips the bit

Value ^ 0  → Leaves the bit unchanged
```

Examples

```
1 ^ 1 = 0
```

```
0 ^ 1 = 1
```

This makes XOR perfect for switching between two states.

---

# Without XOR

A beginner might write:

```java
if (notification == 1) {
    notification = 0;
} else {
    notification = 1;
}
```

---

# With XOR

The same operation becomes:

```java
notification ^= 1;
```

This solution is:

- Short
- Fast
- Easy to maintain
- Common in low-level programming

---

# More Real-World Use Cases

## Smart Light Switch

```
1 = Light ON
0 = Light OFF
```

```java
int light = 1;

light ^= 1;

System.out.println(light);
```

Output:

```
0
```

Run it again:

```
1
```

---

## Game Sound Toggle

```
1 = Sound ON
0 = Sound OFF
```

```java
int sound = 1;

sound ^= 1;
```

Each button press switches the sound between ON and OFF.

---

## Feature Flags

Modern applications often use feature flags.

```
Dark Mode
Notifications
Auto Save
```

Each feature can be turned ON or OFF efficiently using bitwise operations, including XOR for toggling.

---

# Advantages of XOR

- Very fast
- Memory efficient
- Simple way to toggle values
- Frequently used in embedded systems
- Useful in cryptography and networking
- Ideal for managing feature flags and device states

---

# Where Is XOR Used?

XOR is commonly used in:

- Mobile application settings
- Web application feature flags
- Game development
- IoT devices
- Embedded systems
- Hardware programming
- Encryption algorithms
- Error detection
- Network protocols

---

# Interview Questions

### What does the XOR operator do?

The XOR (`^`) operator compares two bits and returns:

- `1` if the bits are different.
- `0` if the bits are the same.

---

### Why is XOR used for toggling?

Because XOR with `1` always flips a bit:

```
1 ^ 1 = 0

0 ^ 1 = 1
```

This allows a value to switch between two states using a single operation.

---

### What happens if you XOR with `0`?

Nothing changes.

```
1 ^ 0 = 1

0 ^ 0 = 0
```

---

### What is the result of `12 ^ 10`?

```
12 = 1100
10 = 1010

1100
1010
----
0110
```

Result:

```
6
```

---

# Summary

The **Bitwise XOR (`^`)** operator is one of the most useful bitwise operators in Java.

### Key Points

- Compares binary bits.
- Returns `1` when bits are different.
- Returns `0` when bits are the same.
- Ideal for toggling values.
- Commonly used in feature flags, encryption, networking, embedded systems, and game development.

Understanding XOR is an important step toward mastering bitwise operations and writing efficient, low-level Java code.