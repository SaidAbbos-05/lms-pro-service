

```
Generate a complete Learning Management System (LMS) frontend application with the following specifications:

### Technology Stack
- Framework: React 18+ with TypeScript
- State Management: Redux Toolkit
- HTTP Client: Axios with interceptors
- Styling: Tailwind CSS + shadcn/ui components
- Routing: React Router v6
- Forms: React Hook Form + Zod validation
- Charts: Recharts for analytics
- Date Handling: Day.js
- Build Tool: Vite

### Backend API Configuration
- API Base URL: http://localhost:8080/api/v1
- All endpoints require JSON content-type
- Response format: JSON with typed DTOs
- Error handling: HTTP status codes and error messages
- No authentication implemented yet (prepare for JWT integration)

### Application Structure
```
src/
├── components/
│   ├── common/
│   │   ├── Navbar
│   │   ├── Sidebar
│   │   ├── Footer
│   │   └── Layout
│   ├── schedule/
│   │   ├── ScheduleList
│   │   ├── ScheduleForm
│   │   ├── ScheduleDetail
│   │   └── ScheduleCalendar
│   ├── attendance/
│   │   ├── AttendanceList
│   │   ├── AttendanceForm
│   │   ├── AttendanceReport
│   │   └── AttendanceHistory
│   ├── course/
│   │   ├── CourseList
│   │   ├── CourseForm
│   │   └── CourseDetail
│   ├── group/
│   │   ├── GroupList
│   │   ├── GroupForm
│   │   ├── GroupDetail
│   │   └── GroupMembers
│   ├── room/
│   │   ├── RoomList
│   │   ├── RoomForm
│   │   └── RoomDetail
│   ├── user/
│   │   ├── UserList
│   │   ├── UserForm
│   │   ├── UserDetail
│   │   └── UserManagement
│   └── dashboard/
│       ├── Dashboard
│       ├── StatsCards
│       ├── UpcomingClasses
│       └── RecentActivity
├── services/
│   ├── api/
│   │   ├── scheduleService.ts
│   │   ├── attendanceService.ts
│   │   ├── courseService.ts
│   │   ├── groupService.ts
│   │   ├── roomService.ts
│   │   ├── userService.ts
│   │   └── axiosInstance.ts
│   └── hooks/
│       ├── useSchedules
│       ├── useAttendance
│       ├── useCourses
│       ├── useGroups
│       ├── useRooms
│       ├── useUsers
│       └── useAsync
├── store/
│   ├── slices/
│   │   ├── scheduleSlice
│   │   ├── attendanceSlice
│   │   ├── courseSlice
│   │   ├── groupSlice
│   │   ├── roomSlice
│   │   ├── userSlice
│   │   ├── uiSlice
│   │   └── authSlice
│   └── store.ts
├── types/
│   ├── schedule.ts
│   ├── attendance.ts
│   ├── course.ts
│   ├── group.ts
│   ├── room.ts
│   ├── user.ts
│   ├── api.ts
│   └── common.ts
├── pages/
│   ├── Dashboard
│   ├── Schedules
│   ├── Attendance
│   ├── Courses
│   ├── Groups
│   ├── Rooms
│   ├── Users
│   ├── NotFound
│   └── Error
├── hooks/
│   ├── useAuth
│   ├── useNotification
│   ├── useLoading
│   └── useForm
├── utils/
│   ├── formatters.ts
│   ├── validators.ts
│   ├── errorHandler.ts
│   └── dateUtils.ts
├── styles/
│   ├── globals.css
│   ├── tailwind.css
│   └── variables.css
├── App.tsx
└── main.tsx

### Core Features Required

#### 1. Dashboard
- Display key statistics
- Show upcoming classes/schedules
- Display student attendance summary
- Quick actions for common tasks
- Recent activity feed
- Welcome message with user info

#### 2. Schedule Management
- List all schedules with filters (by group, teacher, room, day)
- Create new schedules with form validation
- Edit existing schedules
- Delete schedules with confirmation
- View schedule details
- Visual calendar view for schedules
- Filter by day of week
- Color coding for different teachers

#### 3. Attendance Management
- List attendance records with pagination
- Create attendance records for students
- Update attendance status (PRESENT, ABSENT, LATE, EXCUSED)
- Filter by date, student, group, or schedule
- Generate attendance reports
- Export attendance data
- Attendance statistics and charts
- View student attendance history

