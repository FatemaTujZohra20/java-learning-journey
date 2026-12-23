# Bit Shift Operators in Java

## Overview

Bit Shift operators move the binary bits of an integer to the left or right.

Instead of changing the value through arithmetic, these operators shift the bits stored in memory.

Bit shifting is useful for:

- Fast multiplication
- Fast division
- Graphics programming
- Image processing
- Networking
- Cryptography
- Embedded systems

---

# Available Bit Shift Operators

| Operator | Name | Description |
|----------|------|-------------|
| `<<` | Left Shift | Moves bits to the left |
| `>>` | Signed Right Shift | Moves bits to the right while preserving the sign |
| `>>>` | Unsigned Right Shift | Moves bits to the right and fills left bits with zeros |

---

# Binary Example

Decimal:

```
5
```

Binary:

```
00000101
```

---

# Left Shift (`<<`)

Moves every bit to the left.

Example

```
5

00000101

<< 1

00001010

Result = 10
```

Every left shift by **1** approximately multiplies the number by **2** (assuming no overflow).

Example

```java
int value = 5;

System.out.println(value << 1);
```

Output

```
10
```

---

# Right Shift (`>>`)

Moves bits to the right.

Example

```
16

00010000

>> 2

00000100

Result = 4
```

Every right shift by **1** approximately divides the number by **2** for positive integers.

Example

```java
int value = 16;

System.out.println(value >> 2);
```

Output

```
4
```

---

# Unsigned Right Shift (`>>>`)

Unlike `>>`, this operator always fills the leftmost bits with **0**.

Example

```java
int value = -16;

System.out.println(value >>> 2);
```

Output

```
1073741820
```

This operator is mainly used in:

- Cryptography
- Binary protocols
- Hashing algorithms
- Network programming

---

# Real-World Applications

## Image Processing

Scaling image dimensions efficiently.

```
1920 >> 1

960
```

---

## Fast Multiplication

Multiply by powers of two.

```
salary << 2

Multiply by 4
```

---

## Fast Division

Divide by powers of two.

```
distance >> 3

Divide by 8
```

---

## Binary File Processing

Used when reading binary file formats and network packets.

---

## Cryptography

Hash algorithms often rely on bit shifting for high-performance computations.

---

# Advantages

- Extremely fast
- CPU efficient
- Low memory overhead
- Common in performance-critical software

---

# Difference Between >> and >>>

| Operator | Preserves Sign | Fills Left Bits |
|-----------|---------------|-----------------|
| `>>` | Yes | Sign bit |
| `>>>` | No | Always 0 |

---

# Interview Questions

### Why use bit shifting instead of multiplication?

Because shifting bits is a very efficient low-level operation, particularly when multiplying or dividing by powers of two.

---

### When should you use `>>>`?

When working with binary data where sign extension is not desired, such as hashing, networking, or binary protocols.

---

### What does `5 << 2` produce?

```
5 × 4 = 20
```

---

### What does `32 >> 3` produce?

```
32 ÷ 8 = 4
```

---

# Summary

Bit Shift operators move bits inside an integer.

They are widely used in:

- Image processing
- Graphics
- Cryptography
- Networking
- Compression
- Embedded systems
- Performance optimization

Understanding bit shifting helps developers write efficient low-level code and provides a deeper understanding of how 
computers represent and manipulate data internally.