package com.dm.toolkit.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.dm.toolkit")
@EnableJpaRepositories(basePackages = "com.dm.toolkit")
@EntityScan(basePackages = "com.dm.toolkit")
public class DmToolkitApplication {

    public static void main(String[] args) {
        SpringApplication.run(DmToolkitApplication.class, args);
    }

}
