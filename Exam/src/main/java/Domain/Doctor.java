package Domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    private int id;
    private static final Logger logger = LogManager.getLogger();
    private String name;
    private Speciality speciality;
    private int phoneNumber;

    public void setName(String name) {
        if(name != null) {
            this.name = name;
        } else {
            logger.warn("Ім'я не може бути null");
            throw new IllegalArgumentException("Ім'я не може бути null");
        }
    }
}
