package lk.ijse.back_end.controller;


import lk.ijse.back_end.dto.APIResponse;
import lk.ijse.back_end.dto.AuthDTO;
import lk.ijse.back_end.dto.RegisterDTO;
import lk.ijse.back_end.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping(value = "/register")
    public ResponseEntity<APIResponse> registerUser(@RequestBody RegisterDTO registerDTO) {
        System.out.println("Register request received: " + registerDTO);
        authService.register(registerDTO);
        APIResponse response = new APIResponse(200, "User registered successfully", null);
        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<APIResponse> login( @RequestBody AuthDTO authDTO){
        System.out.println("Login request received: " + authDTO);
        return ResponseEntity.ok(new APIResponse(200,
                "User logged in successfully",
                authService.authenticate(authDTO)));
    }
}
