package uz.said.lmsproservice.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.constants.Role;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;

    private String firstName;

    private String lastName;

    private String middleName;

    private String password;

    private String username;

    private String email;

    private String phone;

    private Role role;

    private Boolean active;

    public UserDto(User entity) {
        this.id = entity.getId();
        this.firstName = entity.getFirstName();
        this.lastName = entity.getLastName();
        this.middleName = entity.getLastName();
        this.email = entity.getEmail();
        this.phone = entity.getPhone();
        this.password = entity.getPassword();
        this.username = entity.getUsername();
        this.role = entity.getRole();
        this.active = entity.isActive();
    }
}
