# 🎓 Student Management System

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com)
[![MySQL](https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com)
[![Swing](https://img.shields.io/badge/Swing-007396?style=for-the-badge&logo=java&logoColor=white)](https://docs.oracle.com/javase/tutorial/uiswing/)

A comprehensive Java Swing-based desktop application for student management with features including secure authentication, attendance tracking, task management, and event scheduling. Built with a modern GUI and MySQL database integration.

## 🌟 Features

- **🔐 Secure Authentication**: Student login system with registration number validation
- **📊 Attendance Management**: Track and monitor attendance records with visual feedback
- **📝 Task Management**: Create, update, and manage personal to-do lists
- **📅 Event Calendar**: View and manage upcoming academic events and deadlines
- **🎨 Modern UI**: Clean and intuitive Swing-based interface with custom branding
- **💾 Database Integration**: Secure MySQL database for reliable data persistence
- **🖼️ Custom Branding**: Integrated with institutional logos and background imagery

## 🚀 Demo

### Login Interface
- Secure student authentication system
- Custom background with institutional branding
- User-friendly input validation

### Main Dashboard
- Three primary modules: Attendance, To-Do List, and Upcoming Events
- Clean navigation with visual icons
- Responsive layout design

### Feature Modules
- **Attendance**: Visual attendance tracking with statistics
- **To-Do List**: Task management with priority levels
- **Events**: Calendar view of upcoming academic activities

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java Development Kit (JDK)** 8 or higher
- **MySQL Server** 5.7 or higher
- **MySQL JDBC Driver** (mysql-connector-java-8.0.x.jar)
- **Git** (for cloning the repository)

## 🛠️ Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/tanishullas04/StudentDiary.git
cd StudentDiary
```

### 2. Database Configuration

**Create Database:**
```sql
CREATE DATABASE project;
USE project;

-- Student table
CREATE TABLE student (
    Reg_no INT PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(15),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Attendance table
CREATE TABLE attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reg_no INT,
    date DATE,
    status ENUM('Present', 'Absent'),
    subject VARCHAR(50),
    FOREIGN KEY (reg_no) REFERENCES student(Reg_no)
);

-- Todo table
CREATE TABLE todo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    reg_no INT,
    task VARCHAR(255) NOT NULL,
    status ENUM('Pending', 'Completed') DEFAULT 'Pending',
    priority ENUM('High', 'Medium', 'Low') DEFAULT 'Medium',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (reg_no) REFERENCES student(Reg_no)
);

-- Events table
CREATE TABLE events (
    id INT AUTO_INCREMENT PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATE,
    event_time TIME,
    description TEXT,
    location VARCHAR(100)
);
```

**Sample Data:**
```sql
-- Insert sample student
INSERT INTO student (Reg_no, password, name, email) 
VALUES (12345, 'password123', 'John Doe', 'john.doe@example.com');

-- Insert sample events
INSERT INTO events (event_name, event_date, event_time, description, location) VALUES
('Mid-term Exams', '2024-03-15', '09:00:00', 'Mid-semester examinations', 'Exam Hall A'),
('Project Submission', '2024-03-20', '17:00:00', 'Final project submission deadline', 'Online Portal'),
('Career Fair', '2024-03-25', '10:00:00', 'Annual career fair and recruitment', 'Main Auditorium');
```

### 3. Configure Database Connection

Update database credentials in `project/Login.java`:
```java
// Update these values according to your MySQL setup
String url = "jdbc:mysql://localhost:3306/project";
String username = "your_mysql_username";
String password = "your_mysql_password";
```

### 4. Compile and Run

**Compile:**
```bash
cd project
javac -cp ".:../mysql-connector-java-8.0.33.jar" *.java
```

**Run:**
```bash
java -cp ".:../mysql-connector-java-8.0.33.jar" Project
```

## 📁 Project Structure

```
StudentDiary/
├── project/                 # Source code directory
│   ├── Project.java         # Main entry point
│   ├── Login.java          # Authentication module
│   ├── Option.java         # Main dashboard
│   ├── Attendance.java     # Attendance management
│   ├── ToDoList.java       # Task management
│   └── UpcomingEvents.java # Event scheduling
├── assets/                 # Image and resource files
│   ├── Background.jpg      # Application background
│   ├── icon.png           # User profile icon
│   ├── logo.png           # Primary logo
│   └── logo1.png          # Secondary logo
├── docs/                  # Documentation
├── mysql-connector-java.jar # JDBC driver
├── .gitignore             # Git ignore rules
└── README.md              # Project documentation
```

## 💻 Usage Guide

### Getting Started

1. **Launch Application**
   ```bash
   java -cp ".:mysql-connector-java.jar" project.Project
   ```

2. **Login Process**
   - Enter your registration number
   - Input your password
   - Click "Submit" to authenticate

3. **Dashboard Navigation**
   - Choose from three main modules
   - Click on desired feature to access functionality

### Feature Details

#### 📊 Attendance Module
- View attendance statistics
- Track daily attendance records
- Generate attendance reports
- Monitor attendance percentage

#### 📝 To-Do List Module
- Add new tasks with priority levels
- Mark tasks as complete
- Edit existing tasks
- Delete completed tasks
- Filter tasks by status

#### 📅 Upcoming Events Module
- View upcoming academic events
- Check event details and locations
- Set reminders for important dates
- Export event calendar

## ⚙️ Configuration

### Database Settings
Create a `config.properties` file for database configuration:
```properties
db.host=localhost
db.port=3306
db.name=project
db.username=your_username
db.password=your_password
```

### Image Paths
Update image file paths in source files to match your directory structure:
- `Login.java` - Background and logo paths
- `Option.java` - Icon and logo paths
- `ToDoList.java` - UI element paths

### Application Settings
- **Window Size**: 800x600 (adjustable in source code)
- **Database Pool**: Connection pooling for better performance
- **Session Management**: Automatic logout after inactivity

## 🧪 Testing

### Unit Tests
```bash
# Run unit tests (if test framework is set up)
java -cp ".:junit.jar:mysql-connector-java.jar" org.junit.runner.JUnitCore TestSuite
```

### Manual Testing
1. **Authentication Testing**
   - Valid credentials
   - Invalid credentials
   - Empty fields
   - SQL injection attempts

2. **Feature Testing**
   - Database CRUD operations
   - GUI responsiveness
   - Error handling
   - Data validation

## 🔧 Troubleshooting

### Common Issues

**Database Connection Failed**
- Verify MySQL server is running
- Check database credentials
- Ensure JDBC driver is in classpath

**Images Not Loading**
- Update file paths in source code
- Verify image files exist in specified locations
- Check file permissions

**Compilation Errors**
- Ensure JDK version compatibility
- Verify all dependencies are available
- Check Java classpath configuration

### Performance Optimization
- Use connection pooling
- Implement proper exception handling
- Add input validation
- Optimize database queries

## 🤝 Contributing

We welcome contributions! Please follow these steps:

1. **Fork the repository**
2. **Create a feature branch**
   ```bash
   git checkout -b feature/amazing-feature
   ```
3. **Commit your changes**
   ```bash
   git commit -m 'Add amazing feature'
   ```
4. **Push to the branch**
   ```bash
   git push origin feature/amazing-feature
   ```
5. **Open a Pull Request**

### Contribution Guidelines
- Follow Java coding standards
- Add appropriate documentation
- Include unit tests for new features
- Update README if needed

## 🐛 Known Issues

- [ ] Image paths are hardcoded (needs configuration file)
- [ ] Database credentials in source code (security concern)
- [ ] Limited error handling for network failures
- [ ] No data backup/restore functionality
- [ ] GUI not responsive for different screen sizes

## 🚀 Future Enhancements

- [ ] **Security Improvements**
  - Password encryption (BCrypt)
  - Session management
  - SQL injection prevention

- [ ] **Feature Additions**
  - Grade management system
  - Email notifications
  - Report generation (PDF/Excel)
  - Multi-language support

- [ ] **Technical Improvements**
  - Configuration file support
  - Logging framework integration
  - Unit test coverage
  - CI/CD pipeline

- [ ] **UI/UX Enhancements**
  - Modern look and feel
  - Responsive design
  - Dark/light theme toggle
  - Accessibility features

## 🛡️ Security Considerations

- **Password Storage**: Implement secure password hashing
- **SQL Injection**: Use prepared statements
- **Session Management**: Implement proper session timeout
- **Data Validation**: Validate all user inputs
- **Access Control**: Role-based permissions

## 📊 System Requirements

### Minimum Requirements
- **OS**: Windows 7/8/10, macOS 10.12+, Linux
- **RAM**: 512 MB
- **Storage**: 100 MB free space
- **Java**: JRE 8 or higher
- **Database**: MySQL 5.7 or higher

### Recommended Requirements
- **OS**: Windows 10, macOS 11+, Ubuntu 18.04+
- **RAM**: 2 GB
- **Storage**: 500 MB free space
- **Java**: JRE 11 or higher
- **Database**: MySQL 8.0 or higher

## 📖 Documentation

- [Installation Guide](docs/installation.md)
- [User Manual](docs/user-manual.md)
- [API Documentation](docs/api.md)
- [Development Guide](docs/development.md)

## 🏆 Technologies Used

- **Frontend**: Java Swing, AWT
- **Backend**: Core Java, JDBC
- **Database**: MySQL
- **Build Tool**: javac
- **Version Control**: Git

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2024 Tanishullas

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software...
```

## 👥 Authors & Contributors

- **Tanishullas** - *Initial work* - [@tanishullas04](https://github.com/tanishullas04)

See also the list of [contributors](https://github.com/tanishullas04/StudentDiary/contributors) who participated in this project.

## 📞 Support & Contact

- **Email**: tanishullas04@gmail.com
- **GitHub Issues**: [Report a bug](https://github.com/tanishullas04/StudentDiary/issues)
- **Documentation**: [Wiki](https://github.com/tanishullas04/StudentDiary/wiki)

## 🙏 Acknowledgments

- **Christ University** - For institutional branding and support
- **Java Community** - For comprehensive documentation and resources
- **MySQL Team** - For robust database management system
- **Open Source Contributors** - For inspiring collaborative development

## 📈 Project Statistics

- **Lines of Code**: ~1,500+
- **Files**: 6 Java classes
- **Database Tables**: 4 tables
- **Features**: 3 core modules
- **Dependencies**: MySQL JDBC Driver

---

⭐ **Star this repository if you find it helpful!**

*Built with ❤️ for students, by students*