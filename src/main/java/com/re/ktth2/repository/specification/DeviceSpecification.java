package com.re.ktth2.repository.specification;

import com.re.ktth2.model.entity.Device;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public class DeviceSpecification {

    public static Specification<Device> hasName(String deviceName) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(deviceName)) return null;
            return cb.like(cb.lower(root.get("deviceName")), "%" + deviceName.toLowerCase() + "%");
        };
    }

    public static Specification<Device> hasBrand(Long brandId) {
        return (root, query, cb) -> {
            if (brandId == null) return null;
            return cb.equal(root.get("brand").get("id"), brandId);
        };
    }
}
