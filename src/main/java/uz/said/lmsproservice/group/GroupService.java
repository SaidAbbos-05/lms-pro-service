package uz.said.lmsproservice.group;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.said.lmsproservice.group.dto.GroupCreateRequest;
import uz.said.lmsproservice.group.dto.GroupDto;
import uz.said.lmsproservice.group.dto.GroupUpdateRequest;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.UserService;
import uz.said.lmsproservice.user.constants.Role;
import uz.said.lmsproservice.userGroup.UserGroupService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserGroupService userGroupService;
    private final UserService userService;

    public List<GroupDto> getAllGroups() {
        return StreamSupport.stream(groupRepository.findAll().spliterator(), false)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<GroupDto> getGroupById(Long id) {
        return groupRepository.findById(id).map(this::toDto);
    }

    public GroupDto createGroup(GroupCreateRequest request) {
        Group group = Group.builder()
                .name(request.getName())
                .description(request.getDescription())
                .active(true)
                .courseId(request.getCourseId())
                .teacherId(request.getTeacherId())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        Group saved = groupRepository.save(group);
        List<Long> studentIds = request.getStudents();
        userGroupService.save(group, studentIds);
        return toDto(saved);
    }

    @Transactional
    public GroupDto updateGroup(Long id, GroupUpdateRequest request) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        if (request.getName() != null) {
            group.setName(request.getName());
        }
        if (request.getDescription() != null) {
            group.setDescription(request.getDescription());
        }
        if (request.getActive() != null) {
            group.setActive(request.getActive());
        }
        if (request.getCourseId() != null) {
            group.setCourseId(request.getCourseId());
        }
        if (request.getTeacherId() != null) {
            group.setTeacherId(request.getTeacherId());
        }
        group.setUpdatedAt(LocalDateTime.now());
        Group updated = groupRepository.save(group);
        userGroupService.update(updated, request.getStudents());
        return toDto(updated);
    }

    public void deleteGroup(Long id) {
        groupRepository.removeById(id);
    }

    private GroupDto toDto(Group group) {
        return GroupDto.builder()
                .id(group.getId())
                .name(group.getName())
                .description(group.getDescription())
                .active(group.isActive())
                .teacherId(group.getTeacherId())
                .teacherName(group.getTeacher() != null ? group.getTeacher().getFullname() : null)
                .courseName(group.getCourse() != null ? group.getCourse().getName() : null)
                .courseId(group.getCourseId())
                .createdAt(group.getCreatedAt())
                .updatedAt(group.getUpdatedAt())
                .build();
    }

    public ResponseEntity<List<GroupDto>> getAllByUSerId(Long id) {
        User user = userService.findByUserIdOrThrow(id);
        List<Group> groups;
        if (user.getRole().equals(Role.TEACHER)){
            groups= groupRepository.getAllByTeacherId(id);
        }else {
            groups= groupRepository.getAllByUserId(id);
        }

        List<GroupDto> list = groups.stream().map(this::toDto).toList();
        return ResponseEntity.ok(list);
    }

    public ResponseEntity<List<GroupDto>> getAllByTeacherId(Long id) {
        List<Group> groups = groupRepository.getAllByTeacherId(id);
        List<GroupDto> list = groups.stream().map(this::toDto).toList();
        return ResponseEntity.ok(list);
    }
}
