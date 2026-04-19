package uz.said.lmsproservice.schedule;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import uz.said.lmsproservice.common.auditable.Auditable;
import uz.said.lmsproservice.group.Group;
import uz.said.lmsproservice.room.Room;
import uz.said.lmsproservice.user.User;

import java.io.Serial;
import java.time.DayOfWeek;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "schedules")
public class Schedule extends Auditable {

    @Serial
    private static final long serialVersionUID = 2559776748028378988L;
    private static final String seqName = "seq_schedule_id";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = seqName)
    @SequenceGenerator(name = seqName, sequenceName = seqName, allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private User teacher;

    @Enumerated(EnumType.STRING)
    @Column(name = "day_of_week", nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", insertable = false, updatable = false)
    private Room room;

    @Column(name = "room_id")
    private Long roomId;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

}