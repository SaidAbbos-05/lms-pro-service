package uz.said.lmsproservice.room.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomUpdateRequest {
    private String name;
    private Long number;
    private String description;
    private Boolean enabled;
}
