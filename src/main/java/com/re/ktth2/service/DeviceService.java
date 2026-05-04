package com.re.ktth2.service;

import com.re.ktth2.model.entity.Device;
import com.re.ktth2.repository.DeviceRepository;
import com.re.ktth2.repository.specification.DeviceSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeviceService {
    private final DeviceRepository deviceRepository;


    public Page<Device> findAll(String deviceName, Long brandId, Pageable pageable) {
        Specification<Device> spec = Specification
                .where(DeviceSpecification.hasName(deviceName))
                .and(DeviceSpecification.hasBrand(brandId));

        return deviceRepository.findAll(spec, pageable);
    }

    public Device findById(Long id) {
        return deviceRepository.findById(id).orElse(null);
    }

    public void save(Device device) {
        deviceRepository.save(device);
    }

    public void deleteById(Long id) {
        deviceRepository.deleteById(id);
    }
}