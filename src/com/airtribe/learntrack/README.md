**LearnTrack - Student & Course Management System**

**Project Description**

LearnTrack is a console-based application built using Core Java to manage Students, Courses, and Enrollments.

It allows users to:

* Add and manage students
* Add and manage courses
* Enroll students into courses
* Update enrollment status

This project focuses on Java fundamentals such as OOP, collections, exception handling, and clean code practices.

---

**Technologies Used**

* Java (Core Java)
* IntelliJ IDEA
* ArrayList (for in-memory storage)

---

**How to Compile and Run**

**Using IntelliJ:**

1. Open the project in IntelliJ IDEA
2. Navigate to:

   ```
   src/com/airtribe/learntrack/ui/Main.java
   ```
3. Right-click → Run `Main.java`

---

**Using Terminal:**

1. Compile:

   ```
   javac com/airtribe/learntrack/ui/Main.java
   ```

2. Run:

   ```
   java com.airtribe.learntrack.ui.Main
   ```

---

**Features**

* Menu-driven console UI
* CRUD operations for Students and Courses
* Enrollment management
* Custom exception handling
* Clean layered architecture (Entity → Service → UI)

---

**Project Structure**

```
com.airtribe.learntrack
│
├── entity       → Student, Course, Enrollment, Person
├── service      → StudentService, CourseService, EnrollmentService
├── ui           → Main.java (menu-driven UI)
├── util         → IdGenerator
├── exception    → EntityNotFoundException
├── docs         → Documentation files
```

---

**Future Enhancements**

1.Add database support
2.Add GUI (JavaFX / Web UI)
3.Improve validation and input handling

**Final submission update**