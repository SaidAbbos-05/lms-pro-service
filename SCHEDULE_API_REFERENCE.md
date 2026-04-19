# Schedule API Reference Guide

## API Base URL
```
http://localhost:8080/api/v1
```

---

## Schedule Management Endpoints

### 1. Get All Schedules
```
GET /schedules
```
**Response:** List of all schedules with complete details

**Example Response:**
```json
[
  {
    "id": 1,
    "groupId": 1,
    "groupName": "Group A",
    "teacherId": 5,
    "teacherName": "John Doe",
    "dayOfWeek": "MONDAY",
    "startTime": "09:00:00",
    "endTime": "10:30:00",
    "roomId": 3,
    "roomName": "Room 101",
    "active": true,
    "createdAt": "2026-04-12T10:30:00",
    "updatedAt": "2026-04-12T10:30:00"
  }
]
```

---

### 2. Get Schedule by ID
```
GET /schedules/{id}
```
**Parameters:**
- `id` (path): Schedule ID (Long)

**Response:** Single schedule object

**Example:**
```
GET /schedules/1
```

---

### 3. Get Schedules by Group
```
GET /schedules/by-group/{groupId}
```
**Parameters:**
- `groupId` (path): Group ID (Long)

**Example:**
```
GET /schedules/by-group/1
```

---

### 4. Get Schedules by Teacher
```
GET /schedules/by-teacher/{teacherId}
```
**Parameters:**
- `teacherId` (path): Teacher (User) ID (Long)

**Example:**
```
GET /schedules/by-teacher/5
```

---

### 5. Get Schedules by Room
```
GET /schedules/by-room/{roomId}
```
**Parameters:**
- `roomId` (path): Room ID (Long)

**Example:**
```
GET /schedules/by-room/3
```

---

### 6. Get Schedules by Day of Week
```
GET /schedules/by-day/{dayOfWeek}
```
**Parameters:**
- `dayOfWeek` (path): Day of week (MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY)

**Example:**
```
GET /schedules/by-day/MONDAY
```

---

### 7. Create Schedule
```
POST /schedules
Content-Type: application/json
```

**Request Body:**
```json
{
  "groupId": 1,
  "teacherId": 5,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "10:30:00",
  "roomId": 3
}
```

**Response:** Created schedule with ID and audit info

**Status Code:** 200 OK

---

### 8. Update Schedule
```
PUT /schedules/{id}
Content-Type: application/json
```

**Parameters:**
- `id` (path): Schedule ID to update (Long)

**Request Body:**
```json
{
  "groupId": 1,
  "teacherId": 5,
  "dayOfWeek": "TUESDAY",
  "startTime": "10:00:00",
  "endTime": "11:30:00",
  "roomId": 4,
  "active": true
}
```

**Note:** All fields are optional. Only provided fields will be updated.

**Response:** Updated schedule object

**Status Code:** 200 OK

---

### 9. Delete Schedule
```
DELETE /schedules/{id}
```

**Parameters:**
- `id` (path): Schedule ID to delete (Long)

**Response:** Empty body

**Status Code:** 204 No Content

---

## Attendance Grade Endpoints

### 1. Get All Attendance Records
```
GET /attendance-grades
```

### 2. Get Attendance Record by ID
```
GET /attendance-grades/{id}
```

### 3. Create Attendance Record
```
POST /attendance-grades
Content-Type: application/json
```

**Request Body:**
```json
{
  "studentId": 10,
  "groupId": 1,
  "scheduleId": 5,
  "date": "2026-04-12",
  "status": "PRESENT",
  "notes": "Attended the class"
}
```

**Status Values:** 
- `PRESENT`
- `ABSENT`
- `LATE`
- `EXCUSED`

### 4. Update Attendance Record
```
PUT /attendance-grades/{id}
Content-Type: application/json
```

**Request Body:** (All fields optional)
```json
{
  "studentId": 10,
  "groupId": 1,
  "scheduleId": 5,
  "date": "2026-04-12",
  "status": "PRESENT",
  "notes": "Updated attendance"
}
```

### 5. Delete Attendance Record
```
DELETE /attendance-grades/{id}
```

---

## Error Handling

### 404 Not Found
```json
HTTP/1.1 404 Not Found
```
Returned when requested resource doesn't exist.

### 400 Bad Request
```json
HTTP/1.1 400 Bad Request
```
Returned when validation fails (e.g., invalid groupId, teacherId, or roomId).

---

## Request/Response Headers

**Required Headers:**
```
Content-Type: application/json
```

**Response Headers:**
```
Content-Type: application/json
```

---

## Data Types

### DayOfWeek
Enum values:
- `MONDAY`
- `TUESDAY`
- `WEDNESDAY`
- `THURSDAY`
- `FRIDAY`
- `SATURDAY`
- `SUNDAY`

### AttendanceStatus
Enum values:
- `PRESENT`
- `ABSENT`
- `LATE`
- `EXCUSED`

### Time Format
- `HH:mm:ss` (e.g., "09:00:00", "14:30:00")

### Date Format
- `yyyy-MM-dd` (e.g., "2026-04-12")

### DateTime Format
- `yyyy-MM-dd'T'HH:mm:ss` (e.g., "2026-04-12T10:30:00")

---

## Sample cURL Commands

### Create Schedule
```bash
curl -X POST http://localhost:8080/api/v1/schedules \
  -H "Content-Type: application/json" \
  -d '{
    "groupId": 1,
    "teacherId": 5,
    "dayOfWeek": "MONDAY",
    "startTime": "09:00:00",
    "endTime": "10:30:00",
    "roomId": 3
  }'
```

### Get All Schedules
```bash
curl -X GET http://localhost:8080/api/v1/schedules
```

### Get Schedules by Group
```bash
curl -X GET http://localhost:8080/api/v1/schedules/by-group/1
```

### Update Schedule
```bash
curl -X PUT http://localhost:8080/api/v1/schedules/1 \
  -H "Content-Type: application/json" \
  -d '{
    "dayOfWeek": "TUESDAY",
    "startTime": "10:00:00"
  }'
```

### Delete Schedule
```bash
curl -X DELETE http://localhost:8080/api/v1/schedules/1
```

---

## Validation Rules

### Schedule Creation/Update
- `groupId`: Required, must exist in database
- `teacherId`: Required, must exist in database and be a valid user
- `dayOfWeek`: Required, must be valid enum value
- `startTime`: Required, valid time format
- `endTime`: Required, valid time format, must be after startTime
- `roomId`: Optional, if provided must exist in database

### Attendance Grade Creation/Update
- `studentId`: Required, must exist in database
- `groupId`: Required, must exist in database
- `date`: Required, valid date format
- `status`: Optional, defaults to PRESENT if not provided
- `scheduleId`: Optional, if provided must exist in database
- `notes`: Optional, string field

---

## Response Codes Summary

| Code | Meaning |
|------|---------|
| 200 | OK - Request successful |
| 204 | No Content - Request successful, no response body |
| 400 | Bad Request - Validation failed |
| 404 | Not Found - Resource doesn't exist |
| 500 | Internal Server Error - Server error |

---

**Last Updated:** April 12, 2026
**API Version:** v1

