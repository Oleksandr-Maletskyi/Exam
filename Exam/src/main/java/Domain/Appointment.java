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

     public void setDoctor(Doctor doctor) {
        if(doctor != null) {
            this.doctor = doctor;
        } else {
            throw new IllegalArgumentException("Лікар не може бути null");
        }
    }

    public void setPatient(Patient patient){
        if(patient != null) {
            this.patient = patient;
        } else {
            throw new IllegalArgumentException("Пацієнт не може бути null");
        }
    }

}
