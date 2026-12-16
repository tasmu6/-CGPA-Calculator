# 🎓 CGPA Calculator

A Java-based desktop application that helps students calculate their Semester GPA (SGPA) and Cumulative GPA (CGPA) across multiple semesters.

## 📌 Project Overview

The CGPA Calculator is a GUI-based application developed using Java Swing. It allows students to enter their course details, credits, and grades to calculate their academic performance.

The application supports multiple semesters and automatically calculates SGPA and overall CGPA based on course credits and grade points.

## ✨ Features

- Student information input (Name and ID).
- Add courses with credit hours and grades.
- Support for 8 semesters.
- Automatic SGPA calculation.
- Automatic CGPA calculation across multiple semesters.
- Grade point conversion.
- Input validation for course credits.
- Clear All option to reset entered information.
- Dark-themed graphical user interface.

## 🛠️ Technologies Used

- Java
- Java Swing
- Java AWT

## 📂 Project Structure

```text
CGPA-Calculator/
│
├── src/
│   └── CGPACalculatorGUI.java
│
├── README.md
└── .gitignore
```

## ▶️ How to Run

### Prerequisites

- Java Development Kit (JDK 17 or later)

### Steps

1. Clone the repository:

```bash
git clone https://github.com/tasmu6/CGPA-Calculator.git
```

2. Navigate to the source directory:

```bash
cd CGPA-Calculator/src
```

3. Compile the Java file:

```bash
javac CGPACalculatorGUI.java
```

4. Run the application:

```bash
java CGPACalculatorGUI
```

## 🧮 Calculation Method

**SGPA Formula:**

SGPA = Total Quality Points / Total Semester Credits

**CGPA Formula:**

CGPA = Total Quality Points of All Semesters / Total Credits of All Semesters

## 📊 Grade Point Scale

| Grade | Grade Point |
|-------|-------------|
| A+    | 4.00        |
| A     | 3.75        |
| A-    | 3.50        |
| B+    | 3.25        |
| B     | 3.00        |
| B-    | 2.75        |
| C+    | 2.50        |
| C     | 2.25        |
| D     | 2.00        |
| F     | 0.00        |

## 👩‍💻 Developer

**Tasmia**

IT Student | Interested in AI Engineering, Robotics & Software Development.

GitHub: [@tasmu6](https://github.com/tasmu6)

---

⭐ If you find this project interesting, feel free to explore the repository!
