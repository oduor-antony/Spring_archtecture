package first.com.first.student;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@Configuration
public class StudentConfig {
    @Bean
    public CommandLineRunner commandLineRunner(StudentRepository repository){
        return args ->{
            Student Antony= new Student(
                    "Antony",
                    "anthonyoduor99@gmail.com",
                    LocalDate.of(2000, Month.JANUARY,23)

            );
            Student Alex= new Student(

                            "Alex",
                            "alex99@gmail.com",
                            LocalDate.of(2004, Month.JANUARY,23)
                    );
            Student Daniel= new Student(

                    "Daniel",
                    "daniel@gmail.com",
                    LocalDate.of(2006, Month.JANUARY,23)
            );
            Student Nora= new Student(
                    "Nora",
                    "Nora@gmail.com",
                    LocalDate.of(2002, Month.JANUARY,23)
            );
            repository.saveAll(List.of(Antony,Alex,Daniel,Nora));
        };
    }
}
