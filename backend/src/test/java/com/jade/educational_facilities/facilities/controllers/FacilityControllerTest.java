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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.jade.educational_facilities.facilities.services.FacilityService;
import com.jade.educational_facilities.facilities.controllers.FacilityController;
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
}