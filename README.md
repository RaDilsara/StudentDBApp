# StudentDBApp

A simple Java console application to manage students (Add, View, Update, Delete) using MySQL.

---

## 📦 Setup Instructions

### 1. Create MySQL Database
Login to MySQL and run:

```sql
CREATE DATABASE studentdb1;
USE studentdb1;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    grade VARCHAR(10) NOT NULL
);
