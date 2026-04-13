# Docker Setup Guide - Register Application

## Overview

This application is a **JavaFX desktop GUI** with a **MariaDB database**. Docker is configured for **development and production environments**.

### Architecture
```
┌─────────────────────────────────────┐
│   JavaFX Application (Local)        │
│  - Runs on your machine             │
│  - Better for GUI development       │
└─────────────┬───────────────────────┘
              │ TCP:3306
              ▼
┌─────────────────────────────────────┐
│   MariaDB Container (Docker)        │
│  - Isolated database environment    │
│  - Easy to reset/manage             │
└─────────────────────────────────────┘
```

---

## 🚀 Quick Start (Recommended)

### Prerequisites
- Docker Desktop installed & running
- Maven 3.9+ (or use `./mvnw`)
- Java 19+

### Step 1: Start Database
```bash
docker-compose up -d
```

### Step 2: Run Application
```bash
./mvnw clean javafx:run
```

### Step 3: Stop
```bash
docker-compose down
```

---

## 📝 Configuration

### Environment Variables
Edit `.env` file to customize:
```bash
DB_HOST=localhost       # Database hostname
DB_PORT=3306           # Database port
DB_NAME=reg-system     # Database name
DB_USER=reguser        # Database user
DB_PASSWORD=regpassword # User password
```

The application reads these automatically from environment or defaults to `.env` values.

---

## 🛠️ Advanced Usage

### Using Helper Scripts

#### Linux/macOS:
```bash
# Make executable
chmod +x start.sh docker-util.sh

# Start everything
./start.sh

# Manage database
./docker-util.sh status
./docker-util.sh logs
./docker-util.sh shell
```

#### Windows:
```bash
# Start everything
start.cmd

# Or use Docker commands directly (see below)
```

---

## 📊 Manual Docker Commands

### View Status
```bash
docker-compose ps
docker-compose logs mariadb
```

### Connect to Database Directly
```bash
docker exec -it register-app-db mariadb \
  -ureguser -pregpassword reg-system
```

### Reset Database
```bash
# Delete all data (careful!)
docker-compose down -v

# Recreate fresh
docker-compose up -d
```

### View Logs
```bash
docker-compose logs -f mariadb        # Follow logs
docker-compose logs --tail 50 mariadb # Last 50 lines
```

### Stop Without Removing
```bash
docker-compose stop
docker-compose start  # Restart later
```

---

## 📦 Database Details

### Connection Settings
| Property | Value |
|----------|-------|
| **Host** | localhost |
| **Port** | 3306 |
| **Database** | reg-system |
| **User** | reguser |
| **Password** | regpassword |

### Tables
- `user` - Application users
- `course` - Course information
- `department` - Department listing
- `enroll` - Course enrollments

### Auto-initialization
Database schema is automatically created from `src/main/database/database.sql` when container starts.

---

## 🔧 Code Improvements

### New Architecture

#### Connection Pooling
- Uses **HikariCP** for efficient connection management
- Automatic connection reuse
- Configurable pool size (default: 10 connections)

#### Error Handling
- Proper exception logging with **SLF4J**
- Graceful resource cleanup with try-with-resources
- Improved database recovery

#### Configuration Management
- **DatabaseConfig.java**: Centralized configuration from environment variables
- **ConnectionPool.java**: Manages HikariCP connection pool
- Environment variable support

### Updated Dependencies (pom.xml)
```xml
<!-- Connection Pooling -->
<dependency>
    <groupId>com.zaxxer</groupId>
    <artifactId>HikariCP</artifactId>
    <version>5.1.0</version>
</dependency>

<!-- MariaDB Driver -->
<dependency>
    <groupId>org.mariadb.jdbc</groupId>
    <artifactId>mariadb-java-client</artifactId>
    <version>3.3.0</version>
</dependency>

<!-- Logging -->
<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-simple</artifactId>
    <version>2.0.7</version>
</dependency>
```

### Improved ConnectDB Usage

**Before (old way):**
```java
ConnectDB db = new ConnectDB();
ObservableList<User> users = db.getDataUser();
```

**After (new way):**
```java
// Once at app startup
ConnectDB.init();

// Use queries
ConnectDB db = new ConnectDB();
ObservableList<User> users = db.getDataUser();

// At shutdown
ConnectDB.shutdown();
```

---

## 🐛 Troubleshooting

### "Connection refused" Error
```bash
# Check if containers are running
docker-compose ps

# View database logs
docker-compose logs mariadb

# Ensure MariaDB is healthy
docker-compose ps | grep "healthy"
```

### Port 3306 Already in Use
```bash
# Find what's using port 3306
lsof -i :3306

# Or change port in .env
DB_PORT=3307
docker-compose down && docker-compose up -d
```

### Database Not Initialized
```bash
# Check initialization logs
docker-compose logs mariadb | grep "ERROR"

# Verify SQL file exists
ls -la src/main/database/database.sql

# Manually import if needed
docker exec register-app-db mariadb -uroot \
  -proot < src/main/database/database.sql
```

### Application Crashes on Startup
```bash
# Check if database is ready (wait ~30 seconds)
docker-compose ps | grep healthy

# Check HikariCP logs in application output
# Should see: "Database connection pool initialized successfully"
```

### "No suitable driver" Error
```bash
# MariaDB driver not in classpath
./mvnw clean compile

# Check pom.xml has mariadb dependency
grep -A2 "mariadb-java-client" pom.xml
```

---

## 📋 Development Workflow

### 1. Start Development Session
```bash
./start.sh        # macOS/Linux
# or
start.cmd        # Windows
```

### 2. Make Code Changes
Edit your `.java` files, the GUI reflects changes on restart.

### 3. Query Database (Optional)
```bash
./docker-util.sh shell    # macOS/Linux
# or
docker exec -it register-app-db mariadb -ureguser -pregpassword reg-system
```

### 4. Reset Database If Needed
```bash
./docker-util.sh reset    # macOS/Linux
# or
docker-compose down -v && docker-compose up -d
```

### 5. Stop Everything
```bash
docker-compose down
```

---

## 🎯 Best Practices

✅ **Do:**
- Use `ConnectDB.init()` at application start
- Use `ConnectDB.shutdown()` at application close
- Keep credentials in `.env` file
- Use connection pool for multiple queries
- Check docker logs on errors

❌ **Don't:**
- Hardcode database credentials in code
- Ignore connection errors (use proper logging)
- Run queries without try-catch
- Leave old connections open
- Delete `.env` file (keep database settings)

---

## 🔐 Security Notes

### Development
- Default credentials in `.env` are for development only
- Database is only accessible on localhost

### Production
- Change all passwords in `.env`
- Use strong, random credentials
- Set `DB_HOST` to proper server
- Use SSL connection (`allowPublicKeyRetrieval=false`)
- Enable MariaDB authentication plugins
- Restrict database access by IP/network

---

## 📚 Additional Resources

- [Docker Documentation](https://docs.docker.com/)
- [MariaDB Docker Image](https://hub.docker.com/_/mariadb)
- [HikariCP Connection Pooling](https://github.com/brettwooldridge/HikariCP)
- [SLF4J Logging](http://www.slf4j.org/)
- [JavaFX Getting Started](https://gluonhq.com/products/javafx/)

---

## 🤝 Support

For issues:
1. Check troubleshooting section above
2. View docker logs: `docker-compose logs`
3. Verify `.env` file matches docker-compose.yml
4. Ensure Docker Desktop is running and updated
