package lk.ijse.back_end.dto;

import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class DonorAppointmentDTO {

    private Long id;
    private String donorName;
    private Integer donorAge;
    private String bloodGroup;
    private String gender;
    private String contactNumber;
    private String district;
    private String email;
    private String homeAddress;
    private String hospitalName;
    private String lastDonationDate; // keep as String for frontend compatibility

    @Override
    public String toString() {
        return "DonorAppointmentDTO{" +
                ", donorName='" + donorName + '\'' +
                ", donorAge=" + donorAge +
                ", bloodGroup='" + bloodGroup + '\'' +
                ", gender='" + gender + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", district='" + district + '\'' +
                ", email='" + email + '\'' +
                ", homeAddress='" + homeAddress + '\'' +
                ", hospitalName='" + hospitalName + '\'' +
                ", lastDonationDate='" + lastDonationDate + '\'' +
                '}';
    }
}
