package com.vehicle_request_service.repository;

import com.vehicle_request_service.entity.CabCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CabCompanyRepository extends JpaRepository<CabCompany, Long> {
}
