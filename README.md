# Spring Boot Crash Course - Kotlin

A comprehensive Spring Boot application built with Kotlin, featuring user authentication, JWT tokens, and a notes management system with MongoDB integration.

## 🚀 Features

- **User Authentication**: Complete user registration and login system
- **JWT Security**: JSON Web Token-based authentication with refresh tokens
- **Notes Management**: Create, read, update, and delete personal notes
- **MongoDB Integration**: Reactive MongoDB database operations
- **Security**: Spring Security configuration with password hashing
- **RESTful API**: Clean REST endpoints for all operations

## 🛠 Tech Stack

- **Language**: Kotlin
- **Framework**: Spring Boot 3.5.4
- **Database**: MongoDB (Reactive)
- **Security**: Spring Security + JWT
- **Build Tool**: Gradle (Kotlin DSL)
- **Java Version**: 17

## 📋 Dependencies

- Spring Boot Starter Web
- Spring Boot Starter Data MongoDB (Reactive)
- Spring Boot Starter Security
- Spring Boot Starter Validation
- JWT (JSON Web Tokens)
- Kotlin Coroutines
- Project Reactor

## 🏗 Project Structure

```
src/
├── main/
│   ├── kotlin/com/trmab/spring_boot_creash_course/
│   │   ├── SpringBootCreashCourseApplication.kt
│   │   ├── controllers/
│   │   │   ├── AuthController.kt
│   │   │   └── NoteController.kt
│   │   ├── database/
│   │   │   ├── model/
│   │   │   │   ├── User.kt
│   │   │   │   ├── Note.kt
│   │   │   │   └── RefreshToken.kt
│   │   │   └── repository/
│   │   │       ├── UserRepository.kt
│   │   │       ├── NoteRepository.kt
│   │   │       └── RefreshTokenRepository.kt
│   │   └── security/
│   │       ├── SecurityConfig.kt
│   │       ├── AuthService.kt
│   │       ├── JwtService.kt
│   │       ├── JwtAuthFilter.kt
│   │       └── HashEncoder.kt
│   └── resources/
│       └── application.properties
└── test/
    └── kotlin/com/trmab/spring_boot_creash_course/
        └── SpringBootCreashCourseApplicationTests.kt
```

## ⚙️ Configuration

The application requires the following environment variables:

- `MONGODB_CONNECTION_STRING`: Your MongoDB connection URI
- `JWT_SECRET_BASE64`: Base64 encoded JWT secret key

Example `.env` file:

```
MONGODB_CONNECTION_STRING=mongodb://localhost:27017/spring_boot_crash_course
JWT_SECRET_BASE64=your-base64-encoded-jwt-secret-here
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- MongoDB instance (local or cloud)
- Gradle (wrapper included)

### Installation

1. Clone the repository:

```bash
git clone https://github.com/yourusername/spring_boot_creash_course.git
cd spring_boot_creash_course
```

2. Set up environment variables:

```bash
export MONGODB_CONNECTION_STRING="your-mongodb-uri"
export JWT_SECRET_BASE64="your-jwt-secret"
```

3. Run the application:

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8085`

### Building

To build the project:

```bash
./gradlew build
```

### Testing

To run tests:

```bash
./gradlew test
```

## 📚 API Endpoints

### Authentication

- `POST /auth/register` - Register a new user
- `POST /auth/login` - Login user
- `POST /auth/refresh` - Refresh JWT token

### Notes

- `GET /notes` - Get user's notes
- `POST /notes` - Create a new note
- `PUT /notes/{id}` - Update a note
- `DELETE /notes/{id}` - Delete a note

## 🔐 Security Features

- Password hashing using Spring Security crypto
- JWT token-based authentication
- Refresh token mechanism
- CORS configuration
- Stateless session management

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

**Your Name**

- GitHub: [@yourusername](https://github.com/yourusername)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Kotlin team for the amazing language
- MongoDB for the database solution
