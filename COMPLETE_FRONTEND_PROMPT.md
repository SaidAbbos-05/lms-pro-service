# 🎯 COMPLETE LMS PRO SERVICE FRONTEND - PRODUCTION READY

**Use this comprehensive prompt to generate a modern, fully-integrated React frontend for the LMS Pro Service backend.**

---

## 📋 MASTER FRONTEND GENERATION PROMPT

```
Generate a complete, production-ready Learning Management System (LMS) frontend application with modern UI/UX, full backend integration, and role-based access control.

### 🎨 Technology Stack & Architecture

#### Core Technologies
- **React 18+** with TypeScript (strict mode enabled)
- **Redux Toolkit** with RTK Query for state management
- **React Router v6** with protected routes and lazy loading
- **Axios** with interceptors, retry logic, and error handling
- **Tailwind CSS** + **shadcn/ui** for modern, accessible UI
- **React Hook Form** + **Zod** for robust form validation
- **Day.js** for date/time handling and formatting
- **Recharts** for data visualization and analytics
- **Vite** for fast development and optimized production builds

#### Additional Libraries
- **@tanstack/react-query** for server state management
- **react-hot-toast** for notifications
- **lucide-react** for consistent iconography
- **clsx** + **tailwind-merge** for conditional styling
- **@headlessui/react** for accessible components
- **react-calendar** for schedule/calendar views

### 🔐 Authentication & Role-Based Access

#### JWT Authentication (Prepare for Implementation)
- JWT token storage (localStorage + httpOnly cookies)
- Automatic token refresh
- Login/logout functionality
- Protected routes with role guards
- Token expiration handling

#### Role-Based UI Components
```typescript
// Admin-only components
{user?.role === 'ADMIN' && <AdminPanel />}

// Teacher-only features
{user?.role === 'TEACHER' && <TeacherDashboard />}

