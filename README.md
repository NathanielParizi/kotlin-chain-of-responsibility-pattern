# Chain of Responsibility in Kotlin

**Pattern type:** Behavioral (GoF).

Each support handler either resolves a ticket or delegates to the next handler.

## Design tradeoff

Reorder handlers without changing the caller. An overly broad early handler can hide later ones.

## Big O complexity

For h handlers with constant-cost criteria, worst-case time and recursive stack space are O(h).

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc ChainOfResponsibilityExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar ChainOfResponsibilityExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
Billing
```
