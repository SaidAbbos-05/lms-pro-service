package uz.said.lmsproservice.security.auth;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import uz.said.lmsproservice.security.JwtUtils;
import uz.said.lmsproservice.security.dto.AuthResponse;
import uz.said.lmsproservice.security.dto.LoginRequest;
import uz.said.lmsproservice.security.dto.RegisterRequest;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.UserService;
import uz.said.lmsproservice.user.constants.Role;
import uz.said.lmsproservice.user.dto.UserDto;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public AuthResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Map<String, Object> claims = new HashMap<>();
        // Add roles or other claims if needed
        User user = userService.findByUsernameOrThrow(userDetails.getUsername());
        return AuthResponse.builder()
                .accessToken(jwtUtils.generateAccessToken(userDetails.getUsername(), claims))
                .refreshToken(jwtUtils.generateRefreshToken(userDetails.getUsername(), claims))
                .user(new UserDto(user))
                .build();
    }

    public UserDto register(RegisterRequest registerRequest) {
        User user = User.builder()
                .firstName(registerRequest.getFirstName())
                .lastName(registerRequest.getLastName())
                .middleName(registerRequest.getMiddleName())
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .phone(registerRequest.getPhone())
                .password(registerRequest.getPassword())
                .role(Role.STUDENT)
                .active(true)
                .build();
        User savedUser = userService.createUser(user);
        return new UserDto(savedUser);
    }
}
