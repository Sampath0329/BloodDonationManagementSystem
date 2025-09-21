package lk.ijse.back_end.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "donor_appointment")
public class DonorAppointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private LocalDate lastDonationDate;

    // Many appointments can belong to one user profile
    @ManyToOne
    @JoinColumn(name = "user_profile_id")
    private UserProfile userProfile;
}
