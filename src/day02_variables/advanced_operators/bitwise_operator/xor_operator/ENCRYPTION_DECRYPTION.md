# XOR Encryption and Decryption in Java

## Overview

This example demonstrates how the **Bitwise XOR (`^`) operator** can be used to perform **basic
encryption and decryption**.

The idea behind XOR encryption is simple:

- A message is encrypted using a **secret key**.
- The encrypted message becomes unreadable.
- Applying the **same key again** decrypts the message back to its original form.

> **Note:** This is a simple educational example to understand how XOR works. It is **not secure enough** 
> for protecting sensitive data in real-world applications. Modern applications use encryption algorithms such as 
> **AES**, **RSA**, or **ChaCha20**.

---

# Java Program

```java
public class XOREncryption {

    public static void main(String[] args) {

        String message = "JAVA";
        char key = 'K';

        StringBuilder encrypted = new StringBuilder();

        for (char ch : message.toCharArray()) {
            encrypted.append((char) (ch ^ key));
        }

        System.out.println("Encrypted: " + encrypted);

        StringBuilder decrypted = new StringBuilder();

        for (char ch : encrypted.toString().toCharArray()) {
            decrypted.append((char) (ch ^ key));
        }

        System.out.println("Decrypted: " + decrypted);
    }
}
```

---

# Problem Statement

Suppose you want to send the following message to a friend:

```
JAVA
```

Instead of sending it as plain text, you want to **hide** the message so that someone intercepting
it cannot easily understand it.

To do this, both the sender and receiver agree on a **secret key**.

```
Secret Key = 'K'
```

The sender encrypts the message using the key.

The receiver decrypts the message using the **same key**.

---

# Step 1: Store the Original Message

```java
String message = "JAVA";
```

The variable `message` contains the original text that we want to encrypt.

```
Original Message

JAVA
```

---

# Step 2: Define the Secret Key

```java
char key = 'K';
```

The variable `key` stores the secret key used during both encryption and decryption.

```
Secret Key

K
```

Only someone who knows this key can correctly decrypt the message.

---

# Step 3: Create an Empty StringBuilder

```java
StringBuilder encrypted = new StringBuilder();
```

Initially, the encrypted string is empty.

```
Encrypted = ""
```

As each encrypted character is generated, it is appended to this `StringBuilder`.

---

# Why Use StringBuilder?

Instead of writing:

```java
encrypted = encrypted + newCharacter;
```

the program uses:

```java
StringBuilder encrypted = new StringBuilder();
```

because:

- `String` objects in Java are **immutable** (they cannot be modified).
- Every concatenation creates a new `String` object.
- `StringBuilder` is faster and uses less memory when building strings repeatedly.

---

# Step 4: Convert the String into Characters

```java
message.toCharArray()
```

The string

```
JAVA
```

becomes an array of characters:

```
['J', 'A', 'V', 'A']
```

The enhanced for-loop processes one character at a time.

```java
for (char ch : message.toCharArray())
```

Iterations:

| Iteration | Character |
|-----------|-----------|
| 1 | J |
| 2 | A |
| 3 | V |
| 4 | A |

---

# Step 5: Encrypt Each Character

Inside the loop:

```java
encrypted.append((char)(ch ^ key));
```

Each character is XORed with the secret key.

## First Character

Character:

```
J
```

ASCII Values

| Character | ASCII |
|-----------|------:|
| J | 74 |
| K | 75 |

Binary Representation

```
J

01001010

K

01001011
```

Perform XOR

```
01001010

01001011

--------

00000001
```

Result:

```
1
```

ASCII value `1` is a control character (not printable).

This encrypted character is stored in `encrypted`.

---

## Second Character

Character:

```
A
```

ASCII:

| Character | ASCII |
|-----------|------:|
| A | 65 |
| K | 75 |

Binary:

```
01000001

01001011

--------

00001010
```

Result:

```
10
```

Stored in the encrypted string.

---

## Third Character

Character:

```
V
```

Binary:

```
01010110

01001011

--------

00011101
```

Result:

```
29
```

Stored.

---

## Fourth Character

Character:

```
A
```

Again:

```
01000001

01001011

--------

00001010
```

Result:

```
10
```

Stored.

---

# Step 6: Encrypted Message

