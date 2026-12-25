# OOPS 5 — Abstract Classes, Interfaces & Encapsulation

Examples and practice covering abstract classes, interfaces, composition, nested interfaces, and basic encapsulation.

## Key Packages
- `p1_abstractDemo/`: `Parent`, `Son`, `Daughter`, `Main` — abstract methods, normal methods, constructors, and `static` methods in abstract classes.
- `p2_interfaces/`: `Engine`, `Brake`, `Media`, `Car`, `PowerEngine`, `ElectricEngine`, `CDPlayer`, `NiceCar`, `main` — multiple interfaces and composition.
- `p3_extendDemo/`: `A`, `B`, `main` — `static` and `default` methods in interfaces.
- `p4_nested/`: `N`, `Main` — nested interface (`N.NestedInterface`) implementation.
- `p5_encapsulation/`: `zProgrammar` — `private` field access via getters and setters.

## Practice Questions (`QUESTIONS/`)
- `Q1_AbsClass.java`: Abstract `Shape` and `Circle` overriding `area()` and `describe()`.
- `Q2_AbsConstructor.java`: Abstract `Vehicle` constructor called via `super(...)` from `Car`.
- `Q3_IntArray.java`: Polymorphism with a `Flyable[]` array holding `Bird` and `Plane`.
- `Q4_IntStaticMtd.java`: Calling a `static` method directly on an interface (`Flyable.version()`).
- `Q5_MultiInheritance.java`: Class `C` implementing two interfaces (`A` and `B`).
