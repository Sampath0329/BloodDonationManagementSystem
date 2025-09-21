package lk.ijse.back_end.controller;

import lk.ijse.back_end.dto.APIResponse;
import lk.ijse.back_end.dto.DonorAppointmentDTO;
import lk.ijse.back_end.dto.UserProfileDTO;
import lk.ijse.back_end.service.DonorAppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/donordashbord")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DonorAppointmentController {
    private final DonorAppointmentService service;

    @PostMapping("/save")
    public ResponseEntity<APIResponse> saveAppointment(@RequestBody DonorAppointmentDTO dto) {
        service.saveAppointment(dto);
        APIResponse response = new APIResponse(200, "Appointment saved successfully",null);
        return ResponseEntity.ok(response);

    }

    @GetMapping("/{email}")
    public ResponseEntity<APIResponse> getProfile(@PathVariable String email) {

        System.out.println("Dashboard GetProfile");

        UserProfileDTO profile = service.getProfile(email);

        System.out.println("profile.toString() "+ profile.toString());
        APIResponse response = new APIResponse(200, "User profile fetched successfully", profile);
        return ResponseEntity.status(201).body(response);
    }
}
