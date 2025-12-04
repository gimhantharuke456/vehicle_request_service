package com.vehicle_request_service.service.impl;

import com.vehicle_request_service.dto.CabCompanyResponse;
import com.vehicle_request_service.dto.VehicleRequestCreateDto;
import com.vehicle_request_service.dto.VehicleRequestResponse;
import com.vehicle_request_service.dto.VehicleRequestUpdateDto;
import com.vehicle_request_service.entity.CabCompany;
import com.vehicle_request_service.entity.VehicleRequest;
import com.vehicle_request_service.repository.CabCompanyRepository;
import com.vehicle_request_service.repository.VehicleRequestRepository;
import com.vehicle_request_service.service.VehicleRequestService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleRequestServiceImpl implements VehicleRequestService {

    private final VehicleRequestRepository vehicleRequestRepository;
    private final CabCompanyRepository cabCompanyRepository;

    public VehicleRequestServiceImpl(VehicleRequestRepository vehicleRequestRepository,
            CabCompanyRepository cabCompanyRepository) {
        this.vehicleRequestRepository = vehicleRequestRepository;
        this.cabCompanyRepository = cabCompanyRepository;
    }

    @Override
    @Transactional
    public VehicleRequestResponse createRequest(VehicleRequestCreateDto createDto) {
        CabCompany cabCompany = cabCompanyRepository.findById(createDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Cab company not found with id: " + createDto.getCompanyId()));

        VehicleRequest vehicleRequest = new VehicleRequest();
        vehicleRequest.setVehicleType(createDto.getVehicleType());
        vehicleRequest.setStatus(createDto.getStatus());
        vehicleRequest.setNeedDate(createDto.getNeedDate());
        vehicleRequest.setNumberOfDays(createDto.getNumberOfDays());
        vehicleRequest.setWithDriver(createDto.getWithDriver());
        vehicleRequest.setContactEmail(createDto.getContactEmail());
        vehicleRequest.setContactNumber(createDto.getContactNumber());
        vehicleRequest.setAdditionalNote(createDto.getAdditionalNote());
        vehicleRequest.setCabCompany(cabCompany);

        VehicleRequest savedRequest = vehicleRequestRepository.save(vehicleRequest);
        return mapToResponse(savedRequest);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleRequestResponse> getAllRequests() {
        List<VehicleRequest> requests = vehicleRequestRepository.findAll();
        return requests.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleRequestResponse getRequestById(Long id) {
        VehicleRequest vehicleRequest = vehicleRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle request not found with id: " + id));
        return mapToResponse(vehicleRequest);
    }

    @Override
    @Transactional
    public VehicleRequestResponse updateRequest(Long id, VehicleRequestUpdateDto updateDto) {
        VehicleRequest vehicleRequest = vehicleRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle request not found with id: " + id));

        if (updateDto.getCompanyId() != null) {
            CabCompany cabCompany = cabCompanyRepository.findById(updateDto.getCompanyId())
                    .orElseThrow(
                            () -> new RuntimeException("Cab company not found with id: " + updateDto.getCompanyId()));
            vehicleRequest.setCabCompany(cabCompany);
        }

        if (updateDto.getVehicleType() != null) {
            vehicleRequest.setVehicleType(updateDto.getVehicleType());
        }
        if (updateDto.getStatus() != null) {
            vehicleRequest.setStatus(updateDto.getStatus());
        }
        if (updateDto.getNeedDate() != null) {
            vehicleRequest.setNeedDate(updateDto.getNeedDate());
        }
        if (updateDto.getNumberOfDays() != null) {
            vehicleRequest.setNumberOfDays(updateDto.getNumberOfDays());
        }
        if (updateDto.getWithDriver() != null) {
            vehicleRequest.setWithDriver(updateDto.getWithDriver());
        }
        if (updateDto.getContactEmail() != null) {
            vehicleRequest.setContactEmail(updateDto.getContactEmail());
        }
        if (updateDto.getContactNumber() != null) {
            vehicleRequest.setContactNumber(updateDto.getContactNumber());
        }
        if (updateDto.getAdditionalNote() != null) {
            vehicleRequest.setAdditionalNote(updateDto.getAdditionalNote());
        }

        VehicleRequest updatedRequest = vehicleRequestRepository.save(vehicleRequest);
        return mapToResponse(updatedRequest);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleRequestResponse> getRequestsByCompanyId(Long companyId) {
        List<VehicleRequest> requests = vehicleRequestRepository.findByCabCompanyId(companyId);
        return requests.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleRequestResponse> getRequestsByContactEmail(String contactEmail) {
        List<VehicleRequest> requests = vehicleRequestRepository.findByContactEmail(contactEmail);
        return requests.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteRequest(Long id) {
        VehicleRequest vehicleRequest = vehicleRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle request not found with id: " + id));
        vehicleRequestRepository.delete(vehicleRequest);
    }

    private VehicleRequestResponse mapToResponse(VehicleRequest vehicleRequest) {
        VehicleRequestResponse response = new VehicleRequestResponse();
        response.setId(vehicleRequest.getId());
        response.setVehicleType(vehicleRequest.getVehicleType());
        response.setStatus(vehicleRequest.getStatus());
        response.setNeedDate(vehicleRequest.getNeedDate());
        response.setNumberOfDays(vehicleRequest.getNumberOfDays());
        response.setWithDriver(vehicleRequest.getWithDriver());
        response.setContactEmail(vehicleRequest.getContactEmail());
        response.setContactNumber(vehicleRequest.getContactNumber());
        response.setAdditionalNote(vehicleRequest.getAdditionalNote());
        response.setCreatedAt(vehicleRequest.getCreatedAt());
        response.setUpdatedAt(vehicleRequest.getUpdatedAt());

        if (vehicleRequest.getCabCompany() != null) {
            response.setCabCompany(mapCabCompanyToResponse(vehicleRequest.getCabCompany()));
        }

        return response;
    }

    private CabCompanyResponse mapCabCompanyToResponse(CabCompany company) {
        CabCompanyResponse response = new CabCompanyResponse();
        response.setId(company.getId());
        response.setName(company.getName());
        response.setRegistrationNo(company.getRegistrationNo());
        response.setAddress(company.getAddress());
        response.setContactPerson(company.getContactPerson());
        response.setPhoneNumbers(company.getPhoneNumbers());
        response.setEmail(company.getEmail());
        response.setRemarks(company.getRemarks());
        response.setLicenseStatus(company.getLicenseStatus());
        response.setActive(company.getActive());
        response.setCreatedAt(company.getCreatedAt());
        response.setUpdatedAt(company.getUpdatedAt());
        return response;
    }
}
