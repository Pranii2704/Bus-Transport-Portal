[readme.md](https://github.com/user-attachments/files/36604730/readme.md)
# Bus Transport Pass Portal

A dynamic Java web application for registering and managing bus transport passes. Built with **Java Servlets**, **JDBC**, **MySQL**, and **Vanilla JavaScript**, the project follows a clean four-layer architecture (**Model – DAO – Servlet – Util**) and features a responsive dark-slate interface.

## Features

- **Bus Pass Registration (Sign-Up):** Registers new passengers with credentials, email, bus route, boarding stop, boarding time, and pass fee.
- **Duplicate Username Handling:** Detects existing usernames via MySQL unique constraints (`Error Code 1062`) and displays clear feedback.
- **Session-Based Authentication:** Validates user credentials against MySQL, initializes an `HttpSession`, protects the dashboard from unauthenticated access, and supports clean logout via session invalidation.
- **Pass Holders Dashboard:** Displays all registered bus pass holders, routes, stops, boarding times, fees (₹), and timestamps in a structured table while excluding password fields.
- **Interactive Frontend (`script.js`):**
  - Automatically populates the pass fee (₹) based on the selected bus route.
  - Includes a Show/Hide password toggle on both the Login and Sign-Up forms.
  - Performs lightweight client-side validation (username format, minimum password length, valid fee) before form submission.
- **SQL Injection Prevention:** Uses `PreparedStatement` exclusively across all database queries—no string-concatenated SQL.
- **Clean Separation of Concerns:** Database credentials are isolated in `DBUtil`, all SQL queries are confined to the DAO layer, and Servlets handle only HTTP request/response flow.

## Tech Stack

- **Backend:** Java (JDK 17+), Jakarta Servlets, JDBC
- **Database:** MySQL 8.0+
- **Frontend:** HTML5, CSS3 (Responsive Grid & Layered Gradient UI), Vanilla JavaScript
- **Server & IDE:** Apache Tomcat 10/11, Eclipse IDE for Enterprise Java Developers

## Project Structure

```text
BusTransportPortal/
├── src/main/java/
│   ├── com/bustransport/model/
│   │   └── BusPassUser.java          # POJO representing a bus pass holder
│   ├── com/bustransport/dao/
│   │   └── BusPassUserDAO.java       # All SQL operations using PreparedStatement
│   ├── com/bustransport/servlet/
│   │   ├── SignupServlet.java        # Handles registration requests
│   │   ├── LoginServlet.java         # Authenticates users & creates HttpSession
│   │   ├── WelcomeServlet.java       # Session-protected dashboard view
│   │   └── LogoutServlet.java        # Invalidates session & redirects to login
│   └── com/bustransport/util/
│       └── DBUtil.java               # Centralized MySQL connection provider
└── src/main/webapp/
    ├── css/
    │   └── style.css                 # Application styling
    ├── js/
    │   └── script.js                 # Route fee auto-fill, password toggle & validation
    ├── signup.html                   # Bus pass registration form
    ├── login.html                    # Portal login form
    └── WEB-INF/
        └── lib/
            └── mysql-connector-j.jar # MySQL JDBC Driver
```

## Database Setup (MySQL)

Run the following SQL script in MySQL Workbench or MySQL Command Line Client:

```sql
CREATE DATABASE IF NOT EXISTS bus_transport_db;
USE bus_transport_db;

CREATE TABLE bus_pass_users (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50) UNIQUE NOT NULL,
    password      VARCHAR(100) NOT NULL,
    email         VARCHAR(100) NOT NULL,
    route         VARCHAR(100) NOT NULL,
    stop          VARCHAR(100) NOT NULL,
    boarding_time VARCHAR(20) NOT NULL,
    fee           DECIMAL(10, 2) NOT NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Getting Started

### Prerequisites
- JDK 17 or higher
- Eclipse IDE (Enterprise Java and Web Developers)
- Apache Tomcat 10 or 11 *(if using Tomcat 9, replace `jakarta.servlet` imports with `javax.servlet`)*
- MySQL Server 8.0+ and [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)

### Installation & Run
1. **Clone the repository:**
   ```bash
   git clone https://github.com/<your-username>/BusTransportPortal.git
   ```
2. **Import into Eclipse:**
   - Go to **File → Import → Existing Projects into Workspace** and select the cloned folder.
3. **Add the JDBC Driver:**
   - Place `mysql-connector-j-x.x.x.jar` inside `src/main/webapp/WEB-INF/lib/`.
4. **Configure Database Credentials:**
   - Open `DBUtil.java` and update `URL`, `USER`, and `PASSWORD` with your local MySQL credentials:
     ```java
     private static final String URL = "jdbc:mysql://localhost:3306/bus_transport_db";
     private static final String USER = "root";
     private static final String PASSWORD = "your_mysql_password";
     ```
5. **Run on Tomcat:**
   - Right-click the project → **Run As → Run on Server** → select Apache Tomcat.
6. **Access the Application:**
   - Registration Page: `http://localhost:8080/BusTransportPortal/signup.html`
   - Login Page: `http://localhost:8080/BusTransportPortal/login.html`

## Screenshots

<!-- Upload screenshots to a /screenshots folder in your repo and update the paths below -->
| Registration Page | Login Page | Pass Holders Dashboard |
| :---: | :---: | :---: |
| ![Sign Up](screenshots/signup.png) | ![Login](screenshots/login.png) | ![Dashboard](screenshots/dashboard.png) |

## Author

- **Name:** Your Name
- **GitHub:** [@your-username](https://github.com/your-username)
