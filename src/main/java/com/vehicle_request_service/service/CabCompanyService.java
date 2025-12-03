package com.vehicle_request_service.service;

import com.vehicle_request_service.dto.CabCompanyResponse;
import java.util.List;

public interface CabCompanyService {
    List<CabCompanyResponse> getAllCabCompanies();
}
