package id.kreduit.master;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "id.kreduit")
public class KreduitMasterApplication {

    public static void main(String[] args) {
        SpringApplication.run(KreduitMasterApplication.class, args);
    }

}
