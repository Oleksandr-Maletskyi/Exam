package Domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private LocalDateTime appointmentTime;

}
