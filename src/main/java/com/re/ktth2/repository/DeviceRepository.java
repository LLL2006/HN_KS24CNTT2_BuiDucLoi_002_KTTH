package com.re.ktth2.repository;

import com.re.ktth2.model.entity.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, Long>, JpaSpecificationExecutor<Device> {

    Page<Device> findAll(Specification<Device> spec, Pageable pageable);

    @Query("select d from Device d left join fetch d.brand where d.id = :id")
    Optional<Device> findByIdWithBrand(@Param("id") Long id);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("update Device d set d.brand = null where d.brand.id = :brandId")
    int clearBrandReferenceByBrandId(@Param("brandId") Long brandId);
}
