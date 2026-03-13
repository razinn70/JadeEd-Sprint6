package com.jade.educational_facilities.facilities.dao;

import com.jade.educational_facilities.facilities.models.Facility;
import com.jade.educational_facilities.facilities.models.FacilityMarkerView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FacilityDao extends JpaRepository<Facility, Integer> {

    @Query(value = """
            SELECT
                f.unique_id AS uniqueId,
                f.facility_name AS facilityName,
                l.full_address AS fullAddress,
                ft.facility_type_name AS facilityType,
                l.latitude AS latitude,
                l.longitude AS longitude
            FROM facilities f
            JOIN locations l ON f.location_id = l.location_id
            JOIN facility_types ft ON f.facility_type_id = ft.facility_type_id
            WHERE l.latitude IS NOT NULL AND l.longitude IS NOT NULL
            """, nativeQuery = true)
    List<FacilityMarkerView> findAllFacilityMarkers();

    @Query(value = """
            SELECT COUNT(*)
            FROM facilities f
            JOIN locations l ON f.location_id = l.location_id
            JOIN facility_types ft ON f.facility_type_id = ft.facility_type_id
            WHERE (LOWER(l.province_code) = LOWER(:province)) AND
                (LOWER(ft.facility_type_name) = LOWER(:facility_type))
            """, nativeQuery = true)
    long countFacilitiesByProvince(@Param("province") String province, @Param("facility_type") String facilityType);
}