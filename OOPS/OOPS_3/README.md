# OOPS 3 — Inheritance & Polymorphism

Examples and exercises covering single, multilevel, and hierarchical inheritance, method overriding/hiding, and basic polymorphism.

## Key Packages
- `p1_boxInheritance/`: `zBox`, `zBoxWeight`, `zBoxPrice`, `zBoxColor`, `zmain_box` — multilevel `Box` inheritance chain.
- `p2_inheritance/`: `Animal1`, `LandVehicle`, `SolarSystem`, `Vehicle1` - `Vehicle4` — single, multilevel, hierarchical, and multi-interface inheritance examples.
- `p3_polymorphism/`: `Numbers`, `ObjectPrint`, `Shapes` — overloading, overriding, polymorphism, and custom `toString()`.

## Practice Questions (`QUESTIONS/`)
- `Q1_SuperOverride.java`: Overriding `Animal.sound()` in `Dog` using `super.sound()`.
- `Q2_MethodOverloading.java`: Overloading `add` for `int` and `double`.
- `Q3_RuntimePoly.java`: Runtime polymorphism with `Shape s = new Circle()`.
- `Q4_MethodHiding.java`: Static method hiding (`Parent.hello()` vs `Child.hello()`).
- `Q5_EncapsulationAge.java`: Basic encapsulation with `private age` validation in `setAge()`.

## Notes
- `static` methods cannot be overridden — they get hidden instead (`Q4_MethodHiding.java`).
