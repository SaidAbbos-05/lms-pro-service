package uz.said.lmsproservice.attendaceGrade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.said.lmsproservice.attendaceGrade.constatnts.AttendanceStatus;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceGradeUpdateRequest {
    private Long studentId;
    private Long groupId;
    private Long scheduleId;
    private LocalDate date;
    private AttendanceStatus status;
    private String notes;
}
