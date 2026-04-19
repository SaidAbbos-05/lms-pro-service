package uz.said.lmsproservice.group.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroupUpdateRequest {
    private String name;
    private String description;
    private Long courseId;
    private Long teacherId;
    private Boolean active;
    private List<Long> students;
}
