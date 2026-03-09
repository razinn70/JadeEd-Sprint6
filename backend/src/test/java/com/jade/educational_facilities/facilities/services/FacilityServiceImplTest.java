package com.jade.educational_facilities.facilities.services;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.jade.educational_facilities.facilities.dao.FacilityDao;
import com.jade.educational_facilities.facilities.models.Facility;
import com.jade.educational_facilities.facilities.models.FacilityMarkerView;
import com.jade.educational_facilities.facilities.services.FacilityServiceImpl;

public class FacilityServiceImplTest {
    @Mock
    private FacilityDao facilityDao;

    @InjectMocks
    private FacilityServiceImpl facilityService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllFacilities() {
        List<FacilityMarkerView> expectedFacilities = new ArrayList<>();
        when (facilityDao.findAllFacilityMarkers()).thenReturn(expectedFacilities);

        List<FacilityMarkerView> result = facilityService.getAllFacilities();
        assertNotNull(result);
        assertEquals(expectedFacilities, result);
        verify(facilityDao, times(1)).findAllFacilityMarkers();
    }
}