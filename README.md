# Smart Attendance Management System

<p align="center">
  <img src="assets/smart-attendance-showcase.jpg" alt="Illustrative Smart Attendance Management System showcase" width="100%" />
</p>

<p align="center"><em>Illustrative concept preview — the interface panels are generated mockups, not screenshots captured from the running application.</em></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Swing-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java Swing" />
  <img src="https://img.shields.io/badge/Database-MySQL-blue?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/IDE-NetBeans-1B6AC6?style=for-the-badge&logo=apache-netbeans-ide&logoColor=white" alt="NetBeans" />
  <img src="https://img.shields.io/badge/Status-Academic%20Project-success?style=for-the-badge" alt="Academic project" />
</p>

<p align="center">
  A desktop-based attendance management application built with Java Swing and MySQL, with QR-code support, camera integration, attendance records, and reporting tools.
</p>

---

## Overview

The **Smart Attendance Management System** is designed to make attendance recording and management more organized. It provides a graphical desktop interface for working with student information and attendance data, while using a MySQL database for storage.

The project was developed as a university final-year project using Java and Apache NetBeans.

## Features

- **Student management** – work with student records through the desktop interface.
- **QR-code support** – generate and use QR codes as part of the attendance workflow.
- **Camera integration** – webcam support for camera-based capture features.
- **Attendance tracking** – record and review student attendance.
- **Reports and charts** – visualize attendance information.
- **Excel export** – export data for reporting and record keeping.
- **Email functionality** – includes email-related functionality.
- **Desktop interface** – Java Swing interface with additional UI components.

> Note: Available functions may depend on the project configuration, database setup, and installed libraries.

## Built With

| Technology / Library | Purpose |
| --- | --- |
| Java | Main programming language |
| Java Swing | Desktop graphical user interface |
| MySQL | Database |
| XAMPP / MariaDB | Local database environment |
| Apache NetBeans | Development environment |
| ZXing | QR-code functionality |
| Sarxos Webcam Capture | Webcam integration |
| Gson | JSON processing |
| JFreeChart | Charts and data visualization |
| Apache POI | Excel file handling |
| FlatLaf | Swing look and feel |
| RSTableMetro | Table UI component |
| JavaMail | Email functionality |

## Project Structure

```text
Smart-Attendance-Management-System/
├── src/                 # Java source code and application resources
│   ├── dao/              # Database access
│   ├── forms/            # Application screens
│   ├── images/           # Image resources
│   └── qrCodes/          # QR-code resources
├── lib/                  # External libraries
├── nbproject/            # NetBeans project configuration
├── build.xml             # Ant build file
└── README.md
```

*Folder names may vary slightly depending on the current project version.*

## Getting Started

### Requirements

- JDK compatible with the project source code
- Apache NetBeans IDE
- XAMPP (or another MySQL/MariaDB server)
- Git (optional, for cloning)

### 1. Clone the repository

```bash
git clone https://github.com/shaimaabdulkadi/Smart-Attendance-Management-System.git
```

### 2. Open the project

1. Start Apache NetBeans.
2. Choose **File → Open Project**.
3. Select the cloned `Smart-Attendance-Management-System` folder.
4. Allow NetBeans to resolve or load the project libraries.

### 3. Configure the database

1. Start **MySQL** from the XAMPP Control Panel.
2. Check the database port configured in your XAMPP installation.
3. Open the database connection class in the `src/dao/` folder.
4. Confirm that the database name, port, username, and password match your local MySQL configuration.
5. Create or import the database and tables required by the application.

**Important:** This repository does not provide a verified database export in this README. The application needs its required database and tables to be set up before all database features will work.

### 4. Build and run

In NetBeans, right-click the project and select **Clean and Build**, then **Run**.

## Visual Preview

The showcase above is a generated concept illustration to communicate the project's intended features and layout. It is not a verified screenshot of the running Java application. Actual application screenshots can be added here as they become available.

## What I Learned

Building this project provided practical experience with:

- Java desktop application development
- Object-oriented programming
- Connecting a Java application to MySQL
- Working with QR-code and webcam libraries
- Displaying and exporting data
- Organizing a multi-form NetBeans project

## Future Improvements

- Add clearer setup instructions and a sample database script.
- Improve validation and error handling.
- Add role-based access for administrators and teachers.
- Expand attendance analytics and report filters.
- Add automated tests and deployment documentation.

## Author

**Shaima Abdulkadir Jama**

Computer Science graduate | Interested in software development, data, and technology.

- GitHub: [@shaimaabdulkadi](https://github.com/shaimaabdulkadi)

---

<p align="center">
  If you find this project interesting, feel free to explore the code and share suggestions.
</p>
