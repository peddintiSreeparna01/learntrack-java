**Design Notes - LearnTrack Project**

**1. Why ArrayList instead of Array?**

ArrayList is used instead of arrays because:

* It is dynamic in size (arrays are fixed)
* Easier to add/remove elements
* Provides built-in methods for manipulation
* More suitable for real-world applications where data size changes

---

**2. Where Static Members Were Used and Why**

Static members were used in the `IdGenerator` class:

* `studentIdCounter`
* `courseIdCounter`
* `enrollmentIdCounter`

Why?

* IDs need to be unique across the entire application
* Static ensures a single shared counter
* Avoids duplicate IDs

---

**3. Where Inheritance Was Used and Benefits**

Inheritance was used:

* `Person` → base class
* `Student` extends `Person`
* `Trainer` extends `Person`

### Benefits:

* Avoids code duplication (id, name, email reused)
* Promotes reusability
* Improves code organization
* Allows method overriding (e.g., `getDisplayName()`)

---

**4. Clean Code Practices Followed**

* Used meaningful method names:

    * `addStudent()`
    * `findStudentById()`
    * `updateStudent()`

* Methods are small and focused

* Separation of concerns:

    * Entity → Data
    * Service → Logic
    * UI → Input/Output

* Avoided unnecessary complexity

---

**5. Exception Handling Design**

* Created custom exception: `EntityNotFoundException`
* Used try-catch to:

    * Handle invalid inputs
    * Prevent application crashes
* Displayed user-friendly error messages

---

**Conclusion**

This project demonstrates strong understanding of:

* Core Java concepts
* OOP principles
* Clean code practices
* Basic application design
