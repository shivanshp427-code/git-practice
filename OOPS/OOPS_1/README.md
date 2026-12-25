# OOPS 1 — Classes & Objects Basics

First set of OOP notes and practice questions covering classes, objects, wrapper types, and constructor chaining.

## Classwork (`p1_basics/`)
- `WrapperFinalBasics.java`: Wrapper class (`Integer`), primitives, pass-by-value `swap` check, and `final` behavior.

## Practice Questions (`QUESTIONS/`)
- `Q1_StudentClass.java`: Basic `Student` class with constructor and `display()`.
- `Q2_ReferenceAlias.java`: Two reference variables pointing to the same object.
- `Q3_ThisChaining.java`: Constructor chaining using `this(...)`.
- `Q4_IntegerPool.java`: Integer caching (`==` vs `.equals()` for `5` vs `1000`).
- `Q5_ConstructorOverload.java`: Default and parameterized constructors in `box`.

## Notes
- Java passes primitive values by value, so swapping two `int` parameters inside a method does not swap the originals.
