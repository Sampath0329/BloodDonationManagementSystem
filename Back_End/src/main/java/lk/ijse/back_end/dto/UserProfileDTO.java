package lk.ijse.back_end.dto;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserProfileDTO {
    private Long id;
    private String email;
    private String bloodGroup;
    private String nicId;
    private String drivingLicenseId;
    private String contact;
    private String age;
    private String address;
    private String gender;

    private List<DonorAppointmentDTO> appointments;

    @Override
    public String toString() {
        return "UserProfileDTO{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", nicId='" + nicId + '\'' +
                ", drivingLicenseId='" + drivingLicenseId + '\'' +
                ", contact='" + contact + '\'' +
                ", age='" + age + '\'' +
                ", address='" + address + '\'' +
                ", gender='" + gender + '\'' +
                ", appointments=" + appointments +
                '}';
    }
}

