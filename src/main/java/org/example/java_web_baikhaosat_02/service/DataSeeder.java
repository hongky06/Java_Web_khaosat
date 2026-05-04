package org.example.java_web_baikhaosat_02.service;

import org.example.java_web_baikhaosat_02.model.Brand;
import org.example.java_web_baikhaosat_02.model.Device;
import org.example.java_web_baikhaosat_02.repository.BrandRepository;
import org.example.java_web_baikhaosat_02.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired private BrandRepository brandRepo;
    @Autowired private DeviceRepository deviceRepo;

    @Override
    public void run(String... args) {
        if (brandRepo.count() == 0) {[cite: 1]
            Brand apple = new Brand(); apple.setName("Apple");
            Brand samsung = new Brand(); samsung.setName("Samsung");
            Brand sony = new Brand(); sony.setName("Sony");
            brandRepo.saveAll(Arrays.asList(apple, samsung, sony));

            for (int i = 1; i <= 12; i++) {[cite: 1]
                Device d = new Device();
                d.setDeviceName("Sản phẩm " + i);
                d.setModelCode("MS-" + i);
                d.setBrand(i <= 4 ? apple : (i <= 8 ? samsung : sony));[cite: 1]
                deviceRepo.save(d);
            }
        }
    }
}