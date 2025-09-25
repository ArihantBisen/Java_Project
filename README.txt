# 📘 Campus Course & Records Manager (CCRM)

## 📌 Project Overview
**Campus Course & Records Manager (CCRM)** is a console-based Java application designed to manage students, instructors, and courses in a simplified university setting.  

This project demonstrates:
- **Object-Oriented Programming (OOP)**
- **Enums & Builder Pattern**
- **Abstract Classes & Interfaces**
- **Singleton Pattern**
- **File I/O**
- **Exception Handling**
- **Interactive CLI Menus**

It is a **self-contained, single-file project** (`project.java`) meant for learning and small-scale use.

---

## ✨ Features
- Add and view student profiles.
- Add and view courses with credits and semesters.
- Compute GPA based on enrolled courses and grades.
- Instructor and course assignment support.
- Singleton-based configuration for data handling.

---

## 🏗️ Project Structure
project.java # Main application file (all classes are inside this file)
data/ # Automatically created folder (for file storage, if extended)
README.md # Project documentation



---

## 🛠️ Prerequisites
Make sure you have the following installed:
- [Java JDK 17 or above](https://www.oracle.com/java/technologies/javase-downloads.html)  
- [VS Code](https://code.visualstudio.com/) with Java extensions  
  - "Extension Pack for Java" (Microsoft) is recommended

Check installation:
```bash
java -version
javac -version



🚀 How to Run
1. Clone or Copy the Project
git clone <your-repo-link>
cd <project-folder>


Or if it’s a single file, just save it as project.java.

2. Compile the Code
javac project.java


This will generate a project.class file.

3. Run the Application
java project


You should see:

Welcome to Campus Course & Records Manager (CCRM)

--- MENU ---
1. Add Student
2. List Students
3. Add Course
4. List Courses
5. Exit

▶️ Running in VS Code

Open the folder containing project.java in VS Code.

Make sure the Java extension pack is installed.

Open project.java → You’ll see a Run/Debug button at the top right (▶).

Alternatively, use the VS Code terminal:

javac project.java
java project



📂 Example Usage
Enter choice: 1
Enter Student ID: S101
Enter Full Name: John Doe
Enter Email: john@example.com
Student added!

Enter choice: 2
Student: John Doe (S101)
Email: john@example.com | Active: true
Joined: 2025-09-25
Courses: 0 | GPA: 0.0

🔮 Future Improvements

Persistent data storage (save/load students & courses to files).

Instructor assignment for courses.

Student enrollment system with GPA calculation.

Improved menu navigation.

👨‍💻 Author

Arihant Bisen

📧 bisenarihant@gmail.com