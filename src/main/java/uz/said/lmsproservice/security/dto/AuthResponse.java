package uz.said.lmsproservice.security.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.said.lmsproservice.user.dto.UserDto;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private TokenDto accessToken;
    private TokenDto refreshToken;
    private UserDto user;
}
