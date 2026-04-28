import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DomainTest {
    @Test
    void nullDoctorNameTest(){
            Domain.Doctor doctor = new Domain.Doctor();
            try {
                doctor.setName(null);
            } catch (IllegalArgumentException e) {
                assert(e.getMessage().equals("Ім'я не може бути null"));
            }
    }

    @Test
    void setDoctorNameTest(){
        Domain.Doctor doctor = new Domain.Doctor();
        doctor.setName("John");
        assert(doctor.getName().equals("John"));
    }

    @Test
    void setPatientNameTest(){
        Domain.Patient patient = new Domain.Patient();
        patient.setName("John");
        assert(patient.getName().equals("John"));
    }

    @ParameterizedTest
    @CsvSource({
            "null, Ім'я не може быть null",
            "'', Ім'я не может быть null",
            "John, "
    })
    void DoctorNameTestParam(String name, String message){
        Domain.Doctor doctor = new Domain.Doctor();
        try {
            doctor.setName(name);
        } catch (IllegalArgumentException e) {
            assert(e.getMessage().equals("Ім'я не може бути null"));
        }
    }

    @Test
    void nullPatientNameTest(){
        Domain.Patient patient = new Domain.Patient();
        try {
            patient.setName(null);
        } catch (IllegalArgumentException e) {
            assert(e.getMessage().equals("Ім'я не може бути null"));
        }
    }
}
