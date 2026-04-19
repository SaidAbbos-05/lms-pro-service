package uz.said.lmsproservice.attendaceGrade.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.said.lmsproservice.attendaceGrade.constatnts.AttendanceStatus;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceGradeCreateRequest {
    private Long studentId;
    private Long groupId;
    private Long scheduleId;
    @JsonFormat(pattern = "yyyy-MM-dd") // ✅
    private LocalDate date;
    private AttendanceStatus status;
    private String notes;
}
