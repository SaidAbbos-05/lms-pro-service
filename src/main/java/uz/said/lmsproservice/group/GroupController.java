package uz.said.lmsproservice.group;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.said.lmsproservice.common.constants.AppConstants;
import uz.said.lmsproservice.group.dto.GroupCreateRequest;
import uz.said.lmsproservice.group.dto.GroupDto;
import uz.said.lmsproservice.group.dto.GroupUpdateRequest;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppConstants.API_VERSION + "/groups")
public class GroupController {

    private final GroupService groupService;

    @GetMapping
    public ResponseEntity<List<GroupDto>> getAllGroups() {
        return ResponseEntity.ok(groupService.getAllGroups());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupDto> getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-userId/{id}")
    public ResponseEntity<List<GroupDto>> getByUSerId(@PathVariable Long id){
        return groupService.getAllByUSerId(id);
    }

    @GetMapping("/by-teacherId/{id}")
    public ResponseEntity<List<GroupDto>> getByTeacherId(@PathVariable Long id){
        return groupService.getAllByTeacherId(id);
    }

    @PostMapping
    public ResponseEntity<GroupDto> createGroup(@RequestBody GroupCreateRequest request) {
        return ResponseEntity.ok(groupService.createGroup(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GroupDto> updateGroup(@PathVariable Long id, @RequestBody GroupUpdateRequest request) {
        return ResponseEntity.ok(groupService.updateGroup(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return ResponseEntity.noContent().build();
    }
}
