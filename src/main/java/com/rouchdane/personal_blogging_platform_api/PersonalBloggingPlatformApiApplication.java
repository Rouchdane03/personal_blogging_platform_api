package com.rouchdane.personal_blogging_platform_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PersonalBloggingPlatformApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(PersonalBloggingPlatformApiApplication.class, args);

        // Affiche le classpath
        String classpath = System.getProperty("java.class.path");
        System.out.println("CLASSPATH:");
        String[] split = classpath.split(":");
        System.out.println(split.length);
        for (String entry : split) {
            System.out.println("  - " + entry);
        }
    }

}
