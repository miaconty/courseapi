Course Registration REST API
About the Project
This project is a backend system designed for managing university courses. It was developed as a Spring Boot REST API to replace legacy console-based logic with a modern web application connected to a persistent MySQL database.

The system allows administrators to handle the full lifecycle of a course—from creation and assignment to instructors, to updates and deletion—all through standard HTTP methods.

🛠 Technologies Used
Java 17: Core programming language.

Spring Boot: Framework for building the RESTful API.


JDBC (Java Database Connectivity): Used for direct communication with the database to maintain low-level control over SQL execution.
+1

MySQL: Relational database for persistent data storage.

Postman: Primary tool for API endpoint testing and validation.

🏗 Architecture
The project follows a Layered Architecture to ensure the code is maintainable and scalable:


Controller: Manages REST endpoints and handles incoming HTTP requests.


Service: Contains the core business logic, data transformation, and caching coordination.


Repository: Handles SQL queries and database interactions using JDBC.


Model: Defines the domain entities (BaseEntity, Course, Instructor) using inheritance.


DTO (Data Transfer Object): Facilitates clean data transfer between the client and the server.

Design Patterns:

To ensure high-quality code, the following patterns were implemented:

🏁Singleton:

Applied to DatabaseConnection to manage a single shared connection pool.

Applied to InMemoryCache (Bonus Task) to provide a unified data store.


🏁Factory Method: Encapsulates the logic for creating different types of courses (ONLINE vs ON_CAMPUS) based on input data.


Builder: Used in the Service layer to construct complex Course entities from CourseDTO in a readable and flexible way.

🏁Bonus: In-Memory Caching Layer

🏁For the bonus task, I implemented a high-performance caching mechanism to reduce database load:


🏁Singleton Cache: Data is stored in a ConcurrentHashMap within a Singleton instance to ensure consistency across the app.

Performance: The getAllCourses() method checks the cache first. If data exists, it returns immediately without querying MySQL.

Smart Invalidation: To prevent stale data, the cache is automatically cleared (cache.clear()) whenever a POST, PUT, or DELETE operation occurs.


🏁SOLID Principles: The caching logic is isolated, ensuring it doesn't break the layered architecture or mix responsibilities.

Database Setup:

Ensure MySQL is running.

Run: CREATE DATABASE course_reg_db;

Configuration:

Update src/main/resources/application.properties with your MySQL username and password.

Execution:

Run the CourseapiApplication.java file.

Use Postman to send requests to the endpoints listed above.

🏁 Conclusion
This assignment provided hands-on experience in building a production-ready REST API. Key takeaways include mastering JDBC for database persistence, implementing classic design patterns to solve architectural challenges, and using caching strategies to significantly improve application response times.
