package uz.said.lmsproservice.schedule;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface ScheduleRepository extends CrudRepository<Schedule, Long> {
    List<Schedule> findByGroupId(Long groupId);

    @Query("select s from Schedule s where s.teacher.id = :teacherId and s.active = true ")
    List<Schedule> findByTeacherId(Long teacherId);

    List<Schedule> findByRoomId(Long roomId);
    List<Schedule> findByDayOfWeek(DayOfWeek dayOfWeek);

    @Query("select s from Schedule s where s.active = true")
    List<Schedule> findAllActives();

    @Query("""
            select s from Schedule s 
            join Group g on g.id = s.group.id
            join UserGroup ug on ug.group.id = g.id
            where ug.user.id = :userId and s.active = true
            """)
    List<Schedule> findByStudentId(Long userId);
}

