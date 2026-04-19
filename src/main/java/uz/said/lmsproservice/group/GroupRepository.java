package uz.said.lmsproservice.group;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    @Query("""
            select g from Group g
            join UserGroup ug on ug.group.id = g.id
            where ug.user.id = :id and g.active = true
            """)
    List<Group> getAllByUserId(Long id);

    @Query("select g from Group g where g.teacher.id =:id and g.active = true ")
    List<Group> getAllByTeacherId(Long id);

    @Modifying
    @Query("update Group set active = false where id = :id and active = true")
    void removeById(Long id);
}
