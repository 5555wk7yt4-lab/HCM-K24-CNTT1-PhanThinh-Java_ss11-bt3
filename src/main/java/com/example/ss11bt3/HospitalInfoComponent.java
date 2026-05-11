package com.example.ss11bt3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoComponent implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(HospitalInfoComponent.class);

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @Override
    public void run(String... args) throws Exception {
        logger.info("=== Thông tin Bệnh viện ===");
        logger.info("Tên bệnh viện: {}", hospitalName);
        logger.info("Hotline: {}", hospitalHotline);
        logger.info("========================");
        
        System.out.println("Chào mừng đến với " + hospitalName);
        System.out.println("Hotline: " + hospitalHotline);
    }
}
