package uz.said.lmsproservice.attendaceGrade;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import uz.said.lmsproservice.attendaceGrade.constatnts.AttendanceStatus;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeCreateRequest;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeDto;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeUpdateRequest;
import uz.said.lmsproservice.group.Group;
import uz.said.lmsproservice.group.GroupRepository;
import uz.said.lmsproservice.schedule.Schedule;
import uz.said.lmsproservice.schedule.ScheduleRepository;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Slf4j
@Service
@RequiredArgsConstructor
public class AttendanceGradeService {
    private final AttendanceGradeRepository attendanceGradeRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final ScheduleRepository scheduleRepository;

    public List<AttendanceGradeDto> getAllAttendanceGrades() {
        return StreamSupport.stream(attendanceGradeRepository.findAll().spliterator(), false)
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public Optional<AttendanceGradeDto> getAttendanceGradeById(Long id) {
        return attendanceGradeRepository.findById(id).map(this::toDto);
    }

    public List<AttendanceGradeDto> createAttendanceGrade(List<AttendanceGradeCreateRequest> request) {
        List<AttendanceGradeDto> res = new ArrayList<>();
        for (AttendanceGradeCreateRequest req : request) {
            User student = userRepository.findById(req.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found with id: " + req.getStudentId()));

            Group group = groupRepository.findById(req.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found with id: " + req.getGroupId()));

            Schedule schedule = null;
            if (req.getScheduleId() != null) {
                schedule = scheduleRepository.findById(req.getScheduleId())
                        .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + req.getScheduleId()));
            }

            AttendanceGrade attendanceGrade = AttendanceGrade.builder()
                    .student(student)
                    .studentId(req.getStudentId())
                    .group(group)
                    .groupId(req.getGroupId())
                    .schedule(schedule)
                    .scheduleId(req.getScheduleId())
                    .date(req.getDate())
                    .status(req.getStatus() != null ? req.getStatus() : AttendanceStatus.PRESENT)
                    .notes(req.getNotes())
                    .build();
            AttendanceGrade saved = attendanceGradeRepository.save(attendanceGrade);
            res.add(toDto(saved));
        }
        return res;
    }

    public AttendanceGradeDto updateAttendanceGrade(Long id, AttendanceGradeUpdateRequest request) {
        AttendanceGrade attendanceGrade = attendanceGradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AttendanceGrade not found"));

        if (request.getStudentId() != null) {
            User student = userRepository.findById(request.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found with id: " + request.getStudentId()));
            attendanceGrade.setStudent(student);
            attendanceGrade.setStudentId(request.getStudentId());
        }

        if (request.getGroupId() != null) {
            Group group = groupRepository.findById(request.getGroupId())
                    .orElseThrow(() -> new RuntimeException("Group not found with id: " + request.getGroupId()));
            attendanceGrade.setGroup(group);
            attendanceGrade.setGroupId(request.getGroupId());
        }

        if (request.getScheduleId() != null) {
            Schedule schedule = scheduleRepository.findById(request.getScheduleId())
                    .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + request.getScheduleId()));
            attendanceGrade.setSchedule(schedule);
            attendanceGrade.setScheduleId(request.getScheduleId());
        }

        if (request.getDate() != null) {
            attendanceGrade.setDate(request.getDate());
        }

        if (request.getStatus() != null) {
            attendanceGrade.setStatus(request.getStatus());
        }

        if (request.getNotes() != null) {
            attendanceGrade.setNotes(request.getNotes());
        }

        AttendanceGrade updated = attendanceGradeRepository.save(attendanceGrade);
        log.info("AttendanceGrade updated with id: {}", updated.getId());
        return toDto(updated);
    }

    public void deleteAttendanceGrade(Long id) {
        attendanceGradeRepository.deleteById(id);
        log.info("AttendanceGrade deleted with id: {}", id);
    }

    private AttendanceGradeDto toDto(AttendanceGrade attendanceGrade) {
        return AttendanceGradeDto.builder()
                .id(attendanceGrade.getId())
                .studentId(attendanceGrade.getStudentId())
                .studentName(attendanceGrade.getStudent() != null ?
                        (attendanceGrade.getStudent().getFirstName() + " " + attendanceGrade.getStudent().getLastName()) : null)
                .groupId(attendanceGrade.getGroupId())
                .groupName(attendanceGrade.getGroup() != null ? attendanceGrade.getGroup().getName() : null)
                .scheduleId(attendanceGrade.getScheduleId())
                .date(attendanceGrade.getDate())
                .status(attendanceGrade.getStatus())
                .notes(attendanceGrade.getNotes())
                .createdAt(attendanceGrade.getCreatedAt())
                .updatedAt(attendanceGrade.getUpdatedAt())
                .build();
    }
}
