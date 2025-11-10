package resume_managing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class ResumeManagingBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ResumeManagingBackendApplication.class, args);
    }

}
