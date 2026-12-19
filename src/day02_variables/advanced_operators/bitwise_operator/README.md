# Bitwise Operators in Java

## Overview

Bitwise operators in Java perform operations directly on the **binary (bit-level)** representation of integer data types. 
Instead of working with decimal numbers, these operators compare or manipulate individual bits (`0` and `1`).

Bitwise operations are widely used in:

- Operating Systems
- Network Programming
- Cryptography
- Embedded Systems
- Device Drivers
- Permission Management
- Performance Optimization

---

# Binary Representation

Computers store numbers in binary.

Example:

```
Decimal: 13

Binary:
1101
```

Bitwise operators compare each bit individually.

---

# Available Bitwise Operators

| Operator | Name | Description |
|----------|------|-------------|
| `&` | AND | Returns 1 only if both bits are 1 |
| `\|` | OR | Returns 1 if at least one bit is 1 |
| `^` | XOR | Returns 1 if bits are different |
| `~` | NOT | Inverts every bit |

---

# 1. Bitwise AND (`&`)

## Rule

```
1 & 1 = 1
1 & 0 = 0
0 & 1 = 0
0 & 0 = 0
```

Example:

```
12 = 1100
10 = 1010

1100
1010
----
1000

Result = 8
```

### Common Uses

- Permission checking
- Access control
- Network masks
- Hardware programming

---

# 2. Bitwise OR (`|`)

## Rule

```
1 | 1 = 1
1 | 0 = 1
0 | 1 = 1
0 | 0 = 0
```

Example

```
12 = 1100
10 = 1010

1100
1010
----
1110

Result = 14
```

### Common Uses

- Enable multiple settings
- Combine feature flags
- Configuration management

---

# 3. Bitwise XOR (`^`)

## Rule

```
1 ^ 1 = 0
1 ^ 0 = 1
0 ^ 1 = 1
0 ^ 0 = 0
```

### Common Uses

- Toggle values
- Encryption algorithms
- Error detection
- Finding unique numbers

---

# 4. Bitwise NOT (`~`)

The NOT operator flips every bit.

Example:

```
5

Binary

00000101

NOT

11111010

Result = -6
```

### Common Uses

- Low-level programming
- Binary manipulation
- Embedded applications

---

# Real-World Applications

## User Permission System

```
Read    = 1
Write   = 2
Execute = 4
```

Permissions can be combined using OR (`|`) and checked using AND (`&`).

Example:

```
Read + Execute

1 | 4 = 5
```

Check Execute permission:

```java
(userPermission & EXECUTE) != 0
```

---

## Feature Flags

Applications often store enabled features using bits.

Example:

```
Dark Mode
Notifications
Location
```

Each feature occupies one bit, making storage efficient.

---

## Even/Odd Check

The fastest way to determine whether a number is even:

```java
(number & 1) == 0
```

---

# Advantages

- Extremely fast
- Memory efficient
- Ideal for low-level programming
- Common in system software
- Useful for permission management

---

# Interview Questions

### Why are bitwise operators faster?

Because they operate directly on CPU bits without complex arithmetic.

---

### Difference between AND and OR?

| AND | OR |
|------|----|
| Both bits must be 1 | Either bit can be 1 |

---

### Where are bitwise operators used?

- Operating systems
- Device drivers
- Networking
- Cryptography
- Embedded systems
- Permission systems
- Compression algorithms

---

# Summary

Bitwise operators manipulate binary data directly.

They are commonly used for:

- Permission checking
- Feature flags
- Binary calculations
- Hardware programming
- Networking
- Encryption

Although they are less common in everyday business applications, they are essential for understanding how computers 
process data at the binary level.