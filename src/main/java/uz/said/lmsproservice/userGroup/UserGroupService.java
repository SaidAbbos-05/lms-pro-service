package uz.said.lmsproservice.userGroup;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.said.lmsproservice.group.Group;
import uz.said.lmsproservice.user.User;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserGroupService {

    private final UserGroupRepository userGroupRepository;

    public void save(Group group, List<Long> studentIds) {
        List<UserGroup> res = new ArrayList<>();
        if (studentIds == null) {
            return;
        }
        for (Long studentId : studentIds) {
            res.add(new UserGroup(studentId, group.getId()));
        }
        userGroupRepository.saveAll(res);
    }

    @Transactional
    public void update(Group group, List<Long> studentIds) {
        userGroupRepository.deleteAllByGroupId(group.getId());
        save(group, studentIds);
    }


    public List<User> getAllUsersByGroupId(Long groupId) {
        return userGroupRepository.getUsersGroupId(groupId);
    }
}
