package uz.said.lmsproservice.attendaceGrade;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttendanceGradeRepository extends CrudRepository<AttendanceGrade, Long> {
}
