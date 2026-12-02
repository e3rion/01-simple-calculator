# Simple Calculator

A console calculator for two whole numbers.

## Features

- Operators: `+`, `-`, `*`, `/` and `%`
- Division or modulo by zero shows an error instead of crashing
- An invalid operator is rejected and asked again
- Keeps running until you type `q`

## What I learned

- Reading input with `Scanner`, and checking it with `hasNextInt()`
- `while` and `do while` loops, `break` and `continue`
- `char` vs `String`, and comparing strings with `equals`

## How to run

Open this folder in IntelliJ IDEA (**File > Open**) and run `Test1.java` in `src`.

Or from a terminal in this folder:

```bash
javac -d out src/*.java
java -cp out Test1
```
