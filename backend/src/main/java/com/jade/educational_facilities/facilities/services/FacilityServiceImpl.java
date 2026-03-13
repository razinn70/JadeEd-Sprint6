package com.jade.educational_facilities.facilities.services;

import com.jade.educational_facilities.facilities.dao.FacilityDao;
import com.jade.educational_facilities.facilities.models.FacilityMarkerView;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacilityServiceImpl implements FacilityService {

    private final FacilityDao facilityDao;

    public FacilityServiceImpl(FacilityDao facilityDao) {
        this.facilityDao = facilityDao;
    }

    @Override
    public List<FacilityMarkerView> getAllFacilities() {
        return facilityDao.findAllFacilityMarkers();
    }

    @Override
    public long getFacilityCountByProvince(String province, String facilityType) {
        return facilityDao.countFacilitiesByProvince(province, facilityType);
    }
}