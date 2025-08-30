📚 Library Management System

A Spring Boot project for managing a digital library with features to manage users, books, and borrowing/returning functionality.
This project uses Spring Boot, Spring Data JPA (Hibernate), and MySQL to build REST APIs.

🚀 Tech Stack

Java 17+

Spring Boot (REST APIs, Dependency Injection)

Spring Data JPA (Hibernate)

MySQL Database

Lombok (to reduce boilerplate code)

Postman (for API testing)

✨ Features
👤 User Management

Create a New User → Add new members to the library who can borrow books.

Fetch All Users → Get a list of all registered library members.

Update User → Modify user details such as name.

Delete User → Remove a user from the system.

📖 Book Management

Add a New Book → Add books to the library database with details like title, author, etc.

Fetch All Books → Get the complete list of books available in the library.

Fetch Specific Book → Retrieve details of a book by its ID.

🛠️ API Endpoints
User APIs
Method	Endpoint	Description
POST	/users	Create a new user
GET	/users	Fetch all users
PUT	/users/{id}	Update user
DELETE	/users/{id}	Delete user

Book APIs
Method	Endpoint	Description
POST	/books	Add a new book
GET	/books	Fetch all books
GET	/books/{id}	Fetch specific book
DELETE	/books/{id}	Delete book

Borrow/Return APIs
Method	Endpoint	Description
POST	/books/{bookId}/borrow/{userId}	Borrow a book
POST	/books/{bookId}/return	Return a book

🗄️ Database Design
User Table
Column	Type	Description
id	BIGINT	Primary Key (Auto)
name	VARCHAR	Name of the user

Book Table
Column	Type	Description
id	BIGINT	Primary Key (Auto)
title	VARCHAR	Title of the book
author	VARCHAR	Author of the book
borrowed	BOOLEAN	Status if borrowed or not
user_id	BIGINT	Foreign key → User (borrower)