#### 4. Course Management
- List all courses with search
- Create, edit, delete courses
- View course details with associated groups
- Course activation/deactivation toggle
- Sort by name, creation date

#### 5. Group Management
- List all groups with filters
- Create, edit, delete groups
- View group details and members
- Add/remove members from groups
- Assign courses to groups
- View group statistics

#### 6. Room Management
- List all available rooms
- Create, edit, delete rooms
- View room details and capacity
- Check room availability for schedules
- Room status management

#### 7. User Management
- List users with roles (teacher, student, admin)
- Create, edit, delete user accounts
- User profile management
- Assign users to groups
- Bulk user import from CSV (future feature)
- User status management

#### 8. Common Features
- Responsive design (mobile, tablet, desktop)
- Dark/Light theme toggle
- Search functionality across modules
- Pagination for lists
- Loading states and skeleton screens
- Error handling with user-friendly messages
- Success notifications for CRUD operations
- Toast notifications for alerts
- Confirmation dialogs for destructive actions
- Form validation with real-time feedback
- Data table with sorting and filtering

### Required UI Components
- Data Tables (with sorting, filtering, pagination)
- Forms (with validation, error display)
- Modal Dialogs (for confirmations)
- Toast Notifications
- Loading Spinners
- Cards with shadows
- Navigation Menu/Sidebar
- Breadcrumbs
- Search Bars
- Filter Dropdowns
- Date/Time Pickers
- Select Components
- Input Fields (text, email, password, etc.)
- Buttons with variants
- Badge/Tag Components
- Statistics Cards
- Charts and Graphs

### API Integration Requirements
- Base URL configuration
- Error handling with specific error types
- Request/response interceptors
- Loading state management
- Caching mechanism
- Retry logic for failed requests
- Proper HTTP method usage (GET, POST, PUT, DELETE)
- Form data serialization
- Query parameter handling

### Routing Structure
- /dashboard - Main dashboard
- /schedules - Schedule list
- /schedules/new - Create schedule
- /schedules/:id - Edit schedule
- /schedules/:id/view - View schedule details
- /attendance - Attendance list
- /attendance/new - Create attendance record
- /attendance/:id - Edit attendance
- /courses - Course list
- /courses/new - Create course
- /courses/:id - Edit course
- /groups - Group list
- /groups/new - Create group
- /groups/:id - Edit group
- /groups/:id/members - Manage group members
- /rooms - Room list
- /rooms/new - Create room
- /rooms/:id - Edit room
- /users - User management
- /users/new - Create user
- /users/:id - Edit user
- /404 - Not found page
- /error - Error page

### State Management
- Redux store with slices for each module
- Async thunks for API calls
- Selectors for derived state
- Error state management
- Loading state management
- UI state for modals, filters, etc.

### Validation Rules
- Form validation using Zod schemas
- Real-time validation feedback
- Custom validators for business rules
- Email validation
- Time range validation (start < end)
- Required field validation
- Unique constraint validation (on backend confirmation)

### Styling Guidelines
- Use Tailwind CSS utility classes
- Implement shadcn/ui component library
- Consistent color scheme (primary, secondary, danger, success, warning, info)
- Responsive breakpoints (mobile, tablet, desktop)
- Consistent spacing and sizing
- Accessibility compliant (WCAG 2.1 AA)
- Dark mode support

### Performance Optimizations
- Code splitting for routes
- Lazy loading of components
- Image optimization
- Debounced search
- Memoized selectors
- Redux selector optimization
- Virtual scrolling for large lists
- Caching strategies

### Testing (Optional but recommended)
- Unit tests with Vitest
- Component tests with React Testing Library
- API service tests
- Redux store tests
- E2E tests with Playwright

### Build Configuration
- Vite for fast development
- Environment variable management
- Production build optimization
- Source map generation
- CSS minification
- JS minification and bundling

### Installation & Usage
1. npm install - Install dependencies
2. npm run dev - Start development server
3. npm run build - Build for production
4. npm run preview - Preview production build
5. npm run test - Run tests

