# ✅Java OOPs Learning Roadmap

> Tip: Tick the boxes as you progress. Use ⏳ for “In Progress” and ✅ for “Completed”.
> 

---

## 1) Classes & Objects

**Status:** ⏳ / ✅

- [x]  Understand class vs object, fields vs methods
- [x]  Create a simple `Student` class and instantiate objects
- [x]  Access members with the dot operator; learn reference semantics (objects live on heap)
- [x]  Override `toString()` for readable prints
- [x]  Mini‑task: Build `Point(x,y)` with `distanceTo(Point p)`; test in `main`

---

## 2) Constructors

**Status:** ⏳ / ✅

- [x]  Difference: default constructor (no‑arg) vs parameterized constructors
- [x]  Use `this` to resolve shadowing (`this.name = name`)
- [x]  Constructor chaining with `this()`
- [x]  Understand implicit `super()` call and order of initialization
- [x]  Create immutable class with `final` fields and only getters
- [x]  Mini‑task: Add overloaded constructors to `Student` (id only, id+name)

---

## 3) Encapsulation & Access Modifiers

**Status:** ⏳ / ✅

- [x]  Make fields `private`; expose via getters/setters
- [x]  Learn `public`, `private`, `protected`, **default** (package‑private)
- [x]  Validate input inside setters (e.g., non‑negative balance)
- [x]  Understand access across packages and subclasses (`protected`)
- [x]  Defensive copying for mutable fields (e.g., `Date` → use `LocalDate` or copy)
- [x]  Mini‑task: Refactor `Account` with `private` balance + validations

---

## 4) Static Members

**Status:** ⏳ / ✅

- [x]  `static` fields (class‑level) vs instance fields
- [x]  `static` methods and when to use them (utility/Factory)
- [x]  `static final` constants (e.g., `PI`)
- [x]  Static initialization block & initialization order
- [x]  Mini‑task: `Counter` class that counts instances created

---

## 5) Inheritance (`extends`, `super`)

**Status:** ⏳ / ✅

- [x]  Create a base class (`Vehicle`) and derived class (`Car`)
- [x]  Override methods and use `@Override`
- [x]  Call parent constructor/method with `super(...)` / `super.method()`
- [x]  Learn `protected` access implications
- [ ]  Understand **IS‑A** vs **HAS‑A**; prefer composition where sensible
- [ ]  Upcasting/downcasting basics; use `instanceof` safely
- [ ]  Mini‑task: `Shape` → `Rectangle`, `Circle`; shared `area()` contract

---

## 6) Polymorphism (overload vs override)

**Status:** ⏳ / ✅

- [x]  Method **overloading** (same name, different params)
- [x]  Method **overriding** (runtime polymorphism; dynamic dispatch)
- [x]  Call methods through a base reference pointing to a derived object
- [x]  Understand why fields don’t polymorphically dispatch
- [ ]  Mini‑task: `Printer.print(int)`, `print(String)`, `print(Object)`; observe resolution

---

## 7) Abstraction (abstract classes & interfaces)

**Status:** ⏳ / ✅

- [x]  Define **abstract classes** and abstract methods
- [x]  Implement **interfaces**; multiple interface inheritance
- [ ]  Interface **default** and **static** methods (Java 8+)
- [ ]  Use functional interfaces with lambdas (`Runnable`, `Comparator`)
- [ ]  Choose: abstract class vs interface (state vs contracts)
- [ ]  Mini‑task: Interface `Payable` with `pay()`; classes `Employee`, `Contractor`

---

## 8) Inner Classes

**Status:** ⏳ / ✅

- [ ]  Member inner class (non‑static)
- [ ]  **Static nested** class and when to prefer it
- [ ]  **Local** inner class (inside a method)
- [ ]  **Anonymous** inner class for one‑off implementations (e.g., listeners)
- [ ]  Access outer class members and `OuterClass.this`
- [ ]  Mini‑task: Use an anonymous class to create a one‑off `Comparator`

---

## 9) Packages

**Status:** ⏳ / ✅

- [ ]  Create packages and map them to folder structure (`com.example.app`)
- [ ]  Use `package` and `import` statements correctly
- [ ]  File naming rule: one `public` class per file, filename = class name
- [ ]  Access rules across packages (public vs default)
- [ ]  (Optional) Build a small multi‑package project (e.g., `model`, `service`, `app`)

---

## 10) Advanced OOPs (final, Object class, composition)

**Status:** ⏳ / ✅

- [ ]  `final` for variables (constants), methods (no override), classes (no extend)
- [ ]  Override `equals()` and `hashCode()` correctly (contract awareness)
- [ ]  Override `toString()` for debugging/logging clarity
- [ ]  **Composition vs Aggregation vs Association** (design focus)
- [ ]  Understand `clone()` pitfalls; prefer copy constructors/static factories
- [ ]  (Optional) `record` classes for data carriers; `enum` for fixed sets
- [ ]  Mini‑task: Value object `Money(currency, amount)` with proper equality

---

## 📦 Capstone Practice (integrates multiple topics)

- [ ]  Build a **Banking mini‑app**:
    - [ ]  Packages: `model`, `service`, `app`
    - [ ]  Classes: `Account`, `Customer`, `Transaction`
    - [ ]  Use encapsulation (`private` fields + getters/setters)
    - [ ]  Apply inheritance or interfaces where apt (e.g., `SavingsAccount`, `CheckingAccount`)
    - [ ]  Use polymorphism to calculate fees/interest
    - [ ]  Add `toString()`, `equals()`, `hashCode()`
    - [ ]  Keep constants `public static final`
    - [ ]  Provide a CLI `main` to demo flows (deposit/withdraw/transfer)

---

## 🧭 How to Track

- Add a **Date**, **Time Spent**, and **Notes** line under each section in Notion.
- Mark **⏳** when you start; switch to **✅** when done; drop quick notes (issues, insights).

---

### Bonus Resources (add your links)

- [ ]  Oracle Java Tutorials – Classes & Objects
- [ ]  Effective Java (Joshua Bloch) – Chapters on Methods, Classes, Objects
- [ ]  Java Language Spec (for deep dives when stuck)