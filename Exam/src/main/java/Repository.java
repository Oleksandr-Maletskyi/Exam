import Domain.Clinic;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Repository {
    private static final Logger logger = LogManager.getLogger();
    public static void save (Clinic clinic){
        try(ObjectOutputStream oos = new ObjectOutputStream(new java.io.FileOutputStream("clinic.dat"))){
            oos.writeObject(clinic);
            logger.info("Дані клініки успішно збережено.");
            System.out.println("Дані клініки успішно збережено.");
        } catch (Exception e){
            logger.info("Помилка при збереженні даних клініки: {}", e.getMessage());
            System.out.println("Помилка при збереженні даних клініки: " + e.getMessage());
        }
    }
}
