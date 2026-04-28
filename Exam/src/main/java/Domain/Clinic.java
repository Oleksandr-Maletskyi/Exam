package Domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Clinic {
    private static List<Doctor> doctors = Collections.synchronizedList(new ArrayList<>());
    private static List<Patient> patients = Collections.synchronizedList(new ArrayList<>());
    private static List<Appointment> appointments = Collections.synchronizedList(new ArrayList<>());

    private int DoctorNextId;
    private int PatientNextId;

    public static int getDoctorNextId() {
        return DoctorNextId++;
    }

    public static int getPatientNextId() {
        return PatientNextId++;
    }

    public static void addDoctor(Doctor doctor){
        doctors.add(doctor);
    }
    public static void addPatients(Patient patient){
        patients.add(patient);
    }
    public static void addAppointment(Appointment appointment){
        appointments.add(appointment);
    }

    public static void removeDoctor(Doctor doctor){
        doctors.remove(doctor);
    }
    public static void removePatients(Patient patient){
        patients.remove(patient);
    }
    public static void removeAppointment(Appointment appointment){
        appointments.remove(appointment);
    }
}
