package Service;

import Domain.Clinic;
import Domain.Speciality;

import java.util.Scanner;

public class PatientService {
    public static void create(){
        Scanner scanner = new Scanner(System.in);
        int id = Clinic.getPatientNextId();
        System.out.println("Введіть ім'я пацієнта:");
        String name = scanner.nextLine();
        System.out.println("Введіть спеціальність лікаря:");
        String specialtyString = scanner.nextLine();
        Speciality speciality = Speciality.valueOf(specialtyString.toUpperCase());
        System.out.println("Введіть номер телефону лікаря:");
        int phoneNumber = scanner.nextInt();
        Clinic.addPatients(new Domain.Patient(id, name, phoneNumber));
    }
}
