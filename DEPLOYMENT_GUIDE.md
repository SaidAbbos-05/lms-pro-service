# Deployment Guide for LMS Pro Service

## Pre-Deployment Checklist

- [x] Code compiles successfully
- [x] All CRUD operations implemented
- [x] DTOs used for all API responses
- [x] Database entities created with relationships
- [x] Services implement business logic with validation
- [x] Controllers implement REST APIs
- [x] Schedule feature fully implemented
- [x] Attendance feature fixed and working
- [x] Logging configured (SLF4J)
- [x] Error handling implemented

---

## System Requirements

### Minimum Requirements
- **Java:** OpenJDK 17 or later
- **PostgreSQL:** 12 or later
- **RAM:** 2GB minimum
- **Disk Space:** 500MB minimum

### Recommended Requirements
- **Java:** OpenJDK 21 LTS
- **PostgreSQL:** 15 or later
- **RAM:** 4GB or more
- **Disk Space:** 2GB

---

## Database Setup

### 1. Create PostgreSQL Database

```sql
-- Connect to PostgreSQL as admin
CREATE DATABASE lms_pro_db;

-- Create user with privileges
CREATE USER lms_user WITH PASSWORD 'secure_password_here';
ALTER ROLE lms_user SET client_encoding TO 'utf8';
ALTER ROLE lms_user SET default_transaction_isolation TO 'read committed';
ALTER ROLE lms_user SET default_transaction_deferrable TO on;
ALTER ROLE lms_user SET timezone TO 'UTC';
GRANT ALL PRIVILEGES ON DATABASE lms_pro_db TO lms_user;
```

### 2. Configure Application Properties

Edit `src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: lms-pro-service
  
  datasource:
    url: jdbc:postgresql://localhost:5432/lms_pro_db
    username: lms_user
    password: secure_password_here
    driver-class-name: org.postgresql.Driver
  
  jpa:
    hibernate:
      ddl-auto: validate
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQL13Dialect
        format_sql: true
        jdbc:
          batch_size: 20
          fetch_size: 50
        order_inserts: true
        order_updates: true
  
  liquibase:
    enabled: true
    change-log: classpath:db/changelog/db.changelog-master.xml
  
  servlet:
    multipart:
      max-file-size: 10MB
      max-request-size: 10MB

server:
  port: 8080
  servlet:
    context-path: /
  compression:
    enabled: true
    min-response-size: 1024

logging:
  level:
    root: INFO
    uz.said.lmsproservice: DEBUG
    org.springframework.web: INFO
    org.hibernate.SQL: DEBUG
    org.hibernate.type.descriptor.sql.BasicBinder: TRACE
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/lms-pro-service.log
    max-size: 10MB
    max-history: 10
```

---

## Build Process

### 1. Clean Build

```bash
cd lms-pro-service
./gradlew clean build -x test
```

### 2. Create JAR Package

```bash
./gradlew bootJar
```

The JAR file will be created at: `build/libs/lms-pro-service-0.0.1-SNAPSHOT.jar`

---

## Deployment Options

### Option 1: Docker Deployment (Recommended)

#### 1. Create Dockerfile

```dockerfile
FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy JAR
COPY build/libs/lms-pro-service-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
```

#### 2. Create docker-compose.yml

```yaml
version: '3.8'

services:
  postgres:
    image: postgres:15-alpine
    environment:
      POSTGRES_DB: lms_pro_db
      POSTGRES_USER: lms_user
      POSTGRES_PASSWORD: secure_password_here
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U lms_user"]
      interval: 10s
      timeout: 5s
      retries: 5

  lms-app:
    build: .
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/lms_pro_db
      SPRING_DATASOURCE_USERNAME: lms_user
      SPRING_DATASOURCE_PASSWORD: secure_password_here
    ports:
      - "8080:8080"
    depends_on:
      postgres:
        condition: service_healthy
    restart: unless-stopped

volumes:
  postgres_data:
```

#### 3. Build and Run with Docker

```bash
docker-compose up -d
```

---

### Option 2: Traditional Server Deployment

#### 1. Install Java

```bash
# Linux (Ubuntu/Debian)
sudo apt-get install openjdk-21-jdk

# Verify installation
java -version
```

#### 2. Create System User

```bash
sudo useradd -m -s /bin/bash lmsapp
sudo su - lmsapp
```

#### 3. Deploy JAR

```bash
mkdir -p /opt/lms-pro-service
cp build/libs/lms-pro-service-0.0.1-SNAPSHOT.jar /opt/lms-pro-service/
```

#### 4. Create Systemd Service

Create `/etc/systemd/system/lms-pro-service.service`:

