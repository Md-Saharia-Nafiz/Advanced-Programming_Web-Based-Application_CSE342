
 # 🩸 BloodLink — Inside Dhaka Blood Donation Management System

A Java-based blood donation management web application designed to connect blood donors, patients, and hospitals across Dhaka City. It simplifies donor registration, blood group searching, and emergency blood request management. The system provides organized donor records, hospital information, and donation tracking facilities. It also offers interactive dashboards, monthly analysis, and detailed reports to monitor blood donation activities. 


## 📝 Project Description :

BloodLink is a Java-based blood donation management web application designed to make blood donor and blood request management more organized and accessible across Dhaka City. It provides a centralized platform where staff can register donors, manage donor information, update availability, and search for potential donors based on blood group and location.
The system includes comprehensive blood request and donation management, hospital and Dhaka area management, and donor availability tracking. It also features an interactive dashboard, Reports & Analytics, and Monthly Analysis to monitor donor statistics, blood requests, successful donations, blood group distribution, and hospital-related activities. Additional facilities include administrator and staff management, login verification, activity logging, CSV report export, and database backup and restore.
Developed using Java 17, Spring Boot, Spring Data JPA, H2 Database, Thymeleaf, HTML, CSS, and JavaScript, BloodLink demonstrates the practical implementation of Object-Oriented Programming and database-driven web application development. The project focuses specifically on blood donation management within Dhaka City and aims to simplify donor searching, request handling, and donation record management through one integrated platform.


## 🧩 Key Concepts Used :

1. **Object-Oriented Programming (OOP):** Uses Java classes and objects to represent application components and domain entities.
2. **Spring Boot Application Development:** Builds and runs the Java web application using Spring Boot.
3. **MVC Architecture:** Separates web request handling, application data, and user-interface templates through controllers, models, and views.
4. **Spring Data JPA:** Handles database operations through repository interfaces and entity mapping.
5. **Entity Relationships:** Represents connected records such as donors, donations, blood requests, hospitals, areas, and users.
6. **CRUD Operations:** Supports creating, viewing, updating, and deleting application records.
7. **Form Handling and Validation:** Receives user input through web forms and uses Jakarta Bean Validation support.
8. **Session-Based Login Management:** Maintains user login sessions and restricts application pages to logged-in users.
9. **Database Management:** Stores application information in a persistent H2 file database.
10. **Reporting and Data Processing:** Organizes stored records into dashboard statistics, monthly analysis, and CSV reports.
## ✨ Project Features :


**🩸 Donor Registration & Management**

- Register donors with their full name, mobile number, optional email, blood group, gender, date of birth, and Dhaka area.
- Store full address, last donation date, availability, and emergency contact information.
- Generate donor identification codes.
- View and manage registered donor records.
- Update donor availability between Available and Unavailable.
- Delete donor records when required.


**🔎 Blood Donor Search**

- Search donors by blood group.
- Filter donors by Dhaka area.
- Filter by availability status.
- Search across all available Dhaka areas.
- Option to include unavailable donors in search results.
- Find potential donors based on a patient's blood group and location requirements.


**🔎 🏥 Blood Request Management**

- Create blood requests using patient information.
- Specify required blood group, Dhaka area, hospital, and number of blood bags.
- Add the required date and contact number.
- Set request priority to Normal, Urgent, or Emergency.
- Add additional request notes.
- Generate request identification codes.
- Track request status as Pending, Fulfilled, or Cancelled.
- Update or delete blood requests.


**❤️ Donation Management**

- Record donations linked to registered donors.
- Store donation date and hospital information.
- Record the number of donated blood bags.
- Add donation-related notes.
- Maintain donation history.
- Update donor availability after recording a donation.

**🏨 Hospital Management**
- Maintain hospital information within the Dhaka-focused system.
- Add hospital name, area, address, phone number, and website URL.
- Categorize hospitals as Government, Private, or Other.
- View and manage hospital records.
- Access available hospital website links.

**📍 Dhaka Area Management**
- Maintain the Dhaka areas used by the application.
- Add and manage area records.
- Connect donor and blood request information with relevant areas.
- Start with preloaded Dhaka area information.

**📊 Dashboard**
- View registered donor statistics.
- Monitor blood request information.
- Track successful donations.
- Monitor pending requests.
- View available donor statistics.
- Monitor emergency blood requests.
- Review recent blood request information.

**📈 Reports & Analytics**
- View donor distribution by blood group.
- Analyze important donor and donation information.
- Review blood request and donation statistics.
- Export reports in CSV format for external use.

**🗓️ Monthly Analysis**
- View monthly activity summaries.
- Review total donors and total blood requests.
- Monitor successful donations and pending requests.
- Analyze donors by blood group.
- Identify top donor areas.
- Review hospital request counts.
- Open a separate detailed report for a selected month.

**👥 User Management**
- Support administrator and staff accounts.
- Add application users with a name, username, password, and role.
- View registered application users.
- Remove user accounts when required.
- Manage access through login sessions.

