package com.pihu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PihuCoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(PihuCoreApplication.class, args);
        System.out.println("""
            ╔══════════════════════════════════╗
            ║   PIHU is alive on port 8080!   ║
            ╚══════════════════════════════════╝
            """);
    }
}