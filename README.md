# Kata 1 – IntelliJ IDEA and basic Git workflow

## Goal

Build a small Java project in IntelliJ IDEA to get comfortable with the IDE (shortcuts, code generation, debugger and refactoring) and with the basic Git/GitHub workflow.

The project has a `Person` class that calculates a person's age from their birth date, and a `Main` class that prints it.

## How to build and run

1. Clone the repository and open the project folder in IntelliJ IDEA. It is a Maven project, so IntelliJ imports it automatically.
2. Make sure the project uses JDK 21 (File > Project Structure > Project > SDK).
3. Run the `Main` class (`src/main/java/software/ulpgc/katas/Main.java`) with the green Run button or `Shift + F10`. IntelliJ compiles the project before running it.

The age is printed in the console.

## Dependencies and JDK

- JDK 21
- Maven
- No external dependencies (only the Java standard library)

## Project structure

```
src/main/java/software/ulpgc/katas/
├── Person.java
└── Main.java
```

- **Person**: a record with two fields, `name` and `birthday`. Its `getAge()` method returns the age in years.
- **Main**: creates a `Person` and prints their age.

## Git workflow

- `master`: main branch, only receives finished work.
- `develop`: working branch where all the development was done.

Commits:

1. `First Commit` – project created
2. `Add Person` – `Person` and `Main` classes
3. `Refactorization class Person` – improvements to `Person`
4. `Refactor class Person into a record` – `Person` converted into a record
5. `Add README` – documentation

All commits were made on `develop` and pushed to GitHub. Then `develop` was merged into `master` and `master` was pushed.

## Clone and check

1. In IntelliJ IDEA, choose **Clone Repository** on the welcome screen (or File > New > Project from Version Control).
2. Paste the URL `https://github.com/Alvaro4351/Kata1.git` and choose a new, empty folder.
3. Trust the project and wait for Maven to load it.
4. Run `Main`.

The clone opens on `master` and prints the same result as the original project.

## Video

[Watch the video on YouTube](VIDEO_LINK)

## Kata repetitions

The kata was done three times. Each repetition has its own branch and starts from the same base commit (`First Commit`: `pom.xml`, `.gitignore` and an empty `Main`). The scope is the same every time: a domain class with private fields, a constructor, query methods and a derived value, plus a `Main` that runs it. Only the entity and the calculation change:

- `repeticion-1`: `Person`, calculates the age from the birth date. It started as a normal class and was refactored into a record. This is the final version and the one on `master`.
- `repeticion-2`: `Task`, calculates the remaining hours from the estimated hours and the hours already done.
- `repeticion-3`: `Student`, calculates the average of two exam grades.

## Verification

- **Run:** for a person born on 2 July 2004, the program prints `22`.
- **Debugger:** breakpoints in the constructor and in the age calculation, checking the field values and the number of days lived.
- **Refactoring:** after renaming methods (`Shift + F6`) and converting `Person` into a record, the output is still the same.
- **Clone:** the repository was cloned into a clean folder and it compiles and runs.

## IntelliJ shortcuts used

| Shortcut | Action |
|---|---|
| `Alt + 1` | Project view |
| `Alt + 0` | Commit window |
| `Alt + 9` | Git window |
| `Alt + ←/→` | Switch tabs |
| `Alt + ↑/↓` | Jump between methods |
| `Ctrl + ←/→` | Move word by word |
| `Alt + Shift + ↑/↓` | Move line up/down |
| `Alt + Insert` | Generate code |
| `Alt + Enter` | Quick fixes |
| `Shift + F6` | Rename |
| `Shift + F10` | Run |
| `Shift + F9` | Debug |
| `Ctrl + F8` | Toggle breakpoint |
| `F8` / `F7` | Step over / step into |
| `Ctrl + K` / `Ctrl + Shift + K` | Commit / Push |
