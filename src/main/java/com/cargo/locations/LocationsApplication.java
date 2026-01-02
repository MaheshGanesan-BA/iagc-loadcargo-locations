package com.cargo.locations;

import com.loadcargo.loadcargo.security.config.SecurityConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Import;

@SpringBootApplication(scanBasePackages = {
        "com.cargo.locations",
        "com.iagcargo.loadcargo.database.service"
},
exclude = {
                DataSourceAutoConfiguration.class
        })
@Import(SecurityConfig.class)
public class LocationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(LocationsApplication.class, args);
    }
}
