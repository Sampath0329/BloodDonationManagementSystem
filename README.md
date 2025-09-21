# Blood Donation Management System

A full-stack web application developed for the 2nd semester final project to streamline the blood donation process by connecting donors, patients, and hospitals efficiently.


## Project Description

The Blood Donation Management System enables:

1. Role-based access for Donors, Patients, and Hospitals (Admins).

2. Blood request management and tracking for patients and hospitals.

3. Donor appointment scheduling with email notifications.

4. Centralized dashboards for hospitals to manage blood stock and donor requests.

Built using Spring Boot, MySQL, and HTML/CSS/Bootstrap, this system ensures patients can request blood easily, and hospitals can manage donors efficiently.

## Screenshots


## Setup Instructions

* Java 17+
* Maven
* MySQL Server
* IDE: IntelliJ IDEA

### Backend Setup (Spring Boot)

1. Clone the Repository - 
2. Configure MySQL Database

Create a MySQL database named : b71_secondFinal

Update application.properties :

1. spring.datasource.url=jdbc:mysql://localhost:3306/b71_secondFinal
2. spring.datasource.username=yourUsername
3. spring.datasource.password=yourPassword
4. spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

4. Run the Backend Application
   * mvn spring-boot:run  (The backend will start at: http://localhost:8080)

### Frontend Setup (HTML/CSS/Bootstrap)
1. Navigate to the frontend folder
2. Open index.html in any browser to test locally.
3. Optionally serve using Live Server (VS Code) or a local server tool for better integration.

## Technologies Used

* Backend: Java, Spring Boot, Spring Security, Hibernate, JPA
* Database: MySQL
* Frontend: HTML, CSS, Bootstrap
* API: RESTful services

## Demo Video
* Watch the complete project walkthrough : 

