package com.jade.educational_facilities.facilities.controllers;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jade.educational_facilities.facilities.services.FacilityService;
import java.util.List;

@WebMvcTest(FacilityController.class)
class FacilityControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FacilityService facilityService;

    @Test
    void getFacilities() throws Exception {
        when(facilityService.getAllFacilities()).thenReturn(List.of());

        mockMvc.perform(get("/api/facilities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        verify(facilityService, times(1)).getAllFacilities();
    }

    @Test
    void getFacilityCountByProvinceAndFacilityType() throws Exception {
        when(facilityService.getFacilityCountByProvince("ON", "School")).thenReturn(12L);

        mockMvc.perform(get("/api/facilities/count")
                .param("province", "ON")
                .param("facilityType", "School"))
                .andExpect(status().isOk())
                .andExpect(content().string("12"));

        verify(facilityService, times(1)).getFacilityCountByProvince("ON", "School");
    }

    @Test
    void getFacilityCountByProvinceAndFacilityTypeReturnsZero() throws Exception {
        when(facilityService.getFacilityCountByProvince("NU", "University")).thenReturn(0L);

        mockMvc.perform(get("/api/facilities/count")
                .param("province", "NU")
                .param("facilityType", "University"))
                .andExpect(status().isOk())
                .andExpect(content().string("0"));

        verify(facilityService, times(1)).getFacilityCountByProvince("NU", "University");
    }

    @Test
    void getFacilityCountByProvinceMissingProvinceReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/facilities/count")
                .param("facilityType", "School"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getFacilityCountByProvinceMissingFacilityTypeReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/facilities/count")
                .param("province", "ON"))
                .andExpect(status().isBadRequest());
    }
}