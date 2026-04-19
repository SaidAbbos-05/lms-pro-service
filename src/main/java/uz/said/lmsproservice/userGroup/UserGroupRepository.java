package uz.said.lmsproservice.userGroup;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import uz.said.lmsproservice.user.User;

import java.util.List;

@Repository
public interface UserGroupRepository extends CrudRepository<UserGroup, Long> {

    @Modifying
    @Query("update UserGroup set enabled = false where group.id = :id and enabled = true")
    void deleteAllByGroupId(Long id);

    @Query("select ug.user from  UserGroup ug where ug.group.id = :groupId and ug.enabled = true ")
    List<User> getUsersGroupId(Long groupId);
}
