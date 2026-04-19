package uz.said.lmsproservice.schedule;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.said.lmsproservice.group.Group;
import uz.said.lmsproservice.group.GroupRepository;
import uz.said.lmsproservice.room.Room;
import uz.said.lmsproservice.room.RoomRepository;
import uz.said.lmsproservice.schedule.dto.ScheduleCreateRequest;
import uz.said.lmsproservice.schedule.dto.ScheduleDto;
import uz.said.lmsproservice.schedule.dto.ScheduleUpdateRequest;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.UserRepository;
import uz.said.lmsproservice.user.UserService;
import uz.said.lmsproservice.user.constants.Role;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Slf4j
@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final UserService userService;

    public List<ScheduleDto> getAllSchedules() {
        return StreamSupport.stream(scheduleRepository.findAll().spliterator(), false)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<ScheduleDto> getScheduleById(Long id) {
        return scheduleRepository.findById(id).map(this::toDto);
    }

    public List<ScheduleDto> getSchedulesByGroupId(Long groupId) {
        return scheduleRepository.findByGroupId(groupId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }


    public List<ScheduleDto> getSchedulesByRoomId(Long roomId) {
        return scheduleRepository.findByRoomId(roomId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<ScheduleDto> getSchedulesByDayOfWeek(DayOfWeek dayOfWeek) {
        return scheduleRepository.findByDayOfWeek(dayOfWeek).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public ScheduleDto createSchedule(ScheduleCreateRequest request) {
        Group group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found with id: " + request.getGroupId()));

        User teacher = userRepository.findById(request.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + request.getTeacherId()));

        Room room = null;
        if (request.getRoomId() != null) {
            room = roomRepository.findById(request.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Room not found with id: " + request.getRoomId()));
        }

        Schedule schedule = Schedule.builder()
                .group(group)
                .teacher(teacher)
                .dayOfWeek(request.getDayOfWeek())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .room(room)
                .roomId(request.getRoomId())
                .active(true)
                .build();

        Schedule saved = scheduleRepository.save(schedule);
        log.info("Schedule created with id: {}", saved.getId());
        return toDto(saved);
    }

    public ScheduleDto updateSchedule(Long id, ScheduleUpdateRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + id));

        if (request.getGroupId() != null) {
            Group group = groupRepository.findById(request.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found with id: " + request.getGroupId()));
            schedule.setGroup(group);
        }

        if (request.getTeacherId() != null) {
            User teacher = userRepository.findById(request.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + request.getTeacherId()));
            schedule.setTeacher(teacher);
        }

        if (request.getDayOfWeek() != null) {
            schedule.setDayOfWeek(request.getDayOfWeek());
        }

        if (request.getStartTime() != null) {
            schedule.setStartTime(request.getStartTime());
        }

        if (request.getEndTime() != null) {
            schedule.setEndTime(request.getEndTime());
        }

        if (request.getRoomId() != null) {
            Room room = roomRepository.findById(request.getRoomId())
                    .orElseThrow(() -> new RuntimeException("Room not found with id: " + request.getRoomId()));
            schedule.setRoom(room);
            schedule.setRoomId(request.getRoomId());
        }

        if (request.getActive() != null) {
            schedule.setActive(request.getActive());
        }

        Schedule updated = scheduleRepository.save(schedule);
        log.info("Schedule updated with id: {}", updated.getId());
        return toDto(updated);
    }

    public void deleteSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + id));
        scheduleRepository.deleteById(id);
        log.info("Schedule deleted with id: {}", id);
    }

    private ScheduleDto toDto(Schedule schedule) {
        return ScheduleDto.builder()
                .id(schedule.getId())
                .groupId(schedule.getGroup() != null ? schedule.getGroup().getId() : null)
                .groupName(schedule.getGroup() != null ? schedule.getGroup().getName() : null)
                .teacherId(schedule.getTeacher() != null ? schedule.getTeacher().getId() : null)
                .teacherName(schedule.getTeacher() != null ?
                        (schedule.getTeacher().getFirstName() + " " + schedule.getTeacher().getLastName()) : null)
                .dayOfWeek(schedule.getDayOfWeek())
                .startTime(schedule.getStartTime())
                .endTime(schedule.getEndTime())
                .roomId(schedule.getRoomId())
                .roomName(schedule.getRoom() != null ? schedule.getRoom().getName() : null)
                .active(schedule.getActive())
                .createdAt(schedule.getCreatedAt())
                .updatedAt(schedule.getUpdatedAt())
                .build();
    }

    public List<ScheduleDto> getSchedulesByUserId(Long userId) {
        User user = userService.findByUserIdOrThrow(userId);
        Role role = user.getRole();
        List<Schedule> schedules;
        if (role.equals(Role.TEACHER)) {
            schedules = scheduleRepository.findByTeacherId(userId);
        } else if (role.equals(Role.ADMIN)) {
            schedules = scheduleRepository.findAllActives();
        }else {
            schedules = scheduleRepository.findByStudentId(userId);
        }
        return schedules.stream().map(this::toDto).toList();
    }
}

