package com.jade.educational_facilities.facilities.controllers;

import com.jade.educational_facilities.facilities.models.FacilityMarkerView;
import com.jade.educational_facilities.facilities.services.FacilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
public class FacilityController {

    private final FacilityService facilityService;

    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }

    @GetMapping
    public List<FacilityMarkerView> getFacilities() {
        return facilityService.getAllFacilities();
    }

    @GetMapping("/count")
    public long getFacilityCountByProvince(@RequestParam String province, @RequestParam String facilityType) {
        return facilityService.getFacilityCountByProvince(province, facilityType);
    }
}