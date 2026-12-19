# Permission Manager — Bit Manipulation

## 📌 Overview

This project demonstrates how **bit manipulation** can be used to manage multiple user permissions using a single integer.

Instead of storing each permission separately, every permission is represented by one bit.

The program demonstrates how to:

* Enable permissions
* Check permissions
* Disable permissions
* Represent permissions using binary values

---

## 🎯 Real-Life Use Case

A backend authorization system may need to manage permissions such as:

* READ
* WRITE
* DELETE
* EXECUTE

Instead of using multiple boolean variables, we can store all permissions inside a single integer.

This technique is commonly known as **bit masking**.

---

## 🧠 Permission Representation

| Permission | Decimal | Binary |
| ---------- | ------: | -----: |
| READ       |       1 | `0001` |
| WRITE      |       2 | `0010` |
| DELETE     |       4 | `0100` |
| EXECUTE    |       8 | `1000` |

Each permission uses a different bit.

---

## 🔧 Bitwise Operations Used

### Enable a permission

```java
permissions |= READ;
```

OR sets the selected bit to `1`.

### Check a permission

```java
(permissions & WRITE) != 0
```

AND checks whether the selected bit is set.

### Disable a permission

```java
permissions &= ~WRITE;
```

`~` creates a mask where the selected permission bit is `0`, allowing AND to clear it.

---

## 💻 Concepts Practiced

* Bitwise OR `|`
* Bitwise AND `&`
* Bitwise NOT `~`
* Binary representation
* Bit masking
* Setting bits
* Checking bits
* Clearing bits
* Permission management
* Integer-based flags

---

## 🔑 Important Lesson

Bit manipulation allows multiple boolean-like states to be stored efficiently inside a single integer.

A useful mental model is:

```text
|   → Turn ON
&   → Check
& ~ → Turn OFF
```

---

## ⚠️ XOR Connection

This example does **not** primarily use XOR.

XOR could be used to **toggle** a permission:

```java
permissions ^= WRITE;
```

But XOR means:

```text
ON  → OFF
OFF → ON
```

Therefore, XOR is not the safest operation when the requirement specifically says **"disable this permission."**

For disabling, prefer:

```java
permissions &= ~WRITE;
```

---

## 🚀 Future Improvements

This project will be extended with methods such as:

```java
enablePermission()
disablePermission()
hasPermission()
togglePermission()
```

This would make the example closer to a real backend authorization component.
