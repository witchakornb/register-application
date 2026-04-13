# Quick Reference - Register Application

## 🚀 Start Development

```bash
# One command to start everything
./start.sh                    # macOS/Linux
start.cmd                     # Windows
```

## 📊 Docker Commands

```bash
# Status
docker-compose ps            # View containers
./docker-util.sh status      # Detailed status

# Logs
docker-compose logs mariadb  # View database logs
./docker-util.sh logs        # Follow logs

# Database Access
./docker-util.sh shell       # Connect to MariaDB CLI

# Start/Stop
docker-compose up -d         # Start
docker-compose stop          # Stop (keeps data)
docker-compose restart       # Restart

# Reset
./docker-util.sh reset       # Delete data and restart

# Cleanup
./docker-util.sh clean       # Remove containers
docker-compose down -v       # Cleanup everything
```

## 🔧 Build & Run

```bash
# Build
./mvnw clean compile
./mvnw clean package

# Run
./mvnw clean javafx:run      # Development mode
java -jar target/*.jar        # Packaged JAR

# Tests
./mvnw test
```

## 📝 Configuration

Edit `.env` to change:
```bash
DB_HOST=localhost
DB_PORT=3306
DB_NAME=reg-system
DB_USER=reguser
DB_PASSWORD=regpassword
```

## 💾 Database Code

### Initialize (once at app startup)
```java
ConnectDB.init();
```

### Shutdown (at app close)
```java
ConnectDB.shutdown();
```

### Query Users
```java
ConnectDB db = new ConnectDB();
ObservableList<User> users = db.getDataUser();
```

### Query Courses
```java
ObservableList<Course> courses = db.getDataCourse();
```

### Query Departments
```java
ObservableList<String> depts = db.getDataDepartments();
```

### Query Enrollments
```java
ObservableList<Enroll> enrolls = db.getDataEnrolls();
```

### Custom Update
```java
boolean success = db.executeUpdate(
    "UPDATE user SET firstname=? WHERE ID=?",
    "John", "123"
);
```

### Test Connection
```java
if (db.testConnection()) {
    System.out.println("✓ Connected");
}
```

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Connection refused | `docker-compose ps` - Check Docker |
| Port in use | Change `DB_PORT` in `.env` |
| No database | `docker-compose logs mariadb` |
| App won't start | `./mvnw clean compile` |
| Driver errors | Check MariaDB dependency in `pom.xml` |

## 📚 Documentation

- [README.md](README.md) - Project overview
- [DOCKER_SETUP.md](DOCKER_SETUP.md) - Docker guide
- [IMPROVEMENTS.md](IMPROVEMENTS.md) - What changed

## 🎯 Workflow

1. **Edit code** in IDE/Editor
2. **Stop app** (Ctrl+C if running)
3. **Build & run**: `./mvnw clean javafx:run`
4. **Test changes**
5. Repeat as needed

## 📊 Project Structure

```
.
├── src/main/
│   ├── java/com/reg/register/
│   │   ├── config/          ← Connection management
│   │   ├── Application.java
│   │   ├── ConnectDB.java
│   │   ├── *Controller.java ← UI logic
│   │   └── *.java           ← Models
│   ├── resources/
│   │   └── *.fxml           ← UI layouts
│   └── database/
│       └── database.sql     ← Schema
├── docker-compose.yml       ← Database config
├── pom.xml                  ← Dependencies
├── start.sh                 ← Quick start
└── .env                     ← Credentials
```

## 🔌 Database Details

```
Host:     localhost
Port:     3306
Database: reg-system
User:     reguser
Password: regpassword
```

### Tables
- `user` - Students/Users
- `course` - Course info
- `department` - Departments
- `enroll` - Course enrollments

## 🎓 Connection Pool Info

- **Type**: HikariCP
- **Pool Size**: 10 connections
- **Min Idle**: 2
- **Timeout**: 20 seconds
- **Lifespan**: 20 minutes

## ✅ Before You Start

- [ ] Docker Desktop installed
- [ ] Java 19+ installed
- [ ] Maven 3.9+ (or ./mvnw)
- [ ] `.env` file configured (or use defaults)

---

See full docs: [README.md](README.md)
