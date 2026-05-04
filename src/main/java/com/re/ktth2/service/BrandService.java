package com.re.ktth2.service;

import com.re.ktth2.model.entity.Brand;
import com.re.ktth2.model.entity.Device;
import com.re.ktth2.repository.BrandRepository;
import com.re.ktth2.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final DeviceRepository deviceRepository;

    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    public Brand findById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }

    public void save(Brand brand) {
        brandRepository.save(brand);
    }

    @Transactional
    public void deleteById(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thương hiệu"));

        if (brand.getDevices() != null) {
            for (Device device : brand.getDevices()) {
                device.setBrand(null);
                deviceRepository.save(device);
            }
        }

        brandRepository.delete(brand);
    }
}