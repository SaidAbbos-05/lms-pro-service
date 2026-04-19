package uz.said.lmsproservice.security.auth;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.said.lmsproservice.security.dto.AuthResponse;
import uz.said.lmsproservice.security.dto.LoginRequest;
import uz.said.lmsproservice.security.dto.RegisterRequest;
import uz.said.lmsproservice.user.User;
import uz.said.lmsproservice.user.dto.UserDto;

import static uz.said.lmsproservice.common.constants.AppConstants.API_VERSION;

@RestController
@RequiredArgsConstructor
@RequestMapping(API_VERSION+"/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }
}
