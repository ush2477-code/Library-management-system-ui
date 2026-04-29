# 📚 Library Management System

(Java Swing + JDBC + MySQL)

## 📌 Project Overview

The **Library Management System** is a desktop-based application designed to manage books and library operations efficiently. It is built using **Java Swing** for the graphical user interface, **JDBC** for database connectivity, and **MySQL** as the backend database.

This system allows librarians to perform essential operations such as adding books, issuing books, returning books, and viewing records in a simple and user-friendly interface.

---

## 🚀 Key Features

* 📖 Add new books to the library
* 📋 View all books with availability status
* 📤 Issue books to users
* 📥 Return issued books
* 📊 View issued book records
* 🔄 Automatic interface refresh after each action

---

## 🛠️ Tech Stack

* **Java (Swing)** → GUI development
* **JDBC** → Database connectivity
* **MySQL** → Data storage

---

## 📁 Project Structure

```
DBConnection.java   → Handles database connection  
Dashboard.java      → Main user interface  
AddBook.java        → Add new books  
ViewBooks.java      → Display all books  
IssueBook.java      → Issue books  
ViewIssued.java     → View issued books  
ReturnBook.java     → Return books  
Main.java           → Program entry point  
```

---

## 🗄️ Database Configuration

```sql
CREATE DATABASE library_db;
USE library_db;

CREATE TABLE books (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    author VARCHAR(100),
    status VARCHAR(20)
);

CREATE TABLE issued (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student VARCHAR(100),
    book_id INT,
    FOREIGN KEY (book_id) REFERENCES books(id)
);
```

---

## ▶️ How to Run the Project

1. Install and start MySQL server
2. Create the database using the SQL commands above
3. Add **MySQL Connector/J** to your Java project
4. Update database credentials in `DBConnection.java`
5. Compile and run `Main.java`

---

## 💾 Backup & Restore

### Export Database

```
mysqldump -u root -p library_db > library_db.sql
```

### Import Database

```
mysql -u root -p library_db < library_db.sql
```

---

## ⚠️ Important Notes

* Ensure MySQL server is running before executing the application
* Default username is `root` (update password if required)
* This project uses a simple UI for learning purposes

---

## 🎯 Future Improvements

* 📅 Add issue and return date tracking
* 💰 Implement fine calculation system
* 📊 Improve UI using JTable
* 🔐 Add login authentication system

---

## 👨‍💻 Author

Library Management System
Developed using Java Swing, JDBC, and MySQL
