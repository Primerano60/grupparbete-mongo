package se.iths.grupp1.grupparbetemongodb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrupparbeteMongodbApplication implements CommandLineRunner {

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    public static void main(String[] args) {
        SpringApplication.run(GrupparbeteMongodbApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if(!runEnabled)
            return;

        // Integration here!
    }
}
