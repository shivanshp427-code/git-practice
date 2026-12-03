# Logic Builder — 50 Questions Practice

Completed all 50 core logic-building questions in Java before jumping deep into Arrays and OOPs. The main goal here was to stop rushing into code and first handle edge cases (`0`, negatives, `int` overflow, trailing spaces, and last-group updates) on paper.

---

## Topics Covered

1. **Number & Digit Logic (`1_basic.java` – `23_nPalindrome.java`)**
   - Digit extraction, sum/count of digits, reversing numbers, palindrome & Armstrong checks.
   - Prime checking (`O(sqrt(N))`), GCD (Euclidean algorithm), factorial, Fibonacci, and happy number (`q35`).
   - Edge-case heavy digit problems: second largest digit (`q37`), trailing zeros in `N!` without computing factorial (`q38`), digits to words keeping trailing zeros (`q39`), and longest consecutive digit run (`q40`).

2. **Patterns (`16_patterns.java`, `17_patterns.java`, `24`–`33`, `q48`)**
   - Number triangles, star pyramids, hollow squares/triangles, diamond (`q26`), Pascal-style/character patterns, and hollow diamond (`q48`).

3. **Optimization & Math Traps (`q34`, `q36`, `q41`–`q44`, `q49`, `q50`)**
   - Decimal to binary (`q34`) and `O(sqrt(N))` prime factorization (`q36`).
   - Overflow traps with `long`: N-th Fibonacci up to `N = 90` (`q41`), LCM using `(a / gcd) * b` (`q42`), and binary search floor `sqrt(N)` (`q44`).
   - Sieve of Eratosthenes up to `10^6` (`q43`), Pythagorean triples (`q49`), and integer to Roman without arrays (`q50`).

4. **String Logic Without Shortcuts (`q45`–`q47`)**
   - Two-pointer alphanumeric palindrome (`q45`), reversing words in a sentence without `split()` (`q46`), and run-length compression (`q47`).

---

## Key Takeaways
- Always check `int` overflow when multiplying or squaring (`long` saved `q41`, `q42`, `q44`).
- Handle edge inputs (`0`, `1`, single character, ties, and final iteration/group) separately instead of assuming happy paths.
- Keep helper methods separate from `main` for clean, reusable logic.