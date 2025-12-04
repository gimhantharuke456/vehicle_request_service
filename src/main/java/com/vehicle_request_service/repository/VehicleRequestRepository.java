package com.vehicle_request_service.repository;

import com.vehicle_request_service.entity.VehicleRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRequestRepository extends JpaRepository<VehicleRequest, Long> {
    List<VehicleRequest> findByCabCompanyId(Long companyId);

    List<VehicleRequest> findByContactEmail(String contactEmail);
}
