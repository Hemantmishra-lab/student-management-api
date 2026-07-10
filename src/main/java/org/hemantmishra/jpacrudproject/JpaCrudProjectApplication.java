package org.hemantmishra.jpacrudproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;



@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})

public class JpaCrudProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpaCrudProjectApplication.class, args);
    }

}