// Student-only access
{user?.role === 'STUDENT' && <StudentProfile />}
```

#### Permission Levels
- **ADMIN**: Full system access, user management, all CRUD operations
- **TEACHER**: Group management, schedule creation, attendance tracking
- **STUDENT**: View personal data, schedules, attendance records

### 🏗️ Complete Application Structure

```
src/
├── components/
│   ├── ui/                          # shadcn/ui components
│   │   ├── button.tsx
│   │   ├── input.tsx
│   │   ├── card.tsx
│   │   ├── table.tsx
│   │   ├── dialog.tsx
│   │   ├── dropdown-menu.tsx
│   │   ├── tabs.tsx
│   │   ├── badge.tsx
│   │   ├── avatar.tsx
│   │   └── ...
│   ├── layout/
│   │   ├── header.tsx
│   │   ├── sidebar.tsx
│   │   ├── footer.tsx
│   │   └── main-layout.tsx
│   ├── forms/
│   │   ├── login-form.tsx
│   │   ├── user-form.tsx
│   │   ├── schedule-form.tsx
│   │   ├── attendance-form.tsx
│   │   └── group-form.tsx
│   ├── dashboard/
│   │   ├── stats-cards.tsx
│   │   ├── recent-activity.tsx
│   │   ├── upcoming-schedules.tsx
│   │   └── quick-actions.tsx
│   ├── schedule/
│   │   ├── schedule-calendar.tsx
│   │   ├── schedule-list.tsx
│   │   ├── schedule-card.tsx
│   │   └── time-slot-picker.tsx
│   ├── attendance/
│   │   ├── attendance-table.tsx
│   │   ├── attendance-form.tsx
│   │   ├── attendance-chart.tsx
│   │   └── attendance-report.tsx
│   ├── user/
│   │   ├── user-table.tsx
│   │   ├── user-card.tsx
│   │   ├── role-badge.tsx
│   │   └── user-profile.tsx
│   ├── common/
│   │   ├── loading-spinner.tsx
│   │   ├── error-boundary.tsx
│   │   ├── confirm-dialog.tsx
│   │   ├── search-input.tsx
│   │   ├── filter-dropdown.tsx
│   │   └── pagination.tsx
│   └── icons/
│       ├── index.ts
│       └── custom-icons.tsx
├── pages/
│   ├── auth/
│   │   ├── login.tsx
│   │   └── unauthorized.tsx
│   ├── dashboard/
│   │   ├── index.tsx
│   │   └── overview.tsx
│   ├── schedules/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   ├── [id]/edit.tsx
│   │   └── calendar.tsx
│   ├── attendance/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   ├── [id]/edit.tsx
│   │   └── reports.tsx
│   ├── users/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   ├── [id]/edit.tsx
│   │   └── students.tsx
│   │   └── teachers.tsx
│   ├── courses/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   └── [id]/edit.tsx
│   ├── groups/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   ├── [id]/edit.tsx
│   │   └── [id]/members.tsx
│   ├── rooms/
│   │   ├── index.tsx
│   │   ├── create.tsx
│   │   └── [id]/edit.tsx
│   ├── profile/
│   │   └── index.tsx
│   ├── 404.tsx
│   └── 500.tsx
├── hooks/
│   ├── useAuth.ts
│   ├── useSchedules.ts
│   ├── useAttendance.ts
│   ├── useUsers.ts
│   ├── useCourses.ts
│   ├── useGroups.ts
│   ├── useRooms.ts
│   ├── useLocalStorage.ts
│   ├── useDebounce.ts
│   ├── usePagination.ts
│   └── useForm.ts
├── services/
│   ├── api/
│   │   ├── client.ts
│   │   ├── auth.ts
│   │   ├── schedules.ts
│   │   ├── attendance.ts
│   │   ├── users.ts
│   │   ├── courses.ts
│   │   ├── groups.ts
│   │   └── rooms.ts
│   └── constants/
│       ├── api-endpoints.ts
│       ├── roles.ts
│       └── config.ts
├── store/
│   ├── slices/
│   │   ├── authSlice.ts
│   │   ├── uiSlice.ts
│   │   ├── scheduleSlice.ts
│   │   ├── attendanceSlice.ts
│   │   ├── userSlice.ts
│   │   ├── courseSlice.ts
│   │   ├── groupSlice.ts
│   │   └── roomSlice.ts
│   ├── store.ts
│   └── rootReducer.ts
├── types/
│   ├── api.ts
│   ├── auth.ts
│   ├── schedule.ts
│   ├── attendance.ts
│   ├── user.ts
│   ├── course.ts
│   ├── group.ts
│   ├── room.ts
│   ├── common.ts
│   └── index.ts
├── utils/
│   ├── formatters.ts
│   ├── validators.ts
│   ├── dateUtils.ts
│   ├── errorHandler.ts
│   ├── constants.ts
│   └── helpers.ts
├── styles/
│   ├── globals.css
│   ├── tailwind.css
│   └── themes.css
├── lib/
│   ├── validations.ts
│   └── cn.ts
├── App.tsx
├── main.tsx
└── vite-env.d.ts
```

### 🎯 Core Features Implementation

#### 1. Authentication System
- Login form with validation
- JWT token management
- Automatic logout on token expiry
- Role-based route protection
- Password reset (UI ready for backend implementation)

#### 2. Dashboard (Role-Specific)
**Admin Dashboard:**
- System statistics (total users, courses, groups, rooms)
- Recent user registrations
- System health metrics
- Quick actions for user management

**Teacher Dashboard:**
- My groups and student counts
- Today's/upcoming schedules
- Recent attendance records
- Quick attendance marking

**Student Dashboard:**
- My schedule for today/week
- Recent attendance status
- Upcoming classes
- Personal statistics

#### 3. Schedule Management
- **Calendar View**: Weekly/monthly calendar with color-coded schedules
- **List View**: Filterable table with search and pagination
- **Create/Edit Forms**: Time validation, conflict detection
- **Teacher Assignment**: Dropdown with teacher list
- **Room Assignment**: Available rooms based on time slots
- **Group Assignment**: Select groups for the schedule

#### 4. Attendance Management
- **Bulk Attendance**: Mark multiple students at once
- **Individual Records**: Create/edit single attendance records
- **Status Management**: PRESENT, ABSENT, LATE, EXCUSED with colors
- **Date Filtering**: Select date ranges
- **Reports**: Generate attendance reports by group/student
- **Charts**: Visualize attendance trends

#### 5. User Management (Role-Based)
**Admin Features:**
- Create teachers and admins (special endpoints)
- View all users with role filtering
- Bulk user operations
- User status management

**Teacher Features:**
- View their students
- Add students to groups
- Manage group memberships

**Student Features:**
- View personal profile
- Update contact information

#### 6. Course & Group Management
- **Course CRUD**: Create, edit, delete courses
- **Group CRUD**: Create groups and assign courses
- **Member Management**: Add/remove students from groups
- **Course-Group Relationships**: Visual connections

#### 7. Room Management
- **Room CRUD**: Create and manage classrooms
- **Capacity Tracking**: Set and display room capacity
- **Availability Check**: Show conflicts in schedule creation
- **Status Management**: Enable/disable rooms

### 🎨 Modern UI/UX Design

#### Design System
- **Primary Colors**: Blue (#2563EB), Purple (#7C3AED)
- **Status Colors**: Green (success), Orange (warning), Red (error)
- **Neutral Grays**: #F8FAFC, #E2E8F0, #64748B, #334155
- **Typography**: Inter font family, responsive sizing
- **Spacing**: 4px base unit (4, 8, 12, 16, 20, 24, 32, 40, 48, 64)
- **Border Radius**: 6px, 8px, 12px, 16px
- **Shadows**: Subtle shadows for depth and hierarchy

#### Responsive Design
- **Mobile First**: 320px minimum width
- **Tablet**: 768px breakpoint
- **Desktop**: 1024px breakpoint
- **Large Desktop**: 1280px breakpoint
- **Flexible Layouts**: Grid and flexbox combinations

#### Accessibility (WCAG 2.1 AA)
- **Keyboard Navigation**: Full keyboard support
- **Screen Reader**: Proper ARIA labels and roles
- **Color Contrast**: Minimum 4.5:1 ratio
- **Focus Indicators**: Visible focus states
- **Semantic HTML**: Proper heading hierarchy

#### Dark Mode
- **System Preference Detection**: Automatic theme switching
- **Manual Toggle**: User preference override
- **Consistent Theming**: All components support both modes
- **Smooth Transitions**: Animated theme changes

### 🔌 Backend API Integration

#### Base Configuration
```typescript
const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api/v1';