Ensure the frontend is production-ready, fully typed, and follows React best practices.
```

---

## 🔄 Integration Points

The frontend will communicate with these backend endpoints:

### Schedules
```
GET    /api/v1/schedules
POST   /api/v1/schedules
PUT    /api/v1/schedules/{id}
DELETE /api/v1/schedules/{id}
GET    /api/v1/schedules/by-group/{groupId}
GET    /api/v1/schedules/by-teacher/{teacherId}
GET    /api/v1/schedules/by-room/{roomId}
GET    /api/v1/schedules/by-day/{dayOfWeek}
```

### Attendance
```
GET    /api/v1/attendance-grades
POST   /api/v1/attendance-grades
PUT    /api/v1/attendance-grades/{id}
DELETE /api/v1/attendance-grades/{id}
```

### Courses
```
GET    /api/v1/courses
POST   /api/v1/courses
PUT    /api/v1/courses/{id}
DELETE /api/v1/courses/{id}
```

### Groups
```
GET    /api/v1/groups
POST   /api/v1/groups
PUT    /api/v1/groups/{id}
DELETE /api/v1/groups/{id}
```

### Rooms
```
GET    /api/v1/rooms
POST   /api/v1/rooms
PUT    /api/v1/rooms/{id}
DELETE /api/v1/rooms/{id}
```

### Users
```
GET    /api/v1/users
POST   /api/v1/users
PUT    /api/v1/users/{id}
DELETE /api/v1/users/{id}
```

### User-Groups
```
GET    /api/v1/user-groups
POST   /api/v1/user-groups
DELETE /api/v1/user-groups/{id}
```

---

## 📊 Data Models to Implement

### Schedule
```typescript
interface Schedule {
  id: number;
  groupId: number;
  groupName: string;
  teacherId: number;
  teacherName: string;
  dayOfWeek: string; // MONDAY, TUESDAY, etc.
  startTime: string; // HH:mm:ss
  endTime: string;   // HH:mm:ss
  roomId: number;
  roomName: string;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}
```

### Attendance
```typescript
interface AttendanceGrade {
  id: number;
  studentId: number;
  studentName: string;
  groupId: number;
  groupName: string;
  scheduleId?: number;
  date: string; // YYYY-MM-DD
  status: 'PRESENT' | 'ABSENT' | 'LATE' | 'EXCUSED';
  notes?: string;
  createdAt: string;
  updatedAt: string;
}
```

### Course
```typescript
interface Course {
  id: number;
  name: string;
  description?: string;
  duration?: number;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}
```

### Group
```typescript
interface Group {
  id: number;
  name: string;
  description?: string;
  courseId: number;
  courseName?: string;
  active?: boolean;
  createdAt: string;
  updatedAt: string;
}
```

### Room
```typescript
interface Room {
  id: number;
  name: string;
  number: number;
  description?: string;
  enabled: boolean;
}
```

### User
```typescript
interface User {
  id: number;
  firstName: string;
  lastName: string;
  middleName?: string;
  email: string;
  phone?: string;
  role: string;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}
```

---

## 🎨 Design Specifications

- **Color Scheme:**
  - Primary: #2563EB (Blue)
  - Secondary: #7C3AED (Purple)
  - Success: #10B981 (Green)
  - Warning: #F59E0B (Orange)
  - Danger: #EF4444 (Red)
  - Gray: #6B7280

- **Typography:**
  - Headings: Relative font sizes (h1-h6)
  - Body: 14px-16px
  - Small text: 12px

- **Spacing:** 8px base unit (8, 16, 24, 32, 40, 48)

- **Border Radius:** 4px, 8px, 12px

- **Shadows:** Subtle shadows for depth

---

## 🚀 Deployment

The frontend should be deployable to:
- Vercel
- Netlify
- GitHub Pages
- Traditional web servers
- Docker containers

---

## ✅ Completion Checklist

- [ ] All pages/components created
- [ ] API services fully integrated
- [ ] Redux store configured
- [ ] Routing set up
- [ ] Error handling implemented
- [ ] Loading states added
- [ ] Form validation working
- [ ] Responsive design tested
- [ ] Dark mode working
- [ ] Production build optimized
- [ ] Documentation complete

---

**Frontend Generation Date:** April 12, 2026
**Backend API Ready:** ✅ Yes
**Current Backend Version:** 0.0.1-SNAPSHOT
**Target Frontend Version:** 1.0.0
```

---

New API Endpoints
1. Create Teacher (Admin Only)
POST /api/v1/users/teachers
Content-Type: application/json
Authorization: Bearer <admin-jwt-token>
Security: @PreAuthorize("hasRole('ADMIN')") - Only admins can access

