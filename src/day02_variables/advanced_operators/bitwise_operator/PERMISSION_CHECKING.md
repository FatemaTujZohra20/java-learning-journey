# Permission Checking Using Bitwise Operators in Java

## Overview

This example demonstrates a **real-world use of bitwise operators (`|` and `&`)** to manage user permissions efficiently.

This technique is widely used in:

- Operating Systems
- File Systems
- Databases
- Cloud Platforms (AWS IAM, Azure, GCP)
- Network Security
- Web Applications

Instead of storing multiple boolean variables for each permission, we can store all permissions inside 
a **single integer**, making the program more memory-efficient and faster.

---

# Java Example

```java
public class PermissionCheck {

    public static void main(String[] args) {

        int READ = 1;
        int WRITE = 2;
        int EXECUTE = 4;

        int userPermission = READ | EXECUTE;

        if ((userPermission & EXECUTE) != 0) {
            System.out.println("Execute Permission Granted");
        } else {
            System.out.println("Permission Denied");
        }
    }
}
```

---

# Real-Life Scenario

Imagine you're building a **File Management System**.

A user may have permissions such as:

- 📖 Read a file
- ✏️ Write to a file
- ▶️ Execute a file

A beginner might store permissions like this:

```java
boolean canRead = true;
boolean canWrite = false;
boolean canExecute = true;
```

While this works, it requires one variable for every permission.

A better solution is to store all permissions in **one integer** using **bitwise operators**.

---

# Step 1: Assign Binary Values

Each permission is assigned a **power of two**.

```java
int READ = 1;
int WRITE = 2;
int EXECUTE = 4;
```

These values in binary are:

| Permission | Decimal | Binary |
|------------|---------|--------|
| READ | 1 | `001` |
| WRITE | 2 | `010` |
| EXECUTE | 4 | `100` |

Each permission occupies its own unique bit.

```
READ      = 001
WRITE     = 010
EXECUTE   = 100
```

This is why permissions do not overlap.

---

# Step 2: Combine Permissions Using OR (`|`)

```java
int userPermission = READ | EXECUTE;
```

The **Bitwise OR (`|`)** operator combines multiple permissions into one value.

### Binary Calculation

```
READ

001

EXECUTE

100

OR
-------
101
```

Binary `101` equals **5** in decimal.

Therefore,

```java
userPermission = 5;
```

The user now has:

- ✅ Read
- ❌ Write
- ✅ Execute

---

# Why Use the OR Operator?

The OR operator turns bits **ON**.

Truth Table

| A | B | A \| B |
|---|---|---------|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Because it enables bits, it is ideal for **adding permissions**.

---

# Step 3: Check a Permission Using AND (`&`)

To check whether the user has Execute permission:

```java
(userPermission & EXECUTE)
```

Current permissions:

```
userPermission = 5

Binary

101
```

Execute permission:

```
100
```

Perform the AND operation:

```
101

100

---

100
```

The result is:

```
100 = 4
```

Since the result is **not zero**, the Execute permission exists.

The condition

```java
(userPermission & EXECUTE) != 0
```

evaluates to

```java
true
```

Therefore, the output is:

```
Execute Permission Granted
```

---

# What Happens If the User Doesn't Have Execute Permission?

Suppose the user only has Read permission.

```java
int userPermission = READ;
```

Binary:

```
001
```

Now check Execute permission:

```
001

100

---

000
```

Result:

```
0
```

Now the condition becomes

```java
(userPermission & EXECUTE) != 0
```

which evaluates to

```java
false
```

Output:

```
Permission Denied
```

---

# Why Use the AND Operator?

The AND operator is used to **check whether a specific bit is enabled**.

Truth Table

| A | B | A & B |
|---|---|--------|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

If the permission exists, the result will be **non-zero**.

If the permission does not exist, the result will be **0**.

---

# Visual Representation

## Available Permissions

```
READ      = 001
WRITE     = 010
EXECUTE   = 100
```

---

## User Permissions

```
READ      = 001
EXECUTE   = 100
----------------
OR Result = 101
```

---

## Checking Execute Permission

```
User Permission = 101
EXECUTE         = 100
----------------------
AND Result      = 100
```

Since the result is not zero,

```
Execute Permission Granted
```

---

# Why Are Permissions Powers of Two?

Permissions are assigned values like:

| Permission | Decimal | Binary |
|------------|---------|--------|
| READ | 1 | `000001` |
| WRITE | 2 | `000010` |
| EXECUTE | 4 | `000100` |
| DELETE | 8 | `001000` |
| SHARE | 16 | `010000` |
| DOWNLOAD | 32 | `100000` |

Using powers of two ensures that **each permission occupies a unique bit**.

This allows multiple permissions to be stored in a single integer without overlapping.

---

# Real-World Applications

Bitwise permission management is commonly used in:

- Linux file permissions
- Windows file permissions
- Database user roles
- Cloud Identity and Access Management (IAM)
- Network protocol flags
- Game development
- Embedded systems
- Device drivers

---

# Advantages

- Uses less memory
- Faster permission checks
- Easy to combine multiple permissions
- Scales efficiently as more permissions are added
- Common technique in system-level programming

---

# Interview Question

### Why are permissions usually represented as 1, 2, 4, 8, 16 instead of 1, 2, 3, 4?

**Answer:**

Each value is a **power of two**, meaning only one bit is set in its binary representation.

This allows:

- Multiple permissions to be combined using the **OR (`|`)** operator.
- Individual permissions to be checked using the **AND (`&`)** operator.
- Efficient storage of many permissions in a single integer.

---

# Key Takeaways

- **Bitwise OR (`|`)** is used to combine or enable permissions.
- **Bitwise AND (`&`)** is used to check whether a specific permission exists.
- Each permission should be assigned a unique **power of two**.
- This approach is memory-efficient, fast, and widely used in professional software development.

Understanding this pattern will help you recognize how permission systems work in operating systems, databases, 
cloud platforms, and enterprise Java applications.