# Monisha Eswaran – Full Stack Portfolio (Java Spring Boot)

Frontend: HTML, CSS, JavaScript (served by Spring Boot)
Backend:  Java 17, Spring Boot 3, Spring Data JPA, Bean Validation, REST API
Database: MySQL

## Project structure
```
monisha-portfolio-fullstack/
├── pom.xml
└── src/main/
    ├── java/com/monisha/portfolio/
    │   ├── PortfolioApplication.java
    │   ├── controller/ContactController.java     REST API
    │   ├── dto/ContactRequest.java               input + validation
    │   ├── model/ContactMessage.java             JPA entity
    │   ├── repository/ContactMessageRepository.java
    │   └── exception/GlobalExceptionHandler.java
    └── resources/
        ├── application.properties                database settings
        └── static/                               the portfolio website
            ├── index.html
            ├── style.css
            ├── script.js
            └── images/   (add profile.png)
```

## Requirements
- JDK 17 or newer
- Maven 3.8+ (or use your IDE: IntelliJ / VS Code with Java extensions)
- MySQL 8 running on localhost:3306

## Run
1. Set your MySQL password (Windows PowerShell shown; use `export` on Mac/Linux):
   ```
   $env:DB_PASSWORD="your_mysql_password"
   ```
   The database `portfolio_db` and its table are created automatically.
2. Start the app:
   ```
   mvn spring-boot:run
   ```
3. Open http://localhost:8080

Open the site through this address. Opening `index.html` directly from the folder will not reach the backend, so the contact form will not work.

## API
| Method | URL            | Description                                   |
|--------|----------------|-----------------------------------------------|
| POST   | /api/contact   | Save a contact-form message (JSON: name, email, message) |
| GET    | /api/messages  | List saved messages. Needs header `X-Admin-Key` |

To read your messages, set `ADMIN_KEY` to a long random value before starting, then call
`GET /api/messages` with the header `X-Admin-Key: <that value>`. If `ADMIN_KEY` is empty the endpoint stays locked.

## Build a runnable JAR
```
mvn clean package
java -jar target/portfolio-1.0.0.jar
```

## Before you publish
Replace the placeholders in `static/index.html`: email, GitHub and LinkedIn links, project GitHub links, school names and percentages.

## Run without MySQL (H2 built-in database)
If MySQL is not installed or not working:
```
mvn spring-boot:run "-Dspring-boot.run.profiles=h2"
```
Data is saved in the `data/` folder. View it at http://localhost:8080/h2-console
(JDBC URL: `jdbc:h2:file:./data/portfolio_db;MODE=MySQL`, user `sa`, empty password).
