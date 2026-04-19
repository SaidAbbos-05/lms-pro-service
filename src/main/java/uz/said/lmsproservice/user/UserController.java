package uz.said.lmsproservice.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.said.lmsproservice.common.constants.AppConstants;
import uz.said.lmsproservice.user.dto.UserDto;
import uz.said.lmsproservice.user.constants.Role;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppConstants.API_VERSION + "/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/students")
    public ResponseEntity<List<UserDto>> getAllStudents() {
        return userService.getAllStudents();
    }

    @GetMapping("/students/by-group/{groupId}")
    public ResponseEntity<List<UserDto>> getAllStudentsByGroupId(@PathVariable Long groupId) {
        return userService.getAllStudentsByGroupId(groupId);
    }

    @GetMapping("/teachers")
    public ResponseEntity<List<UserDto>> getAllTeachers() {
        return userService.getAllTeachers();
    }

    @GetMapping("/by-role/{role}")
    public ResponseEntity<List<UserDto>> getUsersByRole(@PathVariable Role role) {
        return userService.getUsersByRole(role);
    }

    @PostMapping("/teachers")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDto> createTeacher(@RequestBody UserDto teacherRequest) {
        // Set role to TEACHER
        teacherRequest.setRole(Role.TEACHER);
        UserDto createdTeacher = userService.createTeacher(teacherRequest);
        return ResponseEntity.ok(createdTeacher);
    }

    @PostMapping("/admins")
//    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserDto> createAdmin(@RequestBody UserDto adminRequest) {
        // Set role to ADMIN
        adminRequest.setRole(Role.ADMIN);
        UserDto createdAdmin = userService.createAdmin(adminRequest);
        return ResponseEntity.ok(createdAdmin);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }
}
