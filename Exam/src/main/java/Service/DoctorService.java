package Service;

import Domain.Clinic;
import Domain.Speciality;

import java.util.Scanner;

public class DoctorService implements Service{
    public static void create(){
        Scanner scanner = new Scanner(System.in);
        int id = Clinic.getDoctorNextId();
        System.out.println("Введіть ім'я лікаря:");
        String name = scanner.nextLine();
        System.out.println("Введіть спеціальність лікаря:");
        String specialtyString = scanner.nextLine();
        Speciality speciality = Speciality.valueOf(specialtyString.toUpperCase());
        System.out.println("Введіть номер телефону лікаря:");
        int phoneNumber = scanner.nextInt();
        Clinic.addDoctor(new Domain.Doctor(id, name, speciality, phoneNumber));
    }


}
