package uz.said.lmsproservice.course;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends CrudRepository<Course, Long> {

    @Modifying
    @Query("update Course set active = false where id = :id and active = true ")
    void removeById(Long id);

    @Query("select c from Course c where c.active= true ")
    List<Course> findAllActives();
}
