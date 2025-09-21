package lk.ijse.back_end.controller;

import lk.ijse.back_end.dto.APIResponse;
import lk.ijse.back_end.dto.DonorAppointmentDTO;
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

    @GetMapping("/all")
    public ResponseEntity<List<DonorAppointmentDTO>> getAllAppointments() {
        return ResponseEntity.ok(service.getAllAppointments());
    }
}
