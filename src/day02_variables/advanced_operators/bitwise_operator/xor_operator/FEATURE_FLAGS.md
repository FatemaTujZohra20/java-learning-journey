# Feature Flags Using the XOR (`^`) Operator in Java

## Overview

A **Feature Flag** (also called a **Feature Toggle**) is a software development technique used to **enable or disable 
application features** without changing the source code.

Instead of creating multiple boolean variables for each feature, developers can store the status of multiple features 
in a **single integer** using **bitwise operators**.

This approach is called **Bit Masking** and is commonly used in:

- Web applications
- Mobile applications
- Game development
- Operating systems
- Embedded systems
- User permission management

In this example, we use the **XOR (`^`)** operator to **toggle** (turn ON or OFF) a feature.

---

# Problem Statement

Suppose we are developing an application's **Settings** page.

The application contains the following features:

- 🌙 Dark Mode
- 🔔 Notifications
- 💾 Auto Save
- 📍 Location

Each feature can be either **enabled** or **disabled**.

Instead of storing four separate boolean variables, we store all feature states inside one integer.

---

# Assign Feature Values

Each feature is assigned a **power of two**.

```java
final int DARK_MODE = 1;
final int NOTIFICATIONS = 2;
final int AUTO_SAVE = 4;
final int LOCATION = 8;
```

| Feature | Decimal | Binary |
|---------|--------:|:------:|
| Dark Mode | 1 | `0001` |
| Notifications | 2 | `0010` |
| Auto Save | 4 | `0100` |
| Location | 8 | `1000` |

Each feature occupies a unique bit, allowing multiple features to be combined without overlapping.

---

# Java Example

```java
public class FeatureFlags {

    public static void main(String[] args) {

        final int DARK_MODE = 1;
        final int NOTIFICATIONS = 2;
        final int AUTO_SAVE = 4;
        final int LOCATION = 8;

        int settings = 0;

        // Enable Dark Mode and Auto Save
        settings |= DARK_MODE;
        settings |= AUTO_SAVE;

        System.out.println("Current Settings: " + settings);

        // Disable Auto Save using XOR (only if enabled)
        if ((settings & AUTO_SAVE) != 0) {
            settings ^= AUTO_SAVE;
        }

        System.out.println("Updated Settings: " + settings);
    }
}
```

---

# Step-by-Step Explanation

## Step 1: Initialize Settings

Initially, no features are enabled.

```java
int settings = 0;
```

Binary representation:

```
0000
```

Meaning:

| Feature | Status |
|---------|--------|
| Dark Mode | ❌ OFF |
| Notifications | ❌ OFF |
| Auto Save | ❌ OFF |
| Location | ❌ OFF |

---

## Step 2: Enable Features

Enable **Dark Mode** and **Auto Save**.

```java
settings |= DARK_MODE;
settings |= AUTO_SAVE;
```

Binary calculation:

```
0000

0001

----

0001
```

Enable Auto Save:

```
0001

0100

----

0101
```

Current value:

```
0101
```

Decimal:

```
5
```

Enabled features:

- ✅ Dark Mode
- ✅ Auto Save

---

## Step 3: Display Current Settings

```java
System.out.println(settings);
```

Output:

```
5
```

Although the output is **5**, internally it represents:

```
0101
```

---

## Step 4: Check Whether Auto Save Is Enabled

```java
(settings & AUTO_SAVE) != 0
```

Binary calculation:

```
Settings

0101

AUTO_SAVE

0100

-----------

0100
```

Result:

```
4
```

Since the result is **not zero**, Auto Save is currently enabled.

---

## Step 5: Toggle Auto Save Using XOR

```java
settings ^= AUTO_SAVE;
```

This is equivalent to:

```java
settings = settings ^ AUTO_SAVE;
```

Binary calculation:

```
0101

0100

----

0001
```

Result:

```
0001
```

Decimal:

```
1
```

Only Dark Mode remains enabled.

---

# Program Output

```
Current Settings: 5
Updated Settings: 1
```

---

# Why Is XOR Used?

The XOR operator toggles bits.

Truth Table

| A | B | A ^ B |
|---|---|-------|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Important property:

```
Value ^ 1 → Flips the bit

Value ^ 0 → Leaves the bit unchanged
```

This makes XOR ideal for switching a feature between **ON** and **OFF**.

---

# Visual Representation

Initial Settings

```
0000
```

↓

Enable Dark Mode

```
0001
```

↓

Enable Auto Save

```
0101
```

↓

Toggle Auto Save

```
0001
```

Final Status

| Feature | Status |
|---------|--------|
| Dark Mode | ✅ ON |
| Notifications | ❌ OFF |
| Auto Save | ❌ OFF |
| Location | ❌ OFF |

---

# Real-World Applications

Feature flags are widely used in modern software development.

Examples include:

- Enable or disable Dark Mode
- Turn Notifications ON or OFF
- Enable Beta Features for selected users
- Activate Premium Features
- Roll out new features gradually
- A/B Testing
- Game settings (Music, Sound, Vibration)
- Mobile application preferences

---

# Advantages

- Stores multiple feature states in a single integer.
- Uses very little memory.
- Performs feature checks quickly.
- Easy to enable or toggle features.
- Common technique in enterprise and system-level software.

---

# Best Practice

Although XOR is excellent for **toggling** a feature, it is **not the preferred way to permanently disable** a feature.

For production code, disabling is usually done using:

```java
settings &= ~AUTO_SAVE;
```

This guarantees that the feature is turned **OFF**, regardless of its current state.

Use XOR (`^`) when you want to **switch** a feature between ON and OFF with the same operation.

---

# Summary

The **Feature Flags** technique allows multiple application settings to be stored efficiently using **bit masking**.

In this example:

- **OR (`|`)** enables features.
- **AND (`&`)** checks whether a feature is enabled.
- **XOR (`^`)** toggles a feature between ON and OFF.

Feature flags are widely used in modern Java applications to manage settings, permissions, and experimental features efficiently.