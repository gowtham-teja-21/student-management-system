"# student-management-system" 
# 🎓 Student Management System (Java + JDBC + MySQL)

A console-based **Student Management System** built using **Java**, **JDBC**, and **MySQL**.  
This application allows users to manage student records through a simple, menu-driven interface.

---

## 📌 Features

### 🔐 User Section
- Create new student account  
- Login  
- View student details  
- Update student info  
- Delete student record  
- Logout  

### 🛠️ Admin Section
- Admin Login  
- View all student records  
- Search student by ID  
- Delete or update student  
- Logout  

### 💾 Database Integration
- Fully connected using **JDBC**
- MySQL database for storing records
- Proper exception handling

---

## 🏗️ Project Structure

```
student-management-system/
 └── studentmanagement/
      ├── src/
      │    └── studentmanagement/
      │         └── StudentManagement.java
      ├── bin/
      ├── lib/
      │    └── mysql-connector-j-8.3.0.jar
```

---

## 🛠️ Technologies Used
- **Java**
- **JDBC**
- **MySQL**
- **SQL Queries**
- **Eclipse IDE** (optional)

---

## 🛢️ Database Setup

### 1️⃣ Create Database
```sql
CREATE DATABASE studentmanagement;
```

### 2️⃣ Create Table (example)
```sql
CREATE TABLE students (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(50),
  age INT,
  course VARCHAR(50),
  city VARCHAR(50)
);
```

### 3️⃣ Update Database Credentials

```java
con = DriverManager.getConnection(
  "jdbc:mysql://localhost:3306/studentmanagement", "root", "root");
```

---

## ▶️ How to Run the Project

1. Clone the repo:
   ```bash
   git clone https://github.com/gowtham-teja-21/student-management-system.git
   ```

2. Import into an IDE (Eclipse/IntelliJ) or compile using command line.

3. Add JDBC Connector:
   - Included inside **/lib** folder  
   - Add to build path

4. Run main file:
   ```
   StudentManagement.java
   ```

---

## 📸 Output (Console)
- Menu-driven options
- CRUD operations
- Database integration messages

---

## 🤝 Contributing
Pull requests are welcome. If you'd like to make major changes, please open an issue first.

---

## 📄 License
This project is open-source and free to use.