```ini
[Unit]
Description=LMS Pro Service
After=network.target

[Service]
Type=simple
User=lmsapp
WorkingDirectory=/opt/lms-pro-service
ExecStart=/usr/bin/java -jar lms-pro-service-0.0.1-SNAPSHOT.jar
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
```

#### 5. Start Service

```bash
sudo systemctl daemon-reload
sudo systemctl enable lms-pro-service
sudo systemctl start lms-pro-service
sudo systemctl status lms-pro-service
```

---

## Environment Configuration

### Production Environment Variables

```bash
# Database
DB_URL=jdbc:postgresql://db-server:5432/lms_pro_db
DB_USER=lms_user
DB_PASSWORD=production_password

# Server
SERVER_PORT=8080
SERVER_SERVLET_CONTEXT_PATH=/api

# Logging
LOG_LEVEL=INFO
LOG_FILE=/var/log/lms-pro-service/app.log

# Security (to be implemented)
JWT_SECRET=your-secret-key
JWT_EXPIRATION=3600000
```

---

## Health Check

### 1. Check Application Status

```bash
curl -X GET http://localhost:8080/actuator/health
```

### 2. Check Database Connection

```bash
curl -X GET http://localhost:8080/api/v1/schedules
```

Expected response: 200 OK with schedule data

---

## Database Backup

### Backup PostgreSQL

```bash
pg_dump -U lms_user -h localhost lms_pro_db > lms_backup_$(date +%Y%m%d).sql
```

### Restore PostgreSQL

```bash
psql -U lms_user -h localhost lms_pro_db < lms_backup_20260412.sql
```

---

## Monitoring

### View Logs

```bash
# Live logs
tail -f logs/lms-pro-service.log

# Last 100 lines
tail -100 logs/lms-pro-service.log

# Search for errors
grep ERROR logs/lms-pro-service.log
```

### Monitor System Resources

```bash
# Check Java process
ps aux | grep java

# Monitor memory
jps -lvm

# Check disk space
df -h
```

---

## API Endpoints Health Check

Run the following endpoints to verify deployment:

```bash
# Test Schedule Endpoints
curl -X GET http://localhost:8080/api/v1/schedules

# Test Attendance Endpoints
curl -X GET http://localhost:8080/api/v1/attendance-grades

# Test Group Endpoints
curl -X GET http://localhost:8080/api/v1/groups

# Test Course Endpoints
curl -X GET http://localhost:8080/api/v1/courses

# Test Room Endpoints
curl -X GET http://localhost:8080/api/v1/rooms

# Test User Endpoints
curl -X GET http://localhost:8080/api/v1/users
```

---

## Troubleshooting

### Issue: Connection Refused

```
java.sql.SQLException: Cannot get a connection, pool error Timeout waiting for idle object
```

**Solution:** Verify PostgreSQL is running and connection details are correct

```bash
psql -U lms_user -h localhost -d lms_pro_db -c "SELECT 1"
```

### Issue: Out of Memory

```
java.lang.OutOfMemoryError: Java heap space
```

**Solution:** Increase heap size

```bash
export JAVA_OPTS="-Xms1g -Xmx2g"
java -jar lms-pro-service-0.0.1-SNAPSHOT.jar
```

### Issue: Port Already in Use

```
Caused by: java.net.BindException: Address already in use
```

**Solution:** Change port in application.yml or kill process

```bash
# Find process using port 8080
lsof -i :8080

# Kill process
kill -9 <PID>
```

---

## Security Checklist

- [ ] Change default database password
- [ ] Use HTTPS/SSL in production
- [ ] Configure JWT authentication (recommended)
- [ ] Implement rate limiting
- [ ] Enable CORS appropriately
- [ ] Set up firewall rules
- [ ] Enable database backups
- [ ] Configure log rotation
- [ ] Set up monitoring and alerts
- [ ] Regular security updates

---

## Performance Tuning

### Database Connection Pool

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
```

### JPA/Hibernate Optimization

```yaml
spring:
  jpa:
    properties:
      hibernate:
        jdbc:
          batch_size: 20
          fetch_size: 50
        order_inserts: true
        order_updates: true
        generate_statistics: false
```

---

## Deployment Timeline

| Step | Time |
|------|------|
| Database Setup | 5 min |
| Application Build | 2 min |
| Docker Build (optional) | 3 min |
| Deployment | 2 min |
| Verification | 5 min |
| **Total** | **~17 min** |

---

## Post-Deployment Steps

1. ✅ Create initial admin user
2. ✅ Create sample groups and courses
3. ✅ Assign teachers to groups
4. ✅ Configure access controls
5. ✅ Set up monitoring
6. ✅ Enable automated backups
7. ✅ Configure email notifications (future)
8. ✅ Document for ops team

---

**Last Updated:** April 12, 2026
**Status:** Ready for Production Deployment

