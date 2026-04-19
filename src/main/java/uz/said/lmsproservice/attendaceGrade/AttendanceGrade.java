package uz.said.lmsproservice.attendaceGrade;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import uz.said.lmsproservice.attendaceGrade.constatnts.AttendanceStatus;
import uz.said.lmsproservice.common.auditable.Auditable;
import uz.said.lmsproservice.group.Group;
import uz.said.lmsproservice.schedule.Schedule;
import uz.said.lmsproservice.user.User;

import java.io.Serial;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "attendance_grades")
public class AttendanceGrade extends Auditable {

    @Serial
    private static final long serialVersionUID = 2559776748028378988L;
    private static final String seqName = "seq_attendance_grade_id";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = seqName)
    @SequenceGenerator(name = seqName, sequenceName = seqName, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", insertable = false, updatable = false)
    private User student;
    @Column(name = "student_id")
    private Long studentId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false, insertable = false, updatable = false)
    private Group group;
    @Column(name = "group_id")
    private Long groupId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id", insertable = false, updatable = false)
    private Schedule schedule;
    @Column(name = "schedule_id")
    private Long scheduleId;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AttendanceStatus status;

//    @Column(name = "correct_hw_count")
//    private Integer correctHomeworkCount;

    @Column(name = "notes")
    private String notes;

}
