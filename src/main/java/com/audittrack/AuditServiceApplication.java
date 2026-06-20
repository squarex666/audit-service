package com.audittrack;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
@Slf4j
public class AuditServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuditServiceApplication.class, args);
    }

    @EventListener(ContextRefreshedEvent.class)
    public void onApplicationEvent() {
        log.info("=================================================");
        log.info("  AuditTrack API запущен успешно! 🚀");
        log.info("=================================================");
        log.info("  📡 API:        http://localhost:8080/api/v1/events");
        log.info("  📖 Swagger UI: http://localhost:8080/swagger-ui.html");
        log.info("  💾 H2 Console: http://localhost:8080/h2-console");
        log.info("=================================================");
    }
}