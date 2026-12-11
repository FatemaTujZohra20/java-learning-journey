# Pattern Matching for Switch — Practices (Java 21)

This folder has 30 small practice programs about **pattern matching for switch** in Java 21.
They start with simple type patterns and end with real-life examples. Each file has one
`main` method we can run on its own.

All examples use only features that are final in Java 21: type patterns, record patterns,
guards with `when`, `case null`, sealed types and qualified enum constants.
No preview features are used.

## How Each File Is Organized
Every file starts with a comment block that has:
- **CONCEPT** — the idea, explained in simple words
- **RULES TO REMEMBER** — short rules that are easy to forget (good for exams)
- **EXPECTED OUTPUT** — the exact lines `main()` prints

Helper types (records, sealed interfaces, enums) are nested inside each class, so names
like `Shape` or `Point` never clash between files.

## Files Overview

### Basics
| File Name | Description |
|----------|-------------|
| P01TypeOfObjectFinder.java | Type patterns on `Object`; `default` is required |
| P02NullHandlingSwitch.java | `case null`, `case null, default`, NPE without `case null` |
| P03NumberSignChecker.java | Guards with `when` (positive / negative / zero) |
| P04StringLengthClassifier.java | Guards on a `String` selector; `case String s` covers every value |

### Sealed Types and Record Patterns
| File Name | Description |
|----------|-------------|
| P05ShapeAreaCalculator.java | Sealed interface + records, exhaustive switch without `default` |
| P06PointQuadrantFinder.java | Record pattern `Point(int x, int y)` with guards |
| P07LineDescriber.java | Nested record patterns `Line(Point(...), Point(...))` |
| P08RectangleInfoWithVar.java | `var` inside record patterns; switch statement form |
| P09TollBoothCalculator.java | Sealed types + guards for pricing |

### Rules and Special Cases
| File Name | Description |
|----------|-------------|
| P10CaseOrderRules.java | Dominance: specific cases before general ones |
| P11TrafficSignalAction.java | Enum switches; qualified constant `case Signal.RED` on `Object` |
| P12PaymentProcessor.java | Sealed payments with record patterns and guards |
| P13AnimalSoundMaker.java | Sealed abstract class with final subclasses |
| P14InputProcessorWithYield.java | Block bodies with `yield` |
| P15NumberTypeFormatter.java | `Number` subtypes; why a catch-all case is needed |
| P16ArrayTypeChecker.java | Type patterns on arrays `int[]`, `String[]` |
| P17CollectionTypeChecker.java | `List<?>`, `Set<?>`, `Map<?, ?>` and type erasure |

### Going Deeper
| File Name | Description |
|----------|-------------|
| P18ExpressionEvaluator.java | Recursive evaluator with sealed `Expr` records |
| P19NotificationSender.java | Record patterns with several components and guards |
| P20IfInstanceofVsSwitch.java | `instanceof` chain vs pattern switch |
| P21NonSealedSubclassSwitch.java | `sealed` / `final` / `non-sealed` and exhaustiveness |
| P22GenericRecordPattern.java | Generic record `Box<T>` in patterns |
| P23PairTypeMatcher.java | Type patterns inside record components |
| P24ComplexGuardConditions.java | Guards with `&&`, `\|\|` and method calls |
| P25ColonFormPatternSwitch.java | Colon form `case String s:` with `break`; no fall-through into patterns |
| P26PatternVariableScope.java | Where a pattern variable can and cannot be used |
| P27ExhaustivenessErrors.java | Non-exhaustive switches that fail to compile, and their fixes |
| P28SwitchStatementVsExpression.java | Statement vs expression and when each must be exhaustive |

### Real-Life Examples
| File Name | Description |
|----------|-------------|
| P29ShoppingCartPricing.java | Sealed cart items, discounts with guards, total price |
| P30TemperatureAdvisor.java | Sensor readings with guards and `case null` for missing data |

## How to Run
Each file is self-contained, so from the project root we can run it straight from source
(Java 11+ compiles it in memory, no `.class` files are left behind):

```bash
java src/day03_conditionals/switchlearning/practices/P01TypeOfObjectFinder.java
```

In IntelliJ IDEA we can simply open a file and run its `main` method.

## Key Takeaways
- A type pattern checks the type and casts in one step: `case String s`
- `default` does **not** match `null`; only `case null` does
- Guards (`when`) refine a case but never make a switch exhaustive on their own
- Specific cases must come before general ones (dominance)
- A switch over a sealed type needs no `default` when every subtype is covered
- Record patterns take a record apart: `case Point(int x, int y)`
- Pattern switches (statements too) must cover every possible value
- Falling through into a case with a pattern variable is a compile error
