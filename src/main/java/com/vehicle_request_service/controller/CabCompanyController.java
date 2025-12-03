package com.vehicle_request_service.controller;

import com.vehicle_request_service.dto.CabCompanyResponse;
import com.vehicle_request_service.service.CabCompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cab-companies")
public class CabCompanyController {

    private final CabCompanyService cabCompanyService;

    @Autowired
    public CabCompanyController(CabCompanyService cabCompanyService) {
        this.cabCompanyService = cabCompanyService;
    }

    @GetMapping
    public ResponseEntity<List<CabCompanyResponse>> getAllCabCompanies() {
        List<CabCompanyResponse> cabCompanies = cabCompanyService.getAllCabCompanies();
        return new ResponseEntity<>(cabCompanies, HttpStatus.OK);
    }
}
