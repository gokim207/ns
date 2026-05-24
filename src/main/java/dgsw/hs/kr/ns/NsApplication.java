package dgsw.hs.kr.ns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class NsApplication {

    public static void main(String[] args) {
        SpringApplication.run(NsApplication.class, args);
    }

}
