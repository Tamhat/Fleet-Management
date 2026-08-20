## ACTORS / USERS

1. Fleet Owner / Company
2. Fleet Manager
3. Dispatcher
4. Admin / System Admin
5. Driver
6. Maintenance Technician
7. Vendor / Service Provider
8. Compliance Officer
9. Safety Officer
10. Accountant / Finance Team
11. Insurance Provider
12. Fuel Station Partner

## OBJECTS

1. Fleet / VehicleGroup
2. Vehicle
3. Driver
4. DriverLicense / Certification
5. Trip / Journey
6. TripAssignment
7. Route
8. TelematicsEvent / GPSLog
9. Geofence
10. MaintenanceSchedule / PPM
11. WorkOrder / ServiceRequest
12. ServiceHistoryLog
13. Vendor / Garage
14. FuelLog / FuelTransaction
15. FuelCard
16. ComplianceDocument
17. VehicleInspection
18. IncidentReport / AccidentReport
19. TrafficViolation
20. Expense
21. InsurancePolicy
22. Alert / Notification
23. Document


## ACTORS / USERS

**Management Side:**
1. **Fleet Owner / Company** — fleet er overall owner
2. **Fleet Manager** — day-to-day fleet operations manage kore
3. **Dispatcher** — trip assign kore, route plan kore
4. **Admin (System Admin)**

**Operational Side:**
5. **Driver** — vehicle chalay, trip execute kore
6. **Maintenance Technician** — repair/service kore
7. **Vendor / Service Provider** — external garage/service center

**Compliance & Safety:**
8. **Compliance Officer** — license, permit, inspection track kore
9. **Safety Officer** — incident/accident investigate kore

**Financial:**
10. **Accountant / Finance Team** — fuel cost, maintenance cost, expense track
11. **Insurance Provider**

**Supporting:**
12. **Fuel Station Partner** (external, fuel card integration)

---

## OBJECTS

**Fleet Structure:**
1. **Fleet / VehicleGroup** — category grouping (e.g., "Delivery Vans", "Executive Cars")
2. **Vehicle** — physical vehicle master record
3. **Driver** (User-linked profile)
4. **DriverLicense / Certification**

**Trip & Operations:**
5. **Trip / Journey** — single trip record
6. **TripAssignment** — driver-vehicle-trip binding
7. **Route**
8. **TelematicsEvent / GPS Log** — real-time location/speed/behavior data
9. **Geofence** — virtual boundary alert zone

**Maintenance:**
10. **MaintenanceSchedule (PPM)** — preventive maintenance plan
11. **WorkOrder / Service Request**
12. **ServiceHistory Log**
13. **Vendor / Garage**

**Fuel:**
14. **FuelLog / FuelTransaction**
15. **FuelCard**

**Compliance & Safety:**
16. **ComplianceDocument** — registration, insurance, permit, fitness certificate
17. **VehicleInspection** — periodic safety/compliance check
18. **IncidentReport / Accident Report**
19. **TrafficViolation** — fine/ticket record

**Financial:**
20. **Expense** — aggregated cost record (fuel+maintenance+toll+fine)
21. **Insurance Policy**

**Communication:**
22. **Alert / Notification**
23. **Document**

---

## 🗺️ High-Level Structural Relationship

```
Fleet/VehicleGroup (1) ──── (N) Vehicle
                               │
                               ├── (N) ComplianceDocument
                               ├── (1) MaintenanceSchedule ──── (N) WorkOrder
                               ├── (N) FuelLog
                               ├── (N) TripAssignment
                               ├── (N) VehicleInspection
                               ├── (N) IncidentReport
                               └── (1) InsurancePolicy

Driver (1) ──── (1) DriverLicense
   │
   ├── (N) TripAssignment ──── (1) Trip ──── (N) TelematicsEvent
   ├── (N) IncidentReport (as driver)
   └── (N) TrafficViolation
```

---