After all characters are processed, the encrypted data looks similar to:

```
[1][10][29][10]
```

These values correspond to non-printable ASCII characters, so your console may display unreadable symbols.

Example output:

```
Encrypted: ☺□▲...
```

or

```
Encrypted:


```

The exact appearance depends on your operating system, console, and font.

---

# Why Does the Encrypted Message Look Strange?

XOR does not guarantee printable characters.

For example:

```
74 ^ 75 = 1
```

ASCII value `1` is a control character, not a visible letter.

This is expected behavior.

---

# Step 7: Prepare for Decryption

Create another `StringBuilder`.

```java
StringBuilder decrypted = new StringBuilder();
```

Initially:

```
Decrypted = ""
```

---

# Step 8: Read Each Encrypted Character

```java
for (char ch : encrypted.toString().toCharArray())
```

Each encrypted character is read one by one.

Example values:

```
1

10

29

10
```

---

# Step 9: Decrypt Using the Same Key

Inside the loop:

```java
decrypted.append((char)(ch ^ key));
```

The same XOR operation is performed again.

### First Character

Encrypted value:

```
1
```

Key:

```
75
```

Binary:

```
00000001

01001011

--------

01001010
```

Result:

```
74
```

ASCII value `74` is:

```
J
```

The original character is restored.

---

### Second Character

```
10 ^ 75 = 65
```

ASCII:

```
A
```

---

### Third Character

```
29 ^ 75 = 86
```

ASCII:

```
V
```

---

### Fourth Character

```
10 ^ 75 = 65
```

ASCII:

```
A
```

The original message has been fully recovered.

---

# Program Output

```
Encrypted: ☺□▲...

Decrypted: JAVA
```

> The encrypted text may appear differently depending on your console because it contains non-printable characters.

---

# Why Does XOR Work?

XOR has a unique mathematical property:

```
A ^ B ^ B = A
```

Let's break it down:

1. Original character is XORed with the key.

```
Original ^ Key = Encrypted
```

2. Encrypted character is XORed with the same key again.

```
Encrypted ^ Key = Original
```

Because:

```
Key ^ Key = 0
```

and

```
Value ^ 0 = Value
```

Therefore:

```
A ^ B ^ B

↓

A ^ 0

↓

A
```

This is why the same key can both encrypt and decrypt the message.

---

# Flow Diagram

```
Original Message

JAVA

      │

      ▼

Convert into Characters

J A V A

      │

      ▼

XOR Every Character with 'K'

      │

      ▼

Encrypted Characters

      │

      ▼

Store in StringBuilder

      │

      ▼

Transmit / Save

      │

      ▼

Read Encrypted Characters

      │

      ▼

XOR Again with the Same Key

      │

      ▼

Original Message Restored

JAVA
```

---

# Real-World Applications

Although this exact technique is not used for secure communication, XOR is commonly used in:

- Learning cryptography
- Data obfuscation
- Embedded systems
- Network protocols
- Error detection and checksums
- Stream ciphers (as one component of stronger algorithms)

---

# Advantages

- Simple to understand.
- Fast execution.
- Easy to implement.
- Demonstrates how encryption and decryption work.
- Excellent for learning bitwise operations.

---

# Limitations

- Not secure for real-world encryption.
- Easy to break if the key is discovered.
- Produces non-printable characters.
- Should never be used to protect sensitive information.

---

# Interview Questions

## Why can XOR both encrypt and decrypt data?

Because XOR is its own inverse.

```
A ^ B ^ B = A
```

Applying the same key twice restores the original value.

---

## Why does the encrypted output contain strange characters?

Because XOR produces binary values that may correspond to non-printable ASCII characters.

---

## Why is `StringBuilder` used?

Because `StringBuilder` is mutable and more efficient than repeatedly concatenating immutable `String` 
objects inside a loop.

---

# Summary

This example demonstrates one of the most interesting properties of the **Bitwise XOR (`^`) operator**.

### Key Points

- XOR can encrypt data using a secret key.
- The same key can decrypt the data.
- XOR is its own inverse (`A ^ B ^ B = A`).
- `StringBuilder` efficiently stores encrypted and decrypted characters.
- This example is ideal for learning bitwise operations, but modern applications should use secure encryption 
algorithms such as AES or RSA.