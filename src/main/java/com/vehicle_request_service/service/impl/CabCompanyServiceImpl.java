package com.vehicle_request_service.service.impl;

import com.vehicle_request_service.dto.CabCompanyResponse;
import com.vehicle_request_service.entity.CabCompany;
import com.vehicle_request_service.repository.CabCompanyRepository;
import com.vehicle_request_service.service.CabCompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CabCompanyServiceImpl implements CabCompanyService {

    private final CabCompanyRepository cabCompanyRepository;

    @Autowired
    public CabCompanyServiceImpl(CabCompanyRepository cabCompanyRepository) {
        this.cabCompanyRepository = cabCompanyRepository;
    }

    @Override
    public List<CabCompanyResponse> getAllCabCompanies() {
        List<CabCompany> companies = cabCompanyRepository.findAll();
        return companies.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private CabCompanyResponse mapToResponse(CabCompany company) {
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
