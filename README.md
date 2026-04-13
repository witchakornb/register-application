# Register Application - JavaFX + MariaDB

A modern Java desktop application for managing student course registration using JavaFX and MariaDB with Docker support.

## 🎯 Features

- **Student Management** - Add, edit, and manage student records
- **Course Management** - Manage course information and details
- **Course Enrollment** - Handle student course enrollment
- **Department Management** - Organize courses by department
- **Modern UI** - Built with JavaFX for responsive user interface
- **Docker Ready** - Easy development and deployment with Docker

## 🏗️ Architecture

```
┌─────────────────────────────┐
│     JavaFX Desktop App      │
│   (Runs Locally on Host)    │
└─────────────┬───────────────┘
              │ JDBC
              ▼
┌─────────────────────────────┐
│  Connection Pool (HikariCP) │
└─────────────┬───────────────┘
              │
              ▼
┌─────────────────────────────┐
│ MariaDB Database (Docker)   │
│   - Isolated Environment    │
│   - Easy to Reset           │
└─────────────────────────────┘
```

## 📋 Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| Java | 19 | Core language |
| JavaFX | 20-ea+4 | GUI framework |
| MariaDB | 11.0 | Database |
| HikariCP | 5.1.0 | Connection pooling |
| Maven | 3.9+ | Build tool |
| Docker | Latest | Database containerization |
| SLF4J | 2.0.7 | Logging |

## 🚀 Quick Start

### Prerequisites
- Java 19+
- Maven 3.9+ (or use bundled `mvnw`)
- Docker Desktop
- macOS, Linux, or Windows with Docker support

### Option 1: Automated (Recommended)
```bash
# macOS/Linux
chmod +x start.sh
./start.sh

# Windows
start.cmd
```

### Option 2: Manual
```bash
# Start database
docker-compose up -d

# Build and run application
./mvnw clean javafx:run

# Stop database when done
docker-compose down
```

## 📁 Project Structure

```
.
├── src/
│   └── main/
│       ├── database/
│       │   └── database.sql          # Database schema
│       ├── java/
│       │   └── com/reg/register/
│       │       ├── config/           # Configuration classes
│       │       │   ├── DatabaseConfig.java
│       │       │   └── ConnectionPool.java
│       │       ├── Application.java  # Main entry point
│       │       ├── ConnectDB.java    # Database operations
│       │       ├── User.java
│       │       ├── Course.java
│       │       ├── Enroll.java
│       │       ├── department.java
│       │       └── *Controller.java  # UI controllers
│       └── resources/
│           └── com/reg/register/
│               └── *.fxml            # UI layouts
├── docker-compose.yml               # Docker and database config
├── pom.xml                         # Maven dependencies
├── start.sh                        # Quick start script (Linux/macOS)
├── start.cmd                       # Quick start script (Windows)
├── docker-util.sh                 # Docker utility commands
├── .env                           # Environment variables
├── .env.example                   # Environment template
├── DOCKER_SETUP.md               # Docker documentation
└── README.md                     # This file
```

## 🔧 Configuration

### Database Credentials
Edit `.env` file:
```
DB_HOST=localhost
DB_PORT=3306
DB_NAME=reg-system
DB_USER=reguser
DB_PASSWORD=regpassword
```

The application automatically reads these environment variables.

## 📊 Database Schema

### Tables
- **user** - Application users
- **course** - Course information
- **department** - Department listing  
- **enroll** - Course enrollments

See `src/main/database/database.sql` for full schema.

## 🎮 Usage

### Starting the Application

1. **Start Database:**
   ```bash
   docker-compose up -d
   ```

2. **Run Application:**
   ```bash
   ./mvnw clean javafx:run
   ```

3. **Access Database Directly (Optional):**
   ```bash
   ./docker-util.sh shell
   # or
   docker exec -it register-app-db mariadb -ureguser -pregpassword reg-system
   ```

### Managing Docker

```bash
# View status
./docker-util.sh status

# View logs
./docker-util.sh logs

# Restart
./docker-util.sh restart

# Reset database
./docker-util.sh reset

# Stop
docker-compose stop

# Full cleanup
./docker-util.sh clean
```

## 🔌 Connection Details

### Runtime
- **Host:** localhost
- **Port:** 3306 (or `DB_PORT` from `.env`)
- **Database:** reg-system (or `DB_NAME` from `.env`)
- **User:** reguser (or `DB_USER` from `.env`)
- **Password:** regpassword (or `DB_PASSWORD` from `.env`)

### Key Improvements
- ✅ Connection pooling with HikariCP
- ✅ Automatic resource cleanup (try-with-resources)
- ✅ Proper exception logging
- ✅ Environment variable configuration
- ✅ Graceful shutdown handling
- ✅ Health checks and status monitoring

## 🛠️ Build & Run

### Build
```bash
./mvnw clean compile
./mvnw clean package
```

### Run
```bash
# Development
./mvnw clean javafx:run

# Packaged JAR
java -jar target/register-1.0-SNAPSHOT.jar
```

### Run Tests
```bash
./mvnw test
```

## 📚 Development

### Hot Reload
Application restarts are needed for Java. For rapid development:
1. Edit `.java` file
2. Stop application (Ctrl+C)
3. Run: `./mvnw clean javafx:run`
4. Test changes

### IDE Setup
- Import as Maven project
- Ensure JDK 19+ is configured
- Use JavaFX SDK bundled by Maven
- Resources (`fxml` files) in `src/main/resources`

### Adding Dependencies
Edit `pom.xml` and rebuild:
```bash
./mvnw clean compile
```

## 🐛 Troubleshooting

### Database Connection Error
```bash
# Check if container is healthy
docker-compose ps

# View logs
docker-compose logs mariadb

# Restart
docker-compose restart mariadb
```

### Port Already in Use
```bash
# Change DB_PORT in .env
DB_PORT=3307

# Restart
docker-compose down && docker-compose up -d
```

### Application Won't Start
```bash
# Rebuild and clear cache
./mvnw clean compile

# Check Docker
docker ps
docker-compose logs

# Verify Java version
java --version
```

See [DOCKER_SETUP.md](DOCKER_SETUP.md) for more troubleshooting.

## 📦 Dependencies

All dependencies are managed by Maven in `pom.xml`:

### Core
- JavaFX 20-ea+4 (UI)
- MariaDB JDBC Driver 3.3.0 (Database)

### Data Access
- HikariCP 5.1.0 (Connection pooling)

### Logging
- SLF4J 2.0.7 (Logging facade)

### Testing
- JUnit 5.9.1 (Unit tests)

## 🚢 Deployment

### Docker Image Build
```bash
docker build -t register-app:latest .
```

### Deploy
For production deployment, see recommendations in [DOCKER_SETUP.md](DOCKER_SETUP.md#production).

## 📝 License

[Add your license here]

## 👥 Contributors

[Add contributors here]

## 📞 Support

For issues or questions:
1. Check [DOCKER_SETUP.md](DOCKER_SETUP.md#troubleshooting)
2. Review application logs
3. Verify Docker and database status
4. Check `.env` configuration

---

**Last Updated:** April 2026
