package com.re.ktth2.config;

import com.re.ktth2.model.entity.Brand;
import com.re.ktth2.model.entity.Device;
import com.re.ktth2.repository.BrandRepository;
import com.re.ktth2.repository.DeviceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final DeviceRepository deviceRepository;

    public DataInitializer(BrandRepository brandRepository, DeviceRepository deviceRepository) {
        this.brandRepository = brandRepository;
        this.deviceRepository = deviceRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (brandRepository.count() > 0) {
            return;
        }

        Brand apple = persistBrand("Apple", "Thương hiệu công nghệ cao cấp");
        Brand samsung = persistBrand("Samsung", "Thương hiệu điện tử toàn cầu");
        Brand xiaomi = persistBrand("Xiaomi", "Thương hiệu thiết bị thông minh");

        persistDevice("iPhone 15 Pro", "APL-IP15P", 28990000.0,
                LocalDate.of(2023, 9, 22),
                "https://picsum.photos/id/160/120/120", apple, true);
        persistDevice("iPad Air 5", "APL-IPADA5", 16990000.0,
                LocalDate.of(2022, 3, 18),
                "https://picsum.photos/id/161/120/120", apple, true);
        persistDevice("MacBook Air M2", "APL-MBA-M2", 25990000.0,
                LocalDate.of(2022, 7, 15),
                "https://picsum.photos/id/162/120/120", apple, true);
        persistDevice("Apple Watch Series 9", "APL-AWS9", 9990000.0,
                LocalDate.of(2023, 9, 22),
                "https://picsum.photos/id/163/120/120", apple, false);

        persistDevice("Galaxy S24 Ultra", "SS-S24U", 33990000.0,
                LocalDate.of(2024, 1, 31),
                "https://picsum.photos/id/170/120/120", samsung, true);
        persistDevice("Galaxy Tab S9", "SS-TABS9", 19990000.0,
                LocalDate.of(2023, 8, 11),
                "https://picsum.photos/id/171/120/120", samsung, true);
        persistDevice("Galaxy Watch 6", "SS-GW6", 6990000.0,
                LocalDate.of(2023, 8, 11),
                "https://picsum.photos/id/172/120/120", samsung, false);
        persistDevice("Galaxy Buds 2 Pro", "SS-GB2P", 4990000.0,
                LocalDate.of(2022, 8, 26),
                "https://picsum.photos/id/173/120/120", samsung, true);

        persistDevice("Xiaomi 14", "XM-14", 19990000.0,
                LocalDate.of(2024, 2, 25),
                "https://picsum.photos/id/180/120/120", xiaomi, true);
        persistDevice("Redmi Note 13 Pro", "XM-RN13P", 8990000.0,
                LocalDate.of(2024, 1, 15),
                "https://picsum.photos/id/181/120/120", xiaomi, true);
        persistDevice("Xiaomi Pad 6", "XM-PAD6", 8990000.0,
                LocalDate.of(2023, 4, 18),
                "https://picsum.photos/id/182/120/120", xiaomi, false);
        persistDevice("Xiaomi Watch S1", "XM-WS1", 4990000.0,
                LocalDate.of(2022, 3, 15),
                "https://picsum.photos/id/183/120/120", xiaomi, true);
    }

    private Brand persistBrand(String name, String description) {
        Brand b = Brand.builder()
                .name(name)
                .description(description)
                .build();
        return brandRepository.save(b);
    }

    private void persistDevice(String name, String code, Double price, LocalDate date,
                               String image, Brand brand, Boolean isAvailable) {
        Device d = Device.builder()
                .deviceName(name)
                .modelCode(code)
                .price(price)
                .manufactureDate(date)
                .productImage(image)
                .brand(brand)
                .isAvailable(isAvailable)
                .build();
        deviceRepository.save(d);
    }
}
