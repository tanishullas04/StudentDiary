# Student Management System

A Java Swing-based desktop application for student management with features including login authentication, attendance tracking, to-do list management, and upcoming events calendar.

## Features

- **Secure Login System**: Student authentication using registration number and password
- **Attendance Management**: Track and view attendance records
- **To-Do List**: Create, manage, and track personal tasks
- **Upcoming Events**: View and manage upcoming academic events
- **User-Friendly GUI**: Clean and intuitive Swing-based interface
- **Database Integration**: MySQL database for secure data storage

## Screenshots

The application includes a custom background and logo integration for branding.

## Prerequisites

Before running this application, make sure you have the following installed:

- **Java Development Kit (JDK)** 8 or higher
- **MySQL Server** 5.7 or higher
- **MySQL JDBC Driver** (mysql-connector-java)

## Database Setup

1. Install MySQL Server on your system
2. Create a database named `project`:
   ```sql
   CREATE DATABASE project;
   ```

3. Create the required tables:
   ```sql
   USE project;
   
   CREATE TABLE student (
       Reg_no INT PRIMARY KEY,
       password VARCHAR(255) NOT NULL,
       -- Add other student fields as needed
   );
   ```

4. Update the database connection details in `Login.java`:
   ```java
   Connection con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/project",
       "your_username", 
       "your_password"
   );
   ```

## Installation

1. Clone this repository:
   ```bash
   git clone https://github.com/yourusername/student-management-system.git
   cd student-management-system
   ```

2. Update file paths in the source code:
   - Update image paths in `Login.java`, `Option.java`, and `ToDoList.java`
   - Change paths from `/Users/tanishullas/Desktop/project/` to your actual project directory

3. Compile the Java files:
   ```bash
   cd Javaproject
   javac -cp ".:mysql-connector-java.jar" project/*.java
   ```

4. Run the application:
   ```bash
   java -cp ".:mysql-connector-java.jar" project.Project
   ```

## Project Structure

```
Javaproject/
├── project/
│   ├── Project.java          # Main class - entry point
│   ├── Login.java           # Login authentication
│   ├── Option.java          # Main menu/options screen
│   ├── Attendance.java      # Attendance management
│   ├── ToDoList.java        # Task management
│   └── UpcomingEvents.java  # Events calendar
├── Background.jpg           # Application background image
├── icon.png                # User icon
├── logo.png                # Main logo
├── logo1.png               # Secondary logo
└── README.md               # This file
```

## Usage

1. **Login**: 
   - Enter your registration number and password
   - Click Submit to authenticate

2. **Main Menu**:
   - Choose from three options: Attendance, To-do List, or Upcoming Events
   - Select your desired option and proceed

3. **Features**:
   - **Attendance**: View and manage your attendance records
   - **To-Do List**: Add, view, and manage personal tasks
   - **Upcoming Events**: Check upcoming academic events

## Configuration

### Database Configuration
Update the database connection parameters in `Login.java`:
- Host: `localhost:3306`
- Database: `project`
- Username: Update with your MySQL username
- Password: Update with your MySQL password

### Image Paths
Update the image file paths in the following files to match your directory structure:
- `Login.java`
- `Option.java` 
- `ToDoList.java`

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## Known Issues

- Image paths are hardcoded and need to be updated for different systems
- Database credentials are hardcoded in the source code (should be externalized)
- Application uses deprecated MySQL JDBC driver

## Future Enhancements

- [ ] Externalize database configuration
- [ ] Add password encryption
- [ ] Implement proper error handling
- [ ] Add data validation
- [ ] Create responsive UI design
- [ ] Add export functionality for reports
- [ ] Implement role-based access control

## Technologies Used

- **Java Swing** - GUI framework
- **MySQL** - Database management
- **JDBC** - Database connectivity
- **AWT** - Graphics and event handling

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Contact

For questions or support, please contact [your-email@example.com]

## Acknowledgments

- Christ University for the logo and branding
- Java Swing documentation and community
- MySQL documentation