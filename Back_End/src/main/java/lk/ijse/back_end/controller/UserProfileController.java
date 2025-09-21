package lk.ijse.back_end.controller;

import lk.ijse.back_end.dto.APIResponse;
import lk.ijse.back_end.dto.PasswordChangeRequest;
import lk.ijse.back_end.dto.UserProfileDTO;
import lk.ijse.back_end.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/userprofile")
@RequiredArgsConstructor
public class UserProfileController {

    @Autowired
    private final UserProfileService userProfileService;

    @PostMapping("/save")
    public ResponseEntity<APIResponse> saveProfile(@RequestBody UserProfileDTO dto) {

        UserProfileDTO userProfileDTO = userProfileService.saveOrUpdateProfile(dto);
//        userProfileDTO.toString();
        APIResponse response = new APIResponse(200, "User registered successfully", null);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/{email}")
    public ResponseEntity<APIResponse> getProfile(@PathVariable String email) {
        System.out.println("GetProfile");

        UserProfileDTO profile = userProfileService.getProfile(email);

        System.out.println("profile.toString() "+ profile.toString());
        APIResponse response = new APIResponse(200, "User profile fetched successfully", profile);
        return ResponseEntity.status(201).body(response);
    }

    @PostMapping("/change-password")
    public ResponseEntity<APIResponse> changePassword(@RequestBody PasswordChangeRequest request) {

        System.out.println("principal.getName() ");
        userProfileService.changePassword(request);
        APIResponse response = new APIResponse(200, "Password updated successfully", null);
        return ResponseEntity.status(201).body(response);
    }
}
