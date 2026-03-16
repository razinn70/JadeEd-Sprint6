# Backend Class Diagram

[Backend source - main branch](https://gitlab.socs.uoguelph.ca/cis3760w26/jade/educational-facilities-landscape/-/tree/main/backend/src/main/java/com/jade/educational_facilities)

```mermaid
classDiagram
  direction TB

  class EducationalFacilitiesApplication {
    +main(args: String[]) void
  }

  class HealthController {
    +health() String
  }

  class FacilityController {
    +getFacilities() List~FacilityMarkerView~
    +getFacilityCountByProvince(province: String, facilityType: String) long
  }

  class FacilityService {
    <<interface>>
    +getAllFacilities() List~FacilityMarkerView~
    +getFacilityCountByProvince(province: String, facilityType: String) long
  }

  class FacilityServiceImpl {
    +getAllFacilities() List~FacilityMarkerView~
    +getFacilityCountByProvince(province: String, facilityType: String) long
  }

  class FacilityDao {
    <<interface>>
    +findAllFacilityMarkers() List~FacilityMarkerView~
    +countFacilitiesByProvince(province: String, facilityType: String) long
  }

  class Facility {
    +getFacilityId() Integer
    +setFacilityId(facilityId: Integer) void
    +getUniqueId() String
    +setUniqueId(uniqueId: String) void
    +getFacilityName() String
    +setFacilityName(facilityName: String) void
    +getLocationId() Integer
    +setLocationId(locationId: Integer) void
    +getFacilityTypeId() Integer
    +setFacilityTypeId(facilityTypeId: Integer) void
  }

  class FacilityMarkerView {
    <<interface>>
    +getUniqueId() String
    +getFacilityName() String
    +getFullAddress() String
    +getFacilityType() String
    +getLatitude() Double
    +getLongitude() Double
  }

  EducationalFacilitiesApplication ..> HealthController : bootstraps
  EducationalFacilitiesApplication ..> FacilityController : bootstraps
  FacilityController --> FacilityService : uses
  FacilityServiceImpl ..|> FacilityService : implements
  FacilityServiceImpl --> FacilityDao : uses
  FacilityDao ..> Facility : manages
  FacilityDao ..> FacilityMarkerView : projects
```

This version matches the current backend code, including the Sprint 6 province-count endpoint in `FacilityController`, `FacilityService`, `FacilityServiceImpl`, and `FacilityDao`.