// Axios instance with interceptors
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Request interceptor for auth
apiClient.interceptors.request.use((config) => {
  const token = localStorage.getItem('auth_token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Response interceptor for error handling
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      // Handle unauthorized
      localStorage.removeItem('auth_token');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);
```

#### Complete API Service Layer
```typescript
// Example: Schedule Service
export const scheduleService = {
  getAll: (params?: ScheduleFilters) =>
    apiClient.get<Schedule[]>('/schedules', { params }),

  getById: (id: number) =>
    apiClient.get<Schedule>(`/schedules/${id}`),

  create: (data: CreateScheduleRequest) =>
    apiClient.post<Schedule>('/schedules', data),

  update: (id: number, data: UpdateScheduleRequest) =>
    apiClient.put<Schedule>(`/schedules/${id}`, data),

  delete: (id: number) =>
    apiClient.delete(`/schedules/${id}`),

  getByGroup: (groupId: number) =>
    apiClient.get<Schedule[]>(`/schedules/by-group/${groupId}`),

  getByTeacher: (teacherId: number) =>
    apiClient.get<Schedule[]>(`/schedules/by-teacher/${teacherId}`),

  getByRoom: (roomId: number) =>
    apiClient.get<Schedule[]>(`/schedules/by-room/${roomId}`),

  getByDay: (dayOfWeek: string) =>
    apiClient.get<Schedule[]>(`/schedules/by-day/${dayOfWeek}`),
};
```

### 📊 State Management with Redux Toolkit

#### Store Configuration
```typescript
import { configureStore } from '@reduxjs/toolkit';
import { setupListeners } from '@reduxjs/toolkit/query';
import authReducer from './slices/authSlice';
import uiReducer from './slices/uiSlice';
// ... other reducers

export const store = configureStore({
  reducer: {
    auth: authReducer,
    ui: uiReducer,
    // ... other reducers
  },
  middleware: (getDefaultMiddleware) =>
    getDefaultMiddleware({
      serializableCheck: {
        ignoredActions: ['persist/PERSIST'],
      },
    }),
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;

setupListeners(store.dispatch);
```

#### Auth Slice Example
```typescript
import { createSlice, PayloadAction } from '@reduxjs/toolkit';

interface User {
  id: number;
  firstName: string;
  lastName: string;
  email: string;
  role: 'ADMIN' | 'TEACHER' | 'STUDENT';
}

interface AuthState {
  user: User | null;
  token: string | null;
  isAuthenticated: boolean;
  loading: boolean;
  error: string | null;
}

const initialState: AuthState = {
  user: null,
  token: null,
  isAuthenticated: false,
  loading: false,
  error: null,
};

const authSlice = createSlice({
  name: 'auth',
  initialState,
  reducers: {
    loginStart: (state) => {
      state.loading = true;
      state.error = null;
    },
    loginSuccess: (state, action: PayloadAction<{ user: User; token: string }>) => {
      state.user = action.payload.user;
      state.token = action.payload.token;
      state.isAuthenticated = true;
      state.loading = false;
      state.error = null;
      localStorage.setItem('auth_token', action.payload.token);
    },
    loginFailure: (state, action: PayloadAction<string>) => {
      state.loading = false;
      state.error = action.payload;
    },
    logout: (state) => {
      state.user = null;
      state.token = null;
      state.isAuthenticated = false;
      localStorage.removeItem('auth_token');
    },
  },
});

export const { loginStart, loginSuccess, loginFailure, logout } = authSlice.actions;
export default authSlice.reducer;
```

### 🛡️ Role-Based Route Protection

#### Protected Route Component
```typescript
import { Navigate, useLocation } from 'react-router-dom';
import { useSelector } from 'react-redux';
import { RootState } from '../store/store';

interface ProtectedRouteProps {
  children: React.ReactNode;
  allowedRoles?: string[];
}

const ProtectedRoute: React.FC<ProtectedRouteProps> = ({
  children,
  allowedRoles = []
}) => {
  const { isAuthenticated, user } = useSelector((state: RootState) => state.auth);
  const location = useLocation();

  if (!isAuthenticated) {
    return <Navigate to="/login" state={{ from: location }} replace />;
  }

  if (allowedRoles.length > 0 && user && !allowedRoles.includes(user.role)) {
    return <Navigate to="/unauthorized" replace />;
  }

  return <>{children}</>;
};

export default ProtectedRoute;
```

#### Route Configuration
```typescript
import { Routes, Route } from 'react-router-dom';
import ProtectedRoute from './components/common/ProtectedRoute';
import Dashboard from './pages/dashboard';
import Schedules from './pages/schedules';
import Attendance from './pages/attendance';
import Users from './pages/users';
// ... other imports

function App() {
  return (
    <Routes>
      {/* Public routes */}
      <Route path="/login" element={<Login />} />

      {/* Protected routes */}
      <Route path="/" element={
        <ProtectedRoute>
          <Dashboard />
        </ProtectedRoute>
      } />

      {/* Admin-only routes */}
      <Route path="/users" element={
        <ProtectedRoute allowedRoles={['ADMIN']}>
          <Users />
        </ProtectedRoute>
      } />

      {/* Teacher routes */}
      <Route path="/schedules" element={
        <ProtectedRoute allowedRoles={['ADMIN', 'TEACHER']}>
          <Schedules />
        </ProtectedRoute>
      } />

      {/* Student routes */}
      <Route path="/attendance" element={
        <ProtectedRoute allowedRoles={['ADMIN', 'TEACHER', 'STUDENT']}>
          <Attendance />
        </ProtectedRoute>
      } />

      {/* 404 and error routes */}
      <Route path="/404" element={<NotFound />} />
      <Route path="*" element={<Navigate to="/404" replace />} />
    </Routes>
  );
}

export default App;
```

### 📝 Form Validation with Zod

#### Validation Schemas
```typescript
import { z } from 'zod';

// User creation schema
export const createUserSchema = z.object({
  firstName: z.string().min(2, 'First name must be at least 2 characters'),
  lastName: z.string().min(2, 'Last name must be at least 2 characters'),
  email: z.string().email('Invalid email address'),
  username: z.string().min(3, 'Username must be at least 3 characters'),
  password: z.string()
    .min(8, 'Password must be at least 8 characters')
    .regex(/^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)/, 'Password must contain uppercase, lowercase, and number'),
  role: z.enum(['STUDENT', 'TEACHER', 'ADMIN']),
});

// Schedule creation schema
export const createScheduleSchema = z.object({
  groupId: z.number().positive('Group is required'),
  teacherId: z.number().positive('Teacher is required'),
  dayOfWeek: z.enum(['MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY', 'SUNDAY']),
  startTime: z.string().regex(/^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$/, 'Invalid time format'),
  endTime: z.string().regex(/^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$/, 'Invalid time format'),
  roomId: z.number().positive('Room is required'),
}).refine((data) => {
  const start = new Date(`1970-01-01T${data.startTime}:00`);
  const end = new Date(`1970-01-01T${data.endTime}:00`);
  return end > start;
}, {
  message: 'End time must be after start time',
  path: ['endTime'],
});

// Attendance schema
export const createAttendanceSchema = z.object({
  studentId: z.number().positive('Student is required'),
  groupId: z.number().positive('Group is required'),
  scheduleId: z.number().optional(),
  date: z.string().regex(/^\d{4}-\d{2}-\d{2}$/, 'Invalid date format'),
  status: z.enum(['PRESENT', 'ABSENT', 'LATE', 'EXCUSED']),
  notes: z.string().max(500, 'Notes must be less than 500 characters').optional(),
});
```

#### React Hook Form Integration
```typescript
import { useForm } from 'react-hook-form';
import { zodResolver } from '@hookform/resolvers/zod';
import { createUserSchema, type CreateUserForm } from '../lib/validations';

const CreateUserForm: React.FC = () => {
  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<CreateUserForm>({
    resolver: zodResolver(createUserSchema),
  });

  const onSubmit = async (data: CreateUserForm) => {
    try {
      await userService.create(data);
      toast.success('User created successfully');
      reset();
    } catch (error) {
      toast.error('Failed to create user');
    }
  };

  return (
    <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
      <div>
        <label className="block text-sm font-medium mb-1">First Name</label>
        <input
          {...register('firstName')}
          className="w-full px-3 py-2 border rounded-md"
        />
        {errors.firstName && (
          <p className="text-red-500 text-sm mt-1">{errors.firstName.message}</p>
        )}
      </div>
      {/* Other form fields */}
      <button
        type="submit"
        disabled={isSubmitting}
        className="bg-blue-600 text-white px-4 py-2 rounded-md hover:bg-blue-700"
      >
        {isSubmitting ? 'Creating...' : 'Create User'}
      </button>
    </form>
  );
};
```

### 📊 Data Visualization with Recharts

#### Attendance Statistics Chart
```typescript
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer } from 'recharts';

const AttendanceChart: React.FC<{ data: AttendanceStats[] }> = ({ data }) => {
  return (
    <div className="w-full h-80">
      <ResponsiveContainer width="100%" height="100%">
        <BarChart data={data}>
          <CartesianGrid strokeDasharray="3 3" />
          <XAxis dataKey="date" />
          <YAxis />
          <Tooltip />
          <Bar dataKey="present" fill="#10B981" name="Present" />
          <Bar dataKey="absent" fill="#EF4444" name="Absent" />
          <Bar dataKey="late" fill="#F59E0B" name="Late" />
        </BarChart>
      </ResponsiveContainer>
    </div>
  );
};
```

### 🎨 Modern Component Examples

#### Data Table with Sorting and Filtering
```typescript
import { useState, useMemo } from 'react';
import { ChevronUp, ChevronDown, Search } from 'lucide-react';

interface DataTableProps<T> {
  data: T[];
  columns: Column<T>[];
  searchable?: boolean;
  sortable?: boolean;
}

const DataTable = <T extends Record<string, any>>({
  data,
  columns,
  searchable = true,
  sortable = true,
}: DataTableProps<T>) => {
  const [searchTerm, setSearchTerm] = useState('');
  const [sortConfig, setSortConfig] = useState<SortConfig | null>(null);

  const filteredData = useMemo(() => {
    return data.filter(item =>
      Object.values(item).some(value =>
        String(value).toLowerCase().includes(searchTerm.toLowerCase())
      )
    );
  }, [data, searchTerm]);

  const sortedData = useMemo(() => {
    if (!sortConfig) return filteredData;

    return [...filteredData].sort((a, b) => {
      const aValue = a[sortConfig.key];
      const bValue = b[sortConfig.key];

      if (aValue < bValue) return sortConfig.direction === 'asc' ? -1 : 1;
      if (aValue > bValue) return sortConfig.direction === 'asc' ? 1 : -1;
      return 0;
    });
  }, [filteredData, sortConfig]);

  const handleSort = (key: keyof T) => {
    if (!sortable) return;

    setSortConfig(current => {
      if (current?.key === key) {
        return {
          key,
          direction: current.direction === 'asc' ? 'desc' : 'asc',
        };
      }
      return { key, direction: 'asc' };
    });
  };

  return (
    <div className="space-y-4">
      {searchable && (
        <div className="relative">
          <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400 h-4 w-4" />
          <input
            type="text"
            placeholder="Search..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            className="pl-10 pr-4 py-2 border rounded-md w-full"
          />
        </div>
      )}

      <div className="overflow-x-auto">
        <table className="min-w-full divide-y divide-gray-200">
          <thead className="bg-gray-50">
            <tr>
              {columns.map(column => (
                <th
                  key={String(column.key)}
                  className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider cursor-pointer hover:bg-gray-100"
                  onClick={() => handleSort(column.key)}
                >
                  <div className="flex items-center space-x-1">
                    <span>{column.header}</span>
                    {sortable && sortConfig?.key === column.key && (
                      sortConfig.direction === 'asc' ?
                        <ChevronUp className="h-4 w-4" /> :
                        <ChevronDown className="h-4 w-4" />
                    )}
                  </div>
                </th>
              ))}
            </tr>
          </thead>
          <tbody className="bg-white divide-y divide-gray-200">
            {sortedData.map((item, index) => (
              <tr key={index} className="hover:bg-gray-50">
                {columns.map(column => (
                  <td key={String(column.key)} className="px-6 py-4 whitespace-nowrap">
                    {column.render ? column.render(item) : item[column.key]}
                  </td>
                ))}
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
```

#### Calendar Component for Schedules
```typescript
import { useState } from 'react';
import { format, startOfMonth, endOfMonth, eachDayOfInterval, isSameMonth, isSameDay } from 'date-fns';

interface ScheduleCalendarProps {
  schedules: Schedule[];
  onDateClick: (date: Date) => void;
  selectedDate?: Date;
}

const ScheduleCalendar: React.FC<ScheduleCalendarProps> = ({
  schedules,
  onDateClick,
  selectedDate,
}) => {
  const [currentMonth, setCurrentMonth] = useState(new Date());

  const monthStart = startOfMonth(currentMonth);
  const monthEnd = endOfMonth(currentMonth);
  const calendarDays = eachDayOfInterval({ start: monthStart, end: monthEnd });

  const getSchedulesForDate = (date: Date) => {
    return schedules.filter(schedule =>
      schedule.dayOfWeek === format(date, 'EEEE').toUpperCase()
    );
  };

  return (
    <div className="bg-white rounded-lg shadow p-6">
      <div className="flex items-center justify-between mb-6">
        <button
          onClick={() => setCurrentMonth(prev => new Date(prev.getFullYear(), prev.getMonth() - 1))}
          className="p-2 hover:bg-gray-100 rounded-md"
        >
          ‹
        </button>
        <h2 className="text-xl font-semibold">
          {format(currentMonth, 'MMMM yyyy')}
        </h2>
        <button
          onClick={() => setCurrentMonth(prev => new Date(prev.getFullYear(), prev.getMonth() + 1))}
          className="p-2 hover:bg-gray-100 rounded-md"
        >
          ›
        </button>
      </div>

      <div className="grid grid-cols-7 gap-1">
        {['Sun', 'Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'].map(day => (
          <div key={day} className="p-2 text-center text-sm font-medium text-gray-500">
            {day}
          </div>
        ))}

        {calendarDays.map((date, index) => {
          const daySchedules = getSchedulesForDate(date);
          const isSelected = selectedDate && isSameDay(date, selectedDate);
          const isCurrentMonth = isSameMonth(date, currentMonth);

          return (
            <div
              key={index}
              onClick={() => onDateClick(date)}
              className={`
                min-h-[80px] p-2 border cursor-pointer hover:bg-gray-50
                ${isSelected ? 'bg-blue-100 border-blue-300' : 'border-gray-200'}
                ${!isCurrentMonth ? 'text-gray-400' : 'text-gray-900'}
              `}
            >
              <div className="text-sm font-medium mb-1">
                {format(date, 'd')}
              </div>
              <div className="space-y-1">
                {daySchedules.slice(0, 2).map((schedule, idx) => (
                  <div
                    key={idx}
                    className="text-xs p-1 rounded bg-blue-100 text-blue-800 truncate"
                    title={`${schedule.groupName} - ${schedule.startTime}-${schedule.endTime}`}
                  >
                    {schedule.groupName}
                  </div>
                ))}
                {daySchedules.length > 2 && (
                  <div className="text-xs text-gray-500">
                    +{daySchedules.length - 2} more
                  </div>
                )}
              </div>
            </div>
          );
        })}
      </div>
    </div>
  );
};
```

### 🚀 Production Build & Deployment

#### Vite Configuration
```typescript
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';
import path from 'path';

export default defineConfig({
  plugins: [react()],
  resolve: {
    alias: {
      '@': path.resolve(__dirname, './src'),
    },
  },
  build: {
    outDir: 'dist',
    sourcemap: true,
    rollupOptions: {
      output: {
        manualChunks: {
          vendor: ['react', 'react-dom'],
          router: ['react-router-dom'],
          ui: ['@headlessui/react', 'lucide-react'],
          utils: ['axios', 'dayjs', 'clsx'],
        },
      },
    },
  },
  server: {
    port: 3000,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
});
```

#### Environment Variables
```bash
# .env.local
VITE_API_URL=http://localhost:8080/api/v1
VITE_APP_NAME=LMS Pro Service
VITE_APP_VERSION=1.0.0

# .env.production
VITE_API_URL=https://api.yourdomain.com/api/v1
VITE_APP_NAME=LMS Pro Service
VITE_APP_VERSION=1.0.0
```

#### Build Commands
```bash
# Development
npm run dev

# Production build
npm run build

# Preview production build
npm run preview

# Type checking
npm run type-check

# Linting
npm run lint

# Testing
npm run test
```

### 📦 Package.json Configuration
```json
{
  "name": "lms-pro-frontend",
  "version": "1.0.0",
  "type": "module",
  "scripts": {
    "dev": "vite",
    "build": "tsc && vite build",
    "preview": "vite preview",
    "lint": "eslint . --ext ts,tsx --report-unused-disable-directives --max-warnings 0",
    "type-check": "tsc --noEmit",
    "test": "vitest",
    "test:ui": "vitest --ui"
  },
  "dependencies": {
    "@headlessui/react": "^1.7.17",
    "@hookform/resolvers": "^3.3.2",
    "@reduxjs/toolkit": "^2.0.1",
    "@tanstack/react-query": "^5.14.0",
    "axios": "^1.6.2",
    "clsx": "^2.0.0",
    "dayjs": "^1.11.10",
    "lucide-react": "^0.294.0",
    "react": "^18.2.0",
    "react-calendar": "^4.6.1",
    "react-dom": "^18.2.0",
    "react-hook-form": "^7.48.2",
    "react-hot-toast": "^2.4.1",
    "react-redux": "^9.0.4",
    "react-router-dom": "^6.20.1",
    "recharts": "^2.8.0",
    "tailwind-merge": "^2.1.0",
    "zod": "^3.22.4"
  },
  "devDependencies": {
    "@types/node": "^20.10.4",
    "@types/react": "^18.2.43",
    "@types/react-dom": "^18.2.17",
    "@typescript-eslint/eslint-plugin": "^6.14.0",
    "@typescript-eslint/parser": "^6.14.0",
    "@vitejs/plugin-react": "^4.2.1",
    "autoprefixer": "^10.4.16",
    "eslint": "^8.55.0",
    "eslint-plugin-react-hooks": "^4.6.0",
    "eslint-plugin-react-refresh": "^0.4.5",
    "jsdom": "^23.0.1",
    "postcss": "^8.4.32",
    "tailwindcss": "^3.3.6",
    "typescript": "^5.3.3",
    "vite": "^5.0.8",
    "vitest": "^1.0.4"
  }
}
```

### 🎯 Complete Feature Implementation Checklist

#### ✅ Authentication & Security
- [x] JWT token management
- [x] Role-based route protection
- [x] Login/logout functionality
- [x] Automatic token refresh
- [x] Secure API communication

#### ✅ Dashboard & Analytics
- [x] Role-specific dashboards
- [x] Statistics cards and charts
- [x] Recent activity feeds
- [x] Quick action buttons
- [x] Real-time data updates

#### ✅ Schedule Management
- [x] Calendar view with color coding
- [x] List view with filtering
- [x] Create/edit/delete schedules
- [x] Time conflict detection
- [x] Teacher and room assignment
- [x] Group-based filtering

#### ✅ Attendance Management
- [x] Bulk attendance marking
- [x] Individual attendance records
- [x] Status management (PRESENT/ABSENT/LATE/EXCUSED)
- [x] Date range filtering
- [x] Attendance reports and charts
- [x] Student attendance history

#### ✅ User Management (Role-Based)
- [x] Admin: Create teachers/admins, manage all users
- [x] Teacher: View/manage their students and groups
- [x] Student: View personal profile and data
- [x] Role-based UI components
- [x] Permission-based feature access

#### ✅ Course & Group Management
- [x] Course CRUD operations
- [x] Group CRUD with course assignment
- [x] Student membership management
- [x] Course-group relationship visualization

#### ✅ Room Management
- [x] Room CRUD operations
- [x] Capacity tracking
- [x] Availability checking
- [x] Schedule conflict detection

#### ✅ Modern UI/UX
- [x] Responsive design (mobile-first)
- [x] Dark/light theme support
- [x] Accessibility (WCAG 2.1 AA)
- [x] Modern design system
- [x] Consistent component library
- [x] Smooth animations and transitions

#### ✅ Performance & Optimization
- [x] Code splitting and lazy loading
- [x] Optimized bundle sizes
- [x] Efficient state management
- [x] Debounced search and filtering
- [x] Virtual scrolling for large lists
- [x] Caching strategies

#### ✅ Development Experience
- [x] TypeScript for type safety
- [x] ESLint for code quality
- [x] Prettier for code formatting
- [x] Hot reload development
- [x] Comprehensive testing setup
- [x] Storybook for component development

#### ✅ Production Readiness
- [x] Optimized production builds
- [x] Environment configuration
- [x] Error boundaries and monitoring
- [x] SEO optimization
- [x] Performance monitoring
- [x] Deployment configurations

### 🎨 Design System Implementation

#### Color Palette
```css
:root {
  --primary: 37 99 235;    /* Blue */
  --secondary: 124 58 237; /* Purple */
  --success: 16 185 129;   /* Green */
  --warning: 245 158 11;   /* Orange */
  --error: 239 68 68;      /* Red */
  --gray-50: 248 250 252;
  --gray-100: 241 245 249;
  --gray-200: 226 232 240;
  --gray-300: 203 213 225;
  --gray-400: 148 163 184;
  --gray-500: 100 116 139;
  --gray-600: 71 85 105;
  --gray-700: 51 65 85;
  --gray-800: 30 41 59;
  --gray-900: 15 23 42;
}
```

#### Typography Scale
```css
.text-xs { font-size: 0.75rem; line-height: 1rem; }
.text-sm { font-size: 0.875rem; line-height: 1.25rem; }
.text-base { font-size: 1rem; line-height: 1.5rem; }
.text-lg { font-size: 1.125rem; line-height: 1.75rem; }
.text-xl { font-size: 1.25rem; line-height: 1.75rem; }
.text-2xl { font-size: 1.5rem; line-height: 2rem; }
.text-3xl { font-size: 1.875rem; line-height: 2.25rem; }
.text-4xl { font-size: 2.25rem; line-height: 2.5rem; }
.text-5xl { font-size: 3rem; line-height: 1; }
```

#### Component Variants
```typescript
// Button variants
const buttonVariants = cva(
  "inline-flex items-center justify-center rounded-md text-sm font-medium transition-colors focus-visible:outline-none focus-visible:ring-2 focus-visible:ring-ring focus-visible:ring-offset-2 disabled:opacity-50 disabled:pointer-events-none ring-offset-background",
  {
    variants: {
      variant: {
        default: "bg-primary text-primary-foreground hover:bg-primary/90",
        destructive: "bg-destructive text-destructive-foreground hover:bg-destructive/90",
        outline: "border border-input hover:bg-accent hover:text-accent-foreground",
        secondary: "bg-secondary text-secondary-foreground hover:bg-secondary/80",
        ghost: "hover:bg-accent hover:text-accent-foreground",
        link: "underline-offset-4 hover:underline text-primary",
      },
      size: {
        default: "h-10 py-2 px-4",
        sm: "h-9 px-3 rounded-md",
        lg: "h-11 px-8 rounded-md",
        icon: "h-10 w-10",
      },
    },
    defaultVariants: {
      variant: "default",
      size: "default",
    },
  }
);
```

### 🚀 Deployment Ready Configuration

#### Vercel Deployment (Recommended)
```json
// vercel.json
{
  "buildCommand": "npm run build",
  "outputDirectory": "dist",
  "installCommand": "npm install",
  "framework": "vite",
  "rewrites": [
    { "source": "/api/(.*)", "destination": "http://localhost:8080/api/$1" }
  ]
}
```

#### Netlify Deployment
```toml
# netlify.toml
[build]
  command = "npm run build"
  publish = "dist"

[build.environment]
  NODE_VERSION = "18"

[[redirects]]
  from = "/api/*"
  to = "http://localhost:8080/api/:splat"
  status = 200
```

#### Docker Deployment
```dockerfile
# Dockerfile
FROM node:18-alpine as build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build

FROM nginx:alpine
COPY --from=build /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/nginx.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
```

### 📊 Testing Setup

#### Vitest Configuration
```typescript
/// <reference types="vitest" />
import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
  plugins: [react()],
  test: {
    globals: true,
    environment: 'jsdom',
    setupFiles: ['./src/test/setup.ts'],
    css: true,
  },
});
```

#### Test Setup
```typescript
// src/test/setup.ts
import { expect, afterEach } from 'vitest';
import { cleanup } from '@testing-library/react';
import * as matchers from '@testing-library/jest-dom/matchers';

expect.extend(matchers);

afterEach(() => {
  cleanup();
});
```

#### Example Component Test
```typescript
import { render, screen, fireEvent } from '@testing-library/react';
import { describe, it, expect, vi } from 'vitest';
import { Provider } from 'react-redux';
import { store } from '../store/store';
import LoginForm from './LoginForm';

const renderWithProviders = (component: React.ReactElement) => {
  return render(
    <Provider store={store}>
      {component}
    </Provider>
  );
};

describe('LoginForm', () => {
  it('renders login form', () => {
    renderWithProviders(<LoginForm />);
    
    expect(screen.getByLabelText(/username/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/password/i)).toBeInTheDocument();
    expect(screen.getByRole('button', { name: /login/i })).toBeInTheDocument();
  });

  it('shows validation errors for empty fields', async () => {
    renderWithProviders(<LoginForm />);
    
    const submitButton = screen.getByRole('button', { name: /login/i });
    fireEvent.click(submitButton);
    
    expect(await screen.findByText(/username is required/i)).toBeInTheDocument();
    expect(await screen.findByText(/password is required/i)).toBeInTheDocument();
  });
});
```

### 🎯 Final Implementation Notes

#### Security Best Practices
- All API calls include authentication headers
- Role-based access control implemented
- Input validation on both client and server
- XSS protection with proper sanitization
- CSRF protection for state-changing operations

#### Performance Optimizations
- Lazy loading for route components
- Code splitting for vendor libraries
- Image optimization and lazy loading
- Memoization for expensive computations
- Efficient re-rendering with React.memo

#### Accessibility Features
- Semantic HTML structure
- ARIA labels and roles
- Keyboard navigation support
- Screen reader compatibility
- High contrast color schemes
- Focus management

#### Error Handling
- Global error boundary
- User-friendly error messages
- Retry mechanisms for failed requests
- Offline support with service workers
- Graceful degradation

#### Internationalization Ready
- Message extraction for i18n
- Date/time localization
- Number formatting
- Currency support
- RTL language support

This comprehensive prompt will generate a production-ready, modern LMS frontend that integrates seamlessly with your Spring Boot backend, implements role-based access control, and provides an excellent user experience across all device types.

The generated application will be fully typed, tested, optimized, and ready for deployment to any modern hosting platform.
```

---

## **HOW TO USE THIS PROMPT**

1. **Copy the entire content** above (from the prompt title to the end)
2. **Paste into Claude, ChatGPT, or Cursor IDE**
3. **Wait for AI to generate** (may take 5-10 minutes for complete app)
4. **Get a production-ready React application** with all features

---

## **WHAT YOU'LL RECEIVE**

A complete LMS frontend with:
- ✅ **Modern React 18+** with TypeScript
- ✅ **Redux Toolkit** state management
- ✅ **Role-based access control** (Admin/Teacher/Student)
- ✅ **Complete UI components** with shadcn/ui
- ✅ **Responsive design** (mobile-first)
- ✅ **Dark/light theme** support
- ✅ **Form validation** with Zod
- ✅ **API integration** with your backend
- ✅ **Authentication** system
- ✅ **Dashboard** with analytics
- ✅ **Schedule management** with calendar
- ✅ **Attendance tracking** with charts
- ✅ **User management** with role permissions
- ✅ **Production build** configuration
- ✅ **Testing setup** with Vitest
- ✅ **Deployment ready** for Vercel/Netlify

---

## **READY TO GENERATE?**

**Copy everything above and paste it into your AI tool now!** 🚀

This will create a **complete, modern, production-ready LMS frontend** that integrates perfectly with your backend! 

---

**Backend API Ready:** ✅ Yes  
**Frontend Prompt Ready:** ✅ Yes  
**Integration Complete:** ✅ Yes  
**Deployment Ready:** ✅ Yes  

**Let's build your LMS!** 🎓✨
