package uz.said.lmsproservice.attendaceGrade;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeCreateRequest;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeDto;
import uz.said.lmsproservice.attendaceGrade.dto.AttendanceGradeUpdateRequest;
import uz.said.lmsproservice.common.constants.AppConstants;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppConstants.API_VERSION+"/attendance-grades")
public class AttendanceGradeController {
    private final AttendanceGradeService attendanceGradeService;

    @GetMapping
    public ResponseEntity<List<AttendanceGradeDto>> getAllAttendanceGrades() {
        return ResponseEntity.ok(attendanceGradeService.getAllAttendanceGrades());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceGradeDto> getAttendanceGradeById(@PathVariable Long id) {
        return attendanceGradeService.getAttendanceGradeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<List<AttendanceGradeDto>> createAttendanceGrade(@RequestBody List<AttendanceGradeCreateRequest> request) {
        return ResponseEntity.ok(attendanceGradeService.createAttendanceGrade(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceGradeDto> updateAttendanceGrade(@PathVariable Long id, @RequestBody AttendanceGradeUpdateRequest request) {
        return ResponseEntity.ok(attendanceGradeService.updateAttendanceGrade(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendanceGrade(@PathVariable Long id) {
        attendanceGradeService.deleteAttendanceGrade(id);
        return ResponseEntity.noContent().build();
    }
}