Request Body:

{
  "firstName": "John",
  "lastName": "Smith",
  "middleName": "Robert",
  "username": "john_smith",
  "email": "john.smith@school.com",
  "phone": "+998901234567",
  "password": "secure_password_123"
}
Response (201 Created):

{
  "id": 5,
  "firstName": "John",
  "lastName": "Smith",
  "middleName": "Robert",
  "username": "john_smith",
  "email": "john.smith@school.com",
  "phone": "+998901234567",
  "role": "TEACHER",
  "active": true,
  "createdAt": "2026-04-12T15:30:00",
  "updatedAt": "2026-04-12T15:30:00"
}
Error Responses:

403 Forbidden - User is not an admin
400 Bad Request - Invalid request data
409 Conflict - Username/email already exists
2. Create Admin (Admin Only)
POST /api/v1/users/admins
Content-Type: application/json
Authorization: Bearer <admin-jwt-token>
Security: @PreAuthorize("hasRole('ADMIN')") - Only admins can access

Request Body:

{
  "firstName": "Sarah",
  "lastName": "Johnson",
  "middleName": null,
  "username": "sarah_admin",
  "email": "sarah.johnson@school.com",
  "phone": "+998987654321",
  "password": "admin_secure_456"
}
Response (201 Created):

{
  "id": 6,
  "firstName": "Sarah",
  "lastName": "Johnson",
  "middleName": null,
  "username": "sarah_admin",
  "email": "sarah.johnson@school.com",
  "phone": "+998987654321",
  "role": "ADMIN",
  "active": true,
  "createdAt": "2026-04-12T15:35:00",
  "updatedAt": "2026-04-12T15:35:00"
}

Create Teacher (Admin Only)
curl -X POST http://localhost:8080/api/v1/users/teachers \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -d '{
    "firstName": "John",
    "lastName": "Smith",
    "username": "john_smith",
    "email": "john.smith@school.com",
    "password": "secure_password_123"
  }'
Create Admin (Admin Only)
curl -X POST http://localhost:8080/api/v1/users/admins \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -d '{
    "firstName": "Sarah",
    "lastName": "Johnson",
    "username": "sarah_admin",
    "email": "sarah.johnson@school.com",
    "password": "admin_secure_456"
  }'
Frontend Integration
Admin Dashboard - Create Teacher Form
// Only show to admins
{userRole === 'ADMIN' && (
  <div className="admin-panel">
    <h3>Create New Teacher</h3>
    <form onSubmit={handleCreateTeacher}>
      <input name="firstName" placeholder="First Name" required />
      <input name="lastName" placeholder="Last Name" required />
      <input name="username" placeholder="Username" required />
      <input name="email" placeholder="Email" type="email" required />
      <input name="password" placeholder="Password" type="password" required />
      <button type="submit">Create Teacher</button>
    </form>
  </div>
)}
API Call from Frontend
const createTeacher = async (teacherData: CreateUserRequest) => {
  try {
    const response = await api.post('/users/teachers', teacherData);
    return response.data;
  } catch (error) {
    if (error.response?.status === 403) {
      throw new Error('Only administrators can create teachers');
    }
    throw error;
  }
};

Role-Based Access Summary
Admin Permissions
✅ Create teachers
✅ Create admins
✅ Manage all users
✅ Access all endpoints
✅ System administration
Teacher Permissions
❌ Cannot create teachers
❌ Cannot create admins
✅ Can manage their groups
✅ Can create schedules
✅ Can view their students
Student Permissions
❌ Cannot create any users
❌ Limited to personal data
✅ View own profile
✅ View own schedules
✅ View own attendance
Error Handling
Common Error Scenarios
1. Unauthorized Access (403 Forbidden)
{
  "timestamp": "2026-04-12T15:30:00",
  "status": 403,
  "error": "Forbidden",
  "message": "Access Denied",
  "path": "/api/v1/users/teachers"
}
2. Invalid Request Data (400 Bad Request)
{
  "timestamp": "2026-04-12T15:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "errors": [
    "username: Username is required",
    "email: Invalid email format"
  ]
}
3. Duplicate Data (409 Conflict)
{
  "timestamp": "2026-04-12T15:30:00",
  "status": 409,
  "error": "Conflict",
  "message": "Username already exists"
}

