# Testing Guide for Schedule and Attendance Features

## Prerequisites
- Spring Boot 3.x running on `http://localhost:8080`
- PostgreSQL database configured and running
- Postman or cURL for API testing

## Initial Setup

### 1. Ensure Sample Data Exists
Before testing the Schedule and Attendance endpoints, make sure you have:
- At least one User (teacher)
- At least one User (student)
- At least one Group
- At least one Room
- At least one Course

You can create these using the existing endpoints:
```
POST /api/v1/users
POST /api/v1/groups
POST /api/v1/rooms
POST /api/v1/courses
```

---

## Schedule Testing

### Test 1: Create a Schedule
**Endpoint:** `POST /api/v1/schedules`

**Test Data:**
```json
{
  "groupId": 1,
  "teacherId": 1,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "10:30:00",
  "roomId": 1
}
```

**Expected Response:** 200 OK with created schedule object
**Assertions:**
- Response contains `id` field (auto-generated)
- `groupId` equals request value
- `teacherId` equals request value
- `active` is `true` by default
- `createdAt` and `updatedAt` are set

---

### Test 2: Get All Schedules
**Endpoint:** `GET /api/v1/schedules`

**Expected Response:** 200 OK with array of schedules
**Assertions:**
- Response is a list
- Each schedule has all required fields
- `groupName` and `teacherName` are populated

---

### Test 3: Get Schedule by ID
**Endpoint:** `GET /api/v1/schedules/1` (where 1 is the ID from Test 1)

**Expected Response:** 200 OK with single schedule object
**Assertions:**
- Response contains the correct schedule
- All fields are populated with correct values

---

### Test 4: Get Schedules by Group
**Endpoint:** `GET /api/v1/schedules/by-group/1`

**Expected Response:** 200 OK with schedules filtered by group
**Assertions:**
- All returned schedules have `groupId` = 1
- Response is a list of schedules

---

### Test 5: Get Schedules by Teacher
**Endpoint:** `GET /api/v1/schedules/by-teacher/1`

**Expected Response:** 200 OK with schedules filtered by teacher
**Assertions:**
- All returned schedules have `teacherId` = 1
- Response is a list of schedules

---

### Test 6: Get Schedules by Room
**Endpoint:** `GET /api/v1/schedules/by-room/1`

**Expected Response:** 200 OK with schedules filtered by room
**Assertions:**
- All returned schedules have `roomId` = 1
- Response is a list of schedules

---

### Test 7: Get Schedules by Day of Week
**Endpoint:** `GET /api/v1/schedules/by-day/MONDAY`

**Expected Response:** 200 OK with schedules for Monday
**Assertions:**
- All returned schedules have `dayOfWeek` = MONDAY
- Response is a list of schedules

---

### Test 8: Update Schedule
**Endpoint:** `PUT /api/v1/schedules/1`

**Test Data (partial update):**
```json
{
  "dayOfWeek": "TUESDAY",
  "startTime": "10:00:00",
  "endTime": "11:30:00"
}
```

**Expected Response:** 200 OK with updated schedule
**Assertions:**
- `dayOfWeek` changed to TUESDAY
- `startTime` changed to 10:00:00
- Other fields remain unchanged
- `updatedAt` timestamp is newer than before

---

### Test 9: Update Schedule - Full Update
**Endpoint:** `PUT /api/v1/schedules/1`

**Test Data:**
```json
{
  "groupId": 2,
  "teacherId": 2,
  "dayOfWeek": "WEDNESDAY",
  "startTime": "14:00:00",
  "endTime": "15:30:00",
  "roomId": 2,
  "active": false
}
```

**Expected Response:** 200 OK with completely updated schedule
**Assertions:**
- All fields match request values
- `active` is now `false`

---

### Test 10: Delete Schedule
**Endpoint:** `DELETE /api/v1/schedules/1`

**Expected Response:** 204 No Content
**Assertions:**
- No response body
- HTTP Status is 204

---

### Test 11: Verify Schedule is Deleted
**Endpoint:** `GET /api/v1/schedules/1`

**Expected Response:** 404 Not Found
**Assertions:**
- Schedule no longer exists

---

### Test 12: Error Handling - Invalid Group ID
**Endpoint:** `POST /api/v1/schedules`

**Test Data:**
```json
{
  "groupId": 99999,
  "teacherId": 1,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "10:30:00",
  "roomId": 1
}
```

**Expected Response:** 500 Internal Server Error or 400 Bad Request
**Assertions:**
- Error message contains "Group not found"

---

### Test 13: Error Handling - Invalid Teacher ID
**Endpoint:** `POST /api/v1/schedules`

**Test Data:**
```json
{
  "groupId": 1,
  "teacherId": 99999,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00",
  "endTime": "10:30:00",
  "roomId": 1
}
```

**Expected Response:** 500 Internal Server Error or 400 Bad Request
**Assertions:**
- Error message contains "Teacher not found"

---

## Attendance Grade Testing

### Test 1: Create Attendance Record
**Endpoint:** `POST /api/v1/attendance-grades`

**Test Data:**
```json
{
  "studentId": 2,
  "groupId": 1,
  "scheduleId": 1,
  "date": "2026-04-12",
  "status": "PRESENT",
  "notes": "Student was present in class"
}
```

