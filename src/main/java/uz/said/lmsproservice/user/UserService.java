package uz.said.lmsproservice.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.said.lmsproservice.exception.CustomException;
import uz.said.lmsproservice.user.dto.UserDto;
import uz.said.lmsproservice.user.constants.Role;
import uz.said.lmsproservice.userGroup.UserGroupService;

import java.util.List;
import java.util.Optional;

import static uz.said.lmsproservice.common.constants.MessageKey.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserGroupService userGroupService;

    public User createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> all = userRepository.findAllActives();
        List<UserDto> res = all.stream().map(UserDto::new).toList();
        return ResponseEntity.ok(res);
    }

    public ResponseEntity<List<UserDto>> getAllStudents() {
        List<User> students = userRepository.findAllStudents();
        List<UserDto> res = students.stream().map(UserDto::new).toList();
        return ResponseEntity.ok(res);
    }

    public ResponseEntity<List<UserDto>> getAllTeachers() {
        List<User> teachers = userRepository.findAllTeachers();
        List<UserDto> res = teachers.stream().map(UserDto::new).toList();
        return ResponseEntity.ok(res);
    }

    public ResponseEntity<List<UserDto>> getUsersByRole(Role role) {
        List<User> users = userRepository.findByRole(role);
        List<UserDto> res = users.stream().map(UserDto::new).toList();
        return ResponseEntity.ok(res);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<UserDto> getUserById(Long id) {
        return ResponseEntity.ok(new UserDto(findByIdOrThrow(id)));
    }

    private User findByIdOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new CustomException(USER_NOT_FOUND));
    }

    public ResponseEntity<UserDto> updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setMiddleName(userDetails.getMiddleName());
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        user.setPhone(userDetails.getPhone());
        user.setActive(userDetails.isActive());
        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDetails.getPassword()));
        }
        user = userRepository.save(user);
        return ResponseEntity.ok(new UserDto(user));
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.removeById(id);
    }

    public User findByUserIdOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new CustomException(USER_NOT_FOUND));
    }

    public User findByUsernameOrThrow(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new CustomException(USER_NOT_FOUND));
    }

    public ResponseEntity<List<UserDto>> getAllStudentsByGroupId(Long groupId) {
        List<User> users = userGroupService.getAllUsersByGroupId(groupId);
        List<UserDto> res = users.stream().map(UserDto::new).toList();
        return ResponseEntity.ok(res);
    }

    public UserDto createTeacher(UserDto teacherRequest) {
        User user = createUser(new User(teacherRequest, Role.TEACHER));
        return new UserDto(user);
    }

    public UserDto createAdmin(UserDto adminRequest) {
        User user = createUser(new User(adminRequest, Role.ADMIN));
        return new UserDto(user);
    }
}
