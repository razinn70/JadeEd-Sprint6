package com.jade.educational_facilities.facilities.services;

import com.jade.educational_facilities.facilities.models.FacilityMarkerView;
import java.util.List;

public interface FacilityService {
    List<FacilityMarkerView> getAllFacilities();
    long getFacilityCountByProvince(String province, String facilityType);
}