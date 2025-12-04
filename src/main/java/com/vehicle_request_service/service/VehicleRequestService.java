package com.vehicle_request_service.service;

import com.vehicle_request_service.dto.VehicleRequestCreateDto;
import com.vehicle_request_service.dto.VehicleRequestResponse;
import com.vehicle_request_service.dto.VehicleRequestUpdateDto;

import java.util.List;

public interface VehicleRequestService {
    VehicleRequestResponse createRequest(VehicleRequestCreateDto createDto);

    List<VehicleRequestResponse> getAllRequests();

    VehicleRequestResponse getRequestById(Long id);

    VehicleRequestResponse updateRequest(Long id, VehicleRequestUpdateDto updateDto);

    List<VehicleRequestResponse> getRequestsByCompanyId(Long companyId);

    List<VehicleRequestResponse> getRequestsByContactEmail(String contactEmail);

    void deleteRequest(Long id);
}
