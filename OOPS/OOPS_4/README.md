# OOPS 4 — Access Modifiers, Object Methods & Polymorphism

Practice covering encapsulation, method overloading/overriding, `Object` methods (`equals`, `hashCode`, `getClass`), and abstraction.

## Key Packages
- `p1_accessControl/`: `A.java` — `private` access modifier with getter/setter and `Singleton` example.
- `p2_polymorphism/`: `Helper.java`, `Parent.java`, `Person.java` — compile-time overloading and runtime overriding demos.

## Practice Questions (`QUESTIONS/`)
- `Q1_AccessModifiers.java`: `Person` with `private name` (getter) and `public city`.
- `Q2_EqualsOverride.java`: Overriding `equals(Object)` in `Point` (`equals` vs `==`).
- `Q3_EqualsHashCode.java`: Overriding both `equals` and `hashCode` so `Point` works properly in `HashSet`.
- `Q4_InstanceOfCheck.java`: Runtime type check using `instanceof`.
- `Q5_RuntimeClass.java`: Checking runtime class name with `getClass().getSimpleName()`.
- `Q6_AbstractShape.java`: Abstract `Shape` class implemented by `Circle`.

## Notes
- Whenever overriding `equals()`, override `hashCode()` too (`Q3_EqualsHashCode.java`).
