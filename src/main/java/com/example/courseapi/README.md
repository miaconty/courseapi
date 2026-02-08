Course Registration REST API
About project

This project is a simple backend system for managing university courses.
The application was rebuilt as a Spring Boot REST API and connected to a MySQL database.

The API allows you to:

create courses

update courses

get all courses

delete courses

The project also demonstrates layered architecture and basic design patterns.

Technologies used

Java

Spring Boot

JDBC

MySQL

Postman (for testing)

Architecture

The project uses layered architecture:

Controller → Service → Repository → Database

Packages in the project:

controller – REST endpoints

service – business logic

repository – database work (JDBC)

model – domain classes

dto – request objects

patterns – Factory and Builder

utils – database singleton

exception – global error handler

Design patterns
Singleton

Used for database connection.
Only one connection manager exists in the application.

Factory

Used to create different course types:

OnlineCourse

OnCampusCourse

Builder

Used to build Course objects from DTO when data comes from API.

Database

Database name: course_reg_db

Main table: courses

Fields in table:

id

name

credits

instructor_id

course_type

platform_url

room_number

REST API

Base URL:
http://localhost:8080/api/courses

GET all courses

GET /api/courses

Returns list of all courses.

CREATE course

POST /api/courses

Example request JSON:

{
"name": "Spring Boot",
"credits": 4,
"instructorId": 1,
"type": "ONLINE",
"extra": "udemy.com"
}
UPDATE course

PUT /api/courses/{id}

Updates existing course.

DELETE course

DELETE /api/courses/{id}

Deletes course by id.

How to run the project

Install MySQL

Create database:

CREATE DATABASE course_reg_db;

Open application.properties and set your DB login and password

Run the main class:
CourseapiApplication.java

Open Postman and test endpoints.

Testing

All endpoints were tested using Postman:

POST request works

GET request works

PUT request works

DELETE request works

Conclusion

This project helped practice:

Spring Boot REST API

JDBC database connection

layered architecture

design patterns in real project