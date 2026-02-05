# Instruments project
Musical Instruments - Inheritance & Polymorphism

Educational Java project to practice **inheritance**, **polymorphism**, **abstract classes** and class loading (static blocks).

### Goal

- Understand inheritance and polymorphism
- Use an abstract base class
- Observe polymorphic behavior
- See when static blocks are executed

### Project Structure

```text
src/
├── Instrument.java           # abstract base class
├── WindInstrument.java
├── StringInstrument.java
├── PercussionInstrument.java
└── Main.java                 # demo + main method

```

## Classes

- `Instrument` → abstract class
    - Fields: `name`, `price`
    - Abstract method: `play()`

- `WindInstrument`     → "A wind instrument is playing"
- `StringInstrument`   → "A string instrument is playing"
- `PercussionInstrument` → "A percussion instrument is playing"

## Main

Creates one instance of each instrument and calls `play()` on them (demonstrating polymorphism).

## Class Loading & Static Blocks

Each class contains a static block:

```java
static {
    System.out.println("→ " + ClassName.class.getSimpleName() + " loaded");
}
```