**Expected Response:** 200 OK with created attendance record
**Assertions:**
- Response contains `id` field (auto-generated)
- `status` is PRESENT
- `createdAt` and `updatedAt` are set
- `studentName` and `groupName` are populated

---

### Test 2: Get All Attendance Records
**Endpoint:** `GET /api/v1/attendance-grades`

**Expected Response:** 200 OK with array of records
**Assertions:**
- Response is a list
- Each record has all required fields

---

### Test 3: Get Attendance Record by ID
**Endpoint:** `GET /api/v1/attendance-grades/1` (where 1 is from Test 1)

**Expected Response:** 200 OK with single record
**Assertions:**
- Correct record is returned
- All fields are populated

---

### Test 4: Update Attendance Status
**Endpoint:** `PUT /api/v1/attendance-grades/1`

**Test Data:**
```json
{
  "status": "ABSENT",
  "notes": "Student was absent"
}
```

**Expected Response:** 200 OK with updated record
**Assertions:**
- `status` changed to ABSENT
- `notes` updated
- Other fields remain unchanged

---

### Test 5: Create Record with LATE Status
**Endpoint:** `POST /api/v1/attendance-grades`

**Test Data:**
```json
{
  "studentId": 2,
  "groupId": 1,
  "scheduleId": 1,
  "date": "2026-04-13",
  "status": "LATE",
  "notes": "Student arrived 15 minutes late"
}
```

**Expected Response:** 200 OK
**Assertions:**
- `status` is LATE
- Record created successfully

---

### Test 6: Create Record with Default Status
**Endpoint:** `POST /api/v1/attendance-grades`

**Test Data:**
```json
{
  "studentId": 2,
  "groupId": 1,
  "scheduleId": 1,
  "date": "2026-04-14"
}
```

**Expected Response:** 200 OK
**Assertions:**
- `status` defaults to PRESENT
- Record created successfully

---

### Test 7: Delete Attendance Record
**Endpoint:** `DELETE /api/v1/attendance-grades/1`

**Expected Response:** 204 No Content
**Assertions:**
- No response body
- HTTP Status is 204

---

## Performance Testing

### Test Load: Create 100 Schedules
```bash
#!/bin/bash
for i in {1..100}; do
  curl -X POST http://localhost:8080/api/v1/schedules \
    -H "Content-Type: application/json" \
    -d "{
      \"groupId\": 1,
      \"teacherId\": 1,
      \"dayOfWeek\": \"MONDAY\",
      \"startTime\": \"09:00:00\",
      \"endTime\": \"10:30:00\",
      \"roomId\": 1
    }"
done
```

**Expectations:**
- All requests should complete successfully
- Response time should be < 1 second per request
- No database errors

---

## Data Validation Testing

### Test 1: Invalid Time Range
**Endpoint:** `POST /api/v1/schedules`

**Test Data:**
```json
{
  "groupId": 1,
  "teacherId": 1,
  "dayOfWeek": "MONDAY",
  "startTime": "14:00:00",
  "endTime": "09:00:00",
  "roomId": 1
}
```

**Expected:** Should either accept or return validation error
**Note:** Current implementation doesn't validate this - consider adding validation

---

### Test 2: Missing Required Field
**Endpoint:** `POST /api/v1/schedules`

**Test Data:**
```json
{
  "groupId": 1,
  "teacherId": 1,
  "dayOfWeek": "MONDAY",
  "startTime": "09:00:00"
}
```

**Expected:** 400 Bad Request with error message

---

## Audit Trail Testing

### Test: Verify Audit Fields
**Steps:**
1. Create a schedule at time T1
2. Wait 10 seconds
3. Update the schedule at time T2
4. Get the schedule and verify:
   - `createdAt` equals T1
   - `updatedAt` equals T2
   - Both timestamps are in correct format

---

## Integration Testing

### Test: Schedule to Attendance Flow
**Steps:**
1. Create a Group
2. Create a Room
3. Create a Teacher User
4. Create a Student User
5. Create a Schedule linking Group, Teacher, and Room
6. Create an Attendance Record linking Student, Group, and Schedule
7. Verify all relationships are maintained
8. Update Schedule and verify Attendance is not affected
9. Delete Schedule and verify Attendance still exists

---

## Cleanup

After testing, clean up test data:

```bash
# Delete all attendance records
for i in {1..100}; do
  curl -X DELETE http://localhost:8080/api/v1/attendance-grades/$i
done

# Delete all schedules
for i in {1..100}; do
  curl -X DELETE http://localhost:8080/api/v1/schedules/$i
done
```

---

## Test Results Checklist

- [ ] All CRUD operations work for Schedules
- [ ] All CRUD operations work for Attendance Grades
- [ ] Filtering works by Group, Teacher, Room, Day
- [ ] Partial updates work correctly
- [ ] Error handling works for missing entities
- [ ] Audit fields (createdAt, updatedAt) are set correctly
- [ ] Related entity names are populated in DTOs
- [ ] Response times are acceptable
- [ ] No SQL errors in logs
- [ ] No validation errors for valid data

---

**Test Date:** April 12, 2026
**Tester:** QA Team
**Status:** Ready for Testing

