STUDENT MANAGEMENT SYSTEM - JAVA + JDBC + MYSQL
================================================

FEATURES
--------
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit

REQUIREMENTS
------------
- JDK 17 or later
- MySQL Server 8.0
- Visual Studio Code
- VS Code Extension Pack for Java
- MySQL Connector/J JAR

STEP 1 - OPEN PROJECT
--------------------
1. Extract this ZIP file.
2. Open VS Code.
3. Select File > Open Folder.
4. Select the extracted StudentManagementSystem folder.
5. Install "Extension Pack for Java" if VS Code asks.

STEP 2 - ADD MYSQL CONNECTOR
----------------------------
1. Find your downloaded MySQL Connector/J .jar file.
2. Copy that JAR file into this project's lib folder.
3. Do not extract the JAR file.

STEP 3 - CREATE DATABASE
------------------------
1. Open MySQL Workbench.
2. Connect to your local MySQL server.
3. Open database/student_management.sql.
4. Execute the complete SQL script.

STEP 4 - SET MYSQL PASSWORD
---------------------------
1. Open src/util/DBConnection.java.
2. Find:
   private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";
3. Replace YOUR_MYSQL_PASSWORD with your actual MySQL root password.
4. Keep the password inside double quotes.

Example:
private static final String PASSWORD = "root123";

STEP 5 - RUN
------------
1. In VS Code, wait for Java projects to finish loading.
2. Open src/Main.java.
3. Click the Run button above main(), OR open Run and Debug.
4. Choose "Run Student Management System".
5. Use the terminal menu to test Add, View, Search, Update and Delete.

IMPORTANT
---------
- MySQL Server must be running before you start the Java program.
- The database name and table name must remain student_management and students.
- Email must be unique.
- If you get "No suitable driver", the Connector/J JAR is missing or not detected.
- If you get "Access denied", check the MySQL username/password.
- If you get "Unknown database", run the SQL script first.