**🔐 Login & Security-Related Features**
- Login and logout functionality.
- Separate login verification step.
- CAPTCHA-style arithmetic verification using addition, subtraction, or multiplication.
- Session-based access control for protected application pages.
- Change the administrator password from Settings.

**💾 Database Backup & Restore**
- Download the H2 database backup file.
- Upload a database backup through the restore page.
- Follow the application's manual database replacement instructions.
- Preserve application records using the persistent H2 file database.

**⚙️ Automatic Initial Data Setup**
- Automatically initialize essential Dhaka area information.
- Preload hospital information and website links.
- Provide all eight standard blood groups through the application data.
- Insert sample donor, donation, and blood request records when their respective tables are empty.


## 🎯 Purpose of the Project :

- To develop a centralized blood donation management application for Dhaka City.
- To make it easier to find potential donors by blood group and area.
- To organize donor registration and availability information.
- To manage patient blood requests with hospital and urgency details.
- To maintain donation records and donor history systematically.
- To analyze donor, request, donation, and hospital-related information.
- To demonstrate how Java and Spring Boot can be used to build a practical, database-driven management application.


## 🧠 Concepts Practiced :

1. Applying Object-Oriented Programming principles in a Java application.
2. Developing a web application using Java 17 and Spring Boot.
3. Organizing application components using Controller, Model/Entity, Repository, and View layers.
4. Mapping Java entities to relational database tables using JPA and Hibernate.
5. Performing CRUD operations through Spring Data repositories.
6. Handling web forms, request parameters, validation, and session-based user access.
7. Generating dashboard statistics, monthly reports, and CSV output from stored data.
8. Implementing login functionality, CAPTCHA verification, and session-based authentication.
9. Managing application data through database initialization, backup, and restore operations.
10. Developing interactive web interfaces using Thymeleaf, HTML, CSS, and JavaScript.


## ▶️ How to Run :

**Requirements**
- Java Development Kit (JDK) 17 or higher.
- Apache Maven 3.9 or higher.
- VS Code or IntelliJ IDEA.
- Internet connection for downloading Maven dependencies on the first run.

**Steps**

1. **Download the project :** Clone this repository or download the ZIP file and extract it.
2. **Open the project :** Open the extracted `BloodLink-inside_Dhaka-java` folder in VS Code or IntelliJ IDEA.
3. **Open the terminal :** Make sure the terminal is opened in the project root directory, where `pom.xml` is located.
4. **Check Java :** Run `java -version` and confirm that JDK 17 or higher is installed.
5. **Check Maven :** Run `mvn -version` and confirm that Maven 3.9 or higher is available.
6. **Download dependencies and start the application :** Run the following command:
   ```bash
   mvn clean spring-boot:run
   ```
7. **Wait for startup :** Wait until Spring Boot finishes starting and the application is running on port `8080`.
8. **Open BloodLink :** Open your browser and visit:
   ```text
   http://localhost:8080
   ```
9. **Log in :** Use the demo login credentials configured in the project. For the current sample setup, see `README-BN.md`. Change the default administrator password from **Settings** after logging in.
10. **Stop the application :** Return to the terminal and press `Ctrl + C` when you want to stop the server.

**Alternative (IntelliJ IDEA):** Open the project as a Maven project, select JDK 17 as the Project SDK, and run `BloodLinkApplication.java` from `src/main/java/com/bloodlink/`.

**Database Information**
- The application uses an H2 file database.
- The database is stored at `data/bloodlink.mv.db`.
- The database is created automatically when the application starts for the first time.
- Application data persists between restarts.
- Do not delete the database file unless you intend to remove the stored data.


## 🖼️ Output Short Video :

🎬 **Explore BloodLink through this short project demonstration video.** This video highlights the key features and functionalities of the system, including donor registration, blood group searching, blood request management, hospital information, donation tracking, and monthly analytics. Discover how BloodLink simplifies blood donation management and helps connect potential donors with those in need across Dhaka City. 

https://github.com/user-attachments/assets/8d34ed79-457a-4b2e-9259-048bd32661ef


## 📚 What I Learned from This Project :

-> How to develop a Java-based web application using Spring Boot.

-> How to apply Object-Oriented Programming concepts to a practical management system.

-> How to structure a project using controllers, entities, repositories, and Thymeleaf views.

-> How to connect a Java application with an H2 database using Spring Data JPA.

-> How to implement CRUD operations for donors, blood requests, donations, hospitals, areas, and users.

-> How to handle web forms, user sessions, and login verification.

-> How to process stored records and present useful dashboard statistics.

-> How to prepare monthly analysis and export reports in CSV format.

-> How to implement database backup and restore workflows.

-> How to organize and manage a complete multi-feature Java project.


## 👨‍💻 Developed By

**Project :** Java Advanced Programming – BloodLink (Inside Dhaka Blood Donation Management System)  
**Course :** CSC 342 – Advanced Programming  
**Programming Language :** Java 17  
**Project Type :** Object-Oriented Programming / Java-Based Web Application

<img width="478" height="130" alt="image" src="https://github.com/user-attachments/assets/f5d9c6e3-bcdf-41fe-82e9-e3582305be88" />
