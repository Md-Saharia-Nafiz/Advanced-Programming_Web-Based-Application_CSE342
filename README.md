BloodLink — Smart Blood Donation Management System Web Application

This project is the Java web version of your previously provided Python + PySide6 + SQLite desktop version of BloodLink. Backend: Java 17 + Spring Boot 3.4.2; Frontend: HTML, CSS, JavaScript, Thymeleaf; Database: H2 file database.


1. Included Features

Login / Logout and Admin/Staff accounts
Preloaded Staff accounts: Md. Shaharia Nafiz (shaharia), Nahid Hasan (nahid), Dhiren (dhiren), Sadhan Sarkar (sadhan)
Dashboard: Registered Donors, Blood Requests, Successful Donations, Pending Requests, Available Donors, Emergency Requests
Donor Registration, Manage Donors, Availability update, and Delete
Donor search by Blood Group + Area + Availability
Blood Requests: create, status update (Pending/Fulfilled/Cancelled), delete
Donation Management: donation record, donor availability update
Hospital Management and Area Management
Reports & Analytics and CSV export
User Management
Database backup download and safe manual restore instructions
Administrator password change from Settings
Dhaka areas, hospitals, and 8 blood groups from your original code are seeded
2. Required Software
JDK 17 or higher LTS version (JAVA_HOME must be set)
Apache Maven 3.9+
IntelliJ IDEA or VS Code
Internet connection for downloading Maven dependencies during the first run
Verify in terminal:
Bash
java -version
mvn -version


3. How to Run on Windows
Extract the ZIP file.
Open the BloodLink-Java-SpringBoot folder in VS Code or IntelliJ IDEA.
In VS Code, installing the Extension Pack for Java and Spring Boot Extension Pack will be helpful.
Open the IDE terminal and ensure that pom.xml is present in the current directory.
Run this command for the first time:
Bash
mvn clean spring-boot:run


Once Started BloodLinkApplication appears in the console, open your browser:
Plaintext
http://localhost:8080

Login:
Plaintext
Username: Admin
Password: 1234

Preloaded Staff logins:
- Md. Shaharia Nafiz — Username: shaharia — Password: 7786
- Nahid Hasan — Username: nahid — Password: 3301
- Dhiren — Username: dhiren — Password: 3286
- Sadhan Sarkar — Username: sadhan — Password: 3282

When finished, press Ctrl + C in the terminal to stop the server.


4. In IntelliJ IDEA
Go to File → Open → select the extracted project folder.
Allow it to import/sync as a Maven project.
Select JDK 17 as the Project SDK.
Open src/main/java/com/bloodlink/BloodLinkApplication.java and run it.
Open http://localhost:8080 in your browser.


5. Where will the Database be located?
Running the application for the first time will create a data folder and bloodlink.mv.db file in the project root. This is an H2 file database; data will persist even after restarting the app. Deleting the database file will result in data loss.


6. Backup / Restore
Navigate to Sidebar → Database Backup → Download Database Backup to download the .mv.db file.
To restore, shut down the application first. Place the backup file into the project's data folder named bloodlink.mv.db (make sure to back up your old database file separately beforehand), then start the application.
Do not overwrite the database file while the application is running.


7. Important Security Note
This version is intended for a local/demo academic project. The default Admin credential is Admin / 1234; change the password from Settings after your first login. Before deploying to production or the public internet, password hashing, CSRF protection, role-based authorization, stronger validation, and secure session configuration must be added. While this starter implementation includes login session handling, production-grade security is not fully implemented.


8. Project Structure
Plaintext


BloodLink-Java-SpringBoot/
├── pom.xml
├── README-BN.md
├── data/                          (Created on first run)
└── src/main/
    ├── java/com/bloodlink/
    │   ├── BloodLinkApplication.java
    │   ├── config/                (login interceptor, seed data)
    │   ├── controller/            (web routes)
    │   ├── model/                 (JPA entities)
    │   └── repo/                  (Spring Data repositories)
    └── resources/
        ├── application.properties
        ├── static/css/style.css
        ├── static/js/app.js
        └── templates/             (Thymeleaf pages)



Note: The SQLite database from the original Python application is not used directly in Java; instead, a new H2 File Database (data/bloodlink.mv.db) is automatically generated upon the initial run. To streamline setup and evaluation, essential seed data—including Dhaka areas, major hospitals, and all 8 blood groups—is automatically populated into the H2 database. If you need to transfer historical records from the old SQLite database, a separate data migration process must be performed (such as exporting SQLite data into standard SQL scripts or CSV files and importing them into the H2 runtime environment). 

