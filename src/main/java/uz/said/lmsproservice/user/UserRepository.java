package uz.said.lmsproservice.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import uz.said.lmsproservice.user.constants.Role;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);

    @Modifying
    @Query("update User u set u.active = false where u.id = :id")
    void removeById(Long id);

    @Query("select u from User  u where u.active= true")
    List<User> findAllActives();

    @Query("select u from User u where u.active = true and u.role = :role")
    List<User> findByRole(Role role);

    @Query("select u from User u where u.active = true and u.role = 'STUDENT'")
    List<User> findAllStudents();

    @Query("select u from User u where u.active = true and u.role = 'TEACHER'")
    List<User> findAllTeachers();
}
