# School Portal - Admin Login System

This Spring Boot application provides a secure admin login system that connects to your existing admin database.

## Features

- **Secure Admin Authentication**: Login form that validates against your admin database
- **Dashboard**: Beautiful admin dashboard with student statistics
- **Role-based Access Control**: Spring Security integration
- **Responsive UI**: Modern, mobile-friendly interface
- **Session Management**: Secure session handling

## Database Setup

### 1. Create Admin Table

Make sure you have an `admin` table in your `admin_portal_data` database with the following structure:

```sql
CREATE TABLE admin (
    admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    admin_name VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    role VARCHAR(50) DEFAULT 'ADMIN',
    is_active BOOLEAN DEFAULT TRUE
);
```

### 2. Insert Sample Admin User

```sql
INSERT INTO admin (admin_name, password, email, role, is_active) 
VALUES ('admin', 'admin123', 'admin@school.com', 'ADMIN', true);
```

## Configuration

### Environment Variables

Set your MySQL password as an environment variable:

```bash
# Windows
set DB_PASSWORD=your_mysql_password

# Linux/Mac
export DB_PASSWORD=your_mysql_password
```

### Database Connection

The application is configured to connect to:
- **Database**: `admin_portal_data`
- **Host**: `localhost:3306`
- **Username**: `root`
- **Password**: Set via `DB_PASSWORD` environment variable

## Running the Application

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Steps

1. **Set Database Password**:
   ```bash
   set DB_PASSWORD=your_mysql_password
   ```

2. **Build the Project**:
   ```bash
   mvn clean install
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the Application**:
   - **Login Page**: http://localhost:8080/
   - **Dashboard**: http://localhost:8080/dashboard (after login)

## API Endpoints

### Public Endpoints
- `GET /` - Login page
- `GET /login` - Login page
- `POST /api/admin/login` - Admin authentication
- `GET /api/admin/check/{adminName}` - Check if admin exists

### Protected Endpoints
- `GET /dashboard` - Admin dashboard
- `GET /api/students/**` - Student management (requires authentication)

## Security Features

- **Password Encryption**: BCrypt password hashing
- **CORS Configuration**: Cross-origin resource sharing enabled
- **Session Management**: Stateless authentication
- **Role-based Access**: Admin role required for protected endpoints

## Troubleshooting

### Common Issues

1. **Database Connection Error**:
   - Verify MySQL is running
   - Check database credentials
   - Ensure `admin_portal_data` database exists

2. **Admin Login Fails**:
   - Verify admin table structure
   - Check admin credentials in database
   - Ensure admin user is active (`is_active = true`)

3. **Port Already in Use**:
   - Change port in `application.properties`
   - Kill existing process on port 8080

### Logs

Check application logs for detailed error information:
```bash
tail -f logs/spring.log
```

## Development

### Project Structure

```
src/main/java/com/aman/school/projects/School_portal/
├── Controller/          # REST controllers
├── Entity/             # JPA entities
├── Repository/         # Data access layer
├── Service/            # Business logic
├── Security/           # Security configuration
├── Dto/                # Data transfer objects
└── Mapper/             # Object mappers
```

### Adding New Features

1. Create entity classes in `Entity/` package
2. Add repository interfaces in `Repository/` package
3. Implement business logic in `Service/` package
4. Create REST endpoints in `Controller/` package
5. Update security configuration if needed

## Support

For issues or questions:
1. Check the logs for error details
2. Verify database configuration
3. Ensure all dependencies are properly installed
4. Check Spring Boot version compatibility
