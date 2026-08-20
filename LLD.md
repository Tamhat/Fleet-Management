═══════════════════════════════════════════
              FLEET / VEHICLE GROUP
═══════════════════════════════════════════

**ATTRIBUTES**
```
fleetGroupId
groupName (Delivery Vans / Executive Cars / Heavy Trucks)
ownerId
totalVehicles (derived)
region
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               Vehicle
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
1 : 1               Fleet Owner
1 : N               Fleet Manager (assigned)
```

**ACTIONS**
```
createFleetGroup()      → Fleet Owner, Admin
assignFleetManager()         → Fleet Owner
```

**BUSINESS RULES**
```
Vehicle grouping used for policy application (e.g., maintenance frequency differs per group type)
```

═══════════════════════════════════════════
                  VEHICLE
═══════════════════════════════════════════

**ATTRIBUTES**
```
vehicleId
fleetGroupId
make, model, year
registrationNumber, VIN (chassis number)
vehicleType (Van/Truck/Car/Bike)
fuelType
odometerReading
status (Active/InMaintenance/OutOfService/Retired)
purchaseDate
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               FleetGroup
1 : N               TripAssignment
1 : N               ComplianceDocument
1 : 1               MaintenanceSchedule
1 : N               WorkOrder
1 : N               FuelLog
1 : N               VehicleInspection
1 : N               IncidentReport
1 : 1               InsurancePolicy
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Fleet Manager (oversees)
1 : N               Driver (assigned over time, historical)
```

**ACTIONS**
```
registerVehicle()          → Fleet Manager, Admin
updateOdometer()               → Driver, System (telematics auto)
markOutOfService()                 → Fleet Manager
retireVehicle()                        → Fleet Owner, Admin
```

**STATE**
```
Active → InMaintenance → Active
Active → OutOfService → Active/Retired
```

**STATE TRANSITIONS**
```
Active → scheduleMaintenance → InMaintenance
InMaintenance → maintenanceComplete → Active
Active → reportIssue(Critical) → OutOfService
Active/OutOfService → retireVehicle → Retired
```

**BUSINESS RULES**
```
VIN unique across entire fleet
Vehicle with expired ComplianceDocument (registration/insurance) auto-blocked from new TripAssignment
odometerReading append-only increasing value (integrity check)
```

═══════════════════════════════════════════
                   DRIVER
═══════════════════════════════════════════

**ATTRIBUTES**
```
driverId (linked to User)
name, phone
employeeId
joinDate
status (Active/OnLeave/Suspended/Terminated)
safetyScore (derived from telematics/incidents)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               DriverLicense
1 : N               TripAssignment
1 : N               IncidentReport
1 : N               TrafficViolation
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Fleet Manager, Dispatcher
```

**ACTIONS**
```
registerDriver()          → Fleet Manager, Admin
suspendDriver()               → Fleet Manager, Safety Officer
reinstateDriver()                 → Fleet Manager
```

**STATE**
```
Active → OnLeave → Active
Active → Suspended → Active/Terminated
```

**BUSINESS RULES**
```
Driver cannot be assigned Trip if DriverLicense expired or status ≠ Active
Repeated safety violations → auto-flag for Suspended review
```

═══════════════════════════════════════════
          DRIVER LICENSE / CERTIFICATION
═══════════════════════════════════════════

**ATTRIBUTES**
```
licenseId
driverId
licenseNumber, licenseClass (e.g., Heavy Vehicle, Light Vehicle)
issuedDate, expiryDate
verificationStatus (Verified/Pending/Expired)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Driver
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Compliance Officer (verifies)
```

**ACTIONS**
```
uploadLicense()          → Driver, Fleet Manager
verifyLicense()               → Compliance Officer
renewLicense()                    → Driver
```

**STATE / TRANSITIONS**
```
Pending → verifyLicense → Verified
Verified → [expiryDate passed] → Expired
Expired → renewLicense → Pending
```

**BUSINESS RULES**
```
licenseClass must match Vehicle.vehicleType requirement (e.g., Heavy license for Truck)
Expiry within 30 days → auto-Notification to Driver + Fleet Manager
```

═══════════════════════════════════════════
              TRIP / JOURNEY
═══════════════════════════════════════════

**ATTRIBUTES**
```
tripId
originLocation, destinationLocation
plannedStartTime, plannedEndTime
actualStartTime, actualEndTime
purpose (Delivery/PassengerTransport/Internal)
distanceCovered
status (Planned/InProgress/Completed/Cancelled)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               TripAssignment
N : 1               Route (nullable, pre-planned)
1 : N               TelematicsEvent
```

**ACTIONS**
```
createTrip()          → Dispatcher, Fleet Manager
startTrip()               → Driver
endTrip()                     → Driver
cancelTrip()                      → Dispatcher
```

**STATE**
```
Planned → InProgress → Completed
Planned → Cancelled
```

**STATE TRANSITIONS**
```
Planned → startTrip → InProgress
InProgress → endTrip → Completed
Planned → cancelTrip → Cancelled
```

**BUSINESS RULES**
```
Trip completion auto-updates Vehicle.odometerReading
distanceCovered auto-calculated from TelematicsEvent GPS points
```

═══════════════════════════════════════════
               TRIP ASSIGNMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
assignmentId
tripId, vehicleId, driverId
assignedAt
assignedBy (dispatcherId)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Trip
N : 1               Vehicle
N : 1               Driver
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Dispatcher (assigns)
```

**ACTIONS**
```
assignTrip()      → Dispatcher
reassignTrip()         → Dispatcher (vehicle breakdown/driver unavailable)
```

**BUSINESS RULES**
```
No overlapping TripAssignment for same Vehicle or Driver (double-booking prevention)
Only Active status Vehicle + Driver eligible for assignment
```

═══════════════════════════════════════════
                   ROUTE
═══════════════════════════════════════════

**ATTRIBUTES**
```
routeId
routeName
waypoints[] (ordered lat/long list)
estimatedDistance
estimatedDuration
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               Trip
```

**ACTIONS**
```
createRoute()          → Dispatcher, Fleet Manager
optimizeRoute()             → System (auto, traffic-based)
```

**BUSINESS RULES**
```
Predefined route used for recurring trips (e.g., daily delivery route)
```

═══════════════════════════════════════════
         TELEMATICS EVENT / GPS LOG
═══════════════════════════════════════════

**ATTRIBUTES**
```
eventId
vehicleId, tripId (nullable)
timestamp
latitude, longitude
speed
eventType (Normal/HarshBraking/HarshAcceleration/Idling/Speeding)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               Trip (nullable)
1 : 1               Geofence (nullable, if breach)
```

**ACTIONS**
```
recordTelemetry()      → System (auto, IoT device stream)
flagUnsafeBehavior()        → System (auto, threshold-based)
```

**BUSINESS RULES**
```
High-frequency time-series data — continuous stream, not manual entry
Speeding/HarshBraking events aggregate into Driver.safetyScore calculation
Geofence breach auto-triggers Alert to Fleet Manager
```

═══════════════════════════════════════════
                 GEOFENCE
═══════════════════════════════════════════

**ATTRIBUTES**
```
geofenceId
geofenceName
boundaryCoordinates (polygon)
alertType (EntryAlert/ExitAlert)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               TelematicsEvent (breach events)
```

**ACTIONS**
```
createGeofence()      → Fleet Manager
```

**BUSINESS RULES**
```
Used for unauthorized zone entry alerts, or delivery zone confirmation
```

═══════════════════════════════════════════
        MAINTENANCE SCHEDULE (PPM)
═══════════════════════════════════════════

**ATTRIBUTES**
```
scheduleId
vehicleId
maintenanceType (Preventive)
triggerType (Mileage-based/Time-based)
intervalValue (e.g., every 10,000 km or 6 months)
nextDueOdometer / nextDueDate
lastServicedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Vehicle
1 : N               WorkOrder (auto-generated per cycle)
```

**ACTIONS**
```
createSchedule()      → Fleet Manager
triggerScheduledWorkOrder()  → System (auto, mileage or date threshold)
```

**BUSINESS RULES**
```
System checks both odometerReading AND date — whichever threshold hits first triggers WorkOrder
```

═══════════════════════════════════════════
         WORK ORDER / SERVICE REQUEST
═══════════════════════════════════════════

**ATTRIBUTES**
```
workOrderId
vehicleId
issueDescription
priority (Routine/Urgent/Critical)
status (Open/Assigned/InProgress/Completed/Cancelled)
createdAt, completedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               Vendor/Garage (nullable, if outsourced)
1 : 1               ServiceHistory (on completion)
1 : 1               Expense
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Maintenance Technician (in-house)
N : 1               Fleet Manager (assigns)
```

**ACTIONS**
```
raiseWorkOrder()          → Driver, Fleet Manager, System (auto from schedule)
assignTechnician()             → Fleet Manager
completeWorkOrder()                → Technician, Vendor
```

**STATE**
```
Open → Assigned → InProgress → Completed
Open/Assigned → Cancelled
```

**STATE TRANSITIONS**
```
Open → assignTechnician → Assigned
Assigned → startWork → InProgress
InProgress → completeWork → Completed
```

**BUSINESS RULES**
```
Critical priority → Vehicle.status auto-set to OutOfService until Completed
Completion generates ServiceHistory + Expense entries, updates Vehicle back to Active
```

═══════════════════════════════════════════
             SERVICE HISTORY LOG
═══════════════════════════════════════════

**ATTRIBUTES**
```
logId
vehicleId, workOrderId
serviceDate
workPerformed
partsReplaced[]
odometerAtService
cost
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               WorkOrder
```

**ACTIONS**
```
logServiceEntry()      → System (auto, on WorkOrder completion)
```

**BUSINESS RULES**
```
Append-only — full audit trail of vehicle maintenance history (resale value, warranty tracking)
```

═══════════════════════════════════════════
             VENDOR / GARAGE
═══════════════════════════════════════════

**ATTRIBUTES**
```
vendorId
garageName
serviceCategory (General/Electrical/BodyShop)
contactInfo
rating
isVerified
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               WorkOrder
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Fleet Manager (onboards)
```

**ACTIONS**
```
onboardVendor()      → Fleet Manager, Admin
rateVendor()               → Fleet Manager (post service)
```

**BUSINESS RULES**
```
Unverified vendor cannot receive Critical priority WorkOrder assignment
```

═══════════════════════════════════════════
           FUEL LOG / FUEL TRANSACTION
═══════════════════════════════════════════

**ATTRIBUTES**
```
fuelLogId
vehicleId, driverId
fuelStationLocation
quantityFilled (liters)
costPerUnit, totalCost
odometerAtFillUp
timestamp
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               Driver
N : 1               FuelCard (nullable)
1 : 1               Expense
```

**ACTIONS**
```
recordFuelFillUp()      → Driver, FuelCard System (auto)
```

**BUSINESS RULES**
```
Fuel efficiency (km/liter) auto-calculated from consecutive FuelLog odometer readings
Unusual consumption pattern (theft/leak indicator) auto-flags Alert to Fleet Manager
```

═══════════════════════════════════════════
                FUEL CARD
═══════════════════════════════════════════

**ATTRIBUTES**
```
cardId
vehicleId/driverId
cardNumber
monthlyLimit
status (Active/Blocked/Expired)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : N               FuelLog
```

**ACTIONS**
```
issueFuelCard()      → Fleet Manager, Accountant
blockCard()               → Fleet Manager (misuse detected)
```

**BUSINESS RULES**
```
Transaction blocked if exceeds monthlyLimit (fraud/cost-control)
```

═══════════════════════════════════════════
            COMPLIANCE DOCUMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
documentId
vehicleId
documentType (Registration/Insurance/FitnessCertificate/Permit)
issuedDate, expiryDate
fileUrl
status (Valid/ExpiringSoon/Expired)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Compliance Officer
```

**ACTIONS**
```
uploadDocument()      → Fleet Manager, Compliance Officer
renewDocument()            → Compliance Officer
```

**STATE / TRANSITIONS**
```
Valid → [30 days before expiry] → ExpiringSoon → renewDocument → Valid
ExpiringSoon → [expiryDate passed] → Expired
```

**BUSINESS RULES**
```
Expired document → Vehicle auto-blocked from new TripAssignment (legal compliance gate)
ExpiringSoon triggers auto-Notification to Compliance Officer + Fleet Manager
```

═══════════════════════════════════════════
              VEHICLE INSPECTION
═══════════════════════════════════════════

**ATTRIBUTES**
```
inspectionId
vehicleId
inspectorId
inspectionType (Routine/PreTrip/PostAccident)
checklistData (JSON)
result (Pass/Fail/ConditionalPass)
inspectionDate
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
1 : N               WorkOrder (if Fail, generates remediation)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Compliance Officer, Driver (pre-trip)
```

**ACTIONS**
```
conductInspection()      → Compliance Officer, Driver
recordResult()                → Inspector
```

**BUSINESS RULES**
```
Fail result → Vehicle.status auto-set OutOfService, auto-generates WorkOrder
Pre-trip inspection recommended before every Trip.startTrip() for safety-critical fleets
```

═══════════════════════════════════════════
       INCIDENT REPORT / ACCIDENT REPORT
═══════════════════════════════════════════

**ATTRIBUTES**
```
incidentId
vehicleId, driverId, tripId (nullable)
incidentType (Accident/Breakdown/Theft/Damage)
severity (Minor/Major/Critical)
description
location
occurredAt
status (Reported/UnderInvestigation/Resolved)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               Driver
N : 1               Trip (nullable)
1 : 1               WorkOrder (if repair needed)
1 : 1               InsurancePolicy (claim link)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Driver (reporter)
N : 1               Safety Officer (investigates)
```

**ACTIONS**
```
reportIncident()      → Driver, Fleet Manager
investigateIncident()      → Safety Officer
resolveIncident()              → Safety Officer, Fleet Manager
```

**STATE / TRANSITIONS**
```
Reported → UnderInvestigation → Resolved
```

**BUSINESS RULES**
```
Critical severity → immediate Notification to Fleet Owner + Insurance Provider
Investigation outcome affects Driver.safetyScore
```

═══════════════════════════════════════════
              TRAFFIC VIOLATION
═══════════════════════════════════════════

**ATTRIBUTES**
```
violationId
vehicleId, driverId
violationType (Speeding/RedLight/ParkingFine)
fineAmount
issuedDate
status (Pending/Paid/Disputed)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               Driver
1 : 1               Expense
```

**ACTIONS**
```
recordViolation()      → Fleet Manager, System (auto, integration with traffic authority)
payFine()                   → Accountant
disputeFine()                   → Fleet Manager
```

**BUSINESS RULES**
```
Repeated violations feed into Driver.safetyScore, may trigger Suspended review
```

═══════════════════════════════════════════
                  EXPENSE
═══════════════════════════════════════════

**ATTRIBUTES**
```
expenseId
vehicleId
category (Fuel/Maintenance/Toll/Fine/Insurance)
amount
expenseDate
referenceId (fuelLogId/workOrderId/violationId — polymorphic)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle
N : 1               FuelLog / WorkOrder / TrafficViolation (polymorphic)
```

**RELATIONSHIPS — ACTOR / USER**
```
CARDINALITY        ACTOR / USER
N : 1               Accountant
```

**ACTIONS**
```
recordExpense()      → System (auto, from source events)
approveExpense()          → Fleet Manager (threshold-based)
```

**BUSINESS RULES**
```
Aggregates all vehicle-related costs — enables total-cost-of-ownership (TCO) reporting per vehicle
Expense above threshold requires Fleet Owner approval
```

═══════════════════════════════════════════
              INSURANCE POLICY
═══════════════════════════════════════════

**ATTRIBUTES**
```
policyId
vehicleId
insuranceProvider
policyNumber
coverageAmount
validFrom, validTo
status (Active/Expired/Claimed)
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
1 : 1               Vehicle
1 : N               IncidentReport (claims)
```

**ACTIONS**
```
purchasePolicy()      → Fleet Manager
fileClaim()                → Fleet Manager (from IncidentReport)
renewPolicy()                  → Fleet Manager
```

**BUSINESS RULES**
```
Expired policy blocks Vehicle from active TripAssignment (legal/compliance gate)
```

═══════════════════════════════════════════
             ALERT / NOTIFICATION
═══════════════════════════════════════════

**ATTRIBUTES**
```
notificationId, userId
type, title, message
referenceId, isRead, createdAt
```

**BUSINESS RULES**
```
Triggers: document-expiring, maintenance-due, geofence-breach, harsh-driving-detected, 
fuel-anomaly, incident-reported, fine-issued
Critical alerts (accident, geofence breach, critical WorkOrder) bypass normal queue — immediate push
```

═══════════════════════════════════════════
                 DOCUMENT
═══════════════════════════════════════════

**ATTRIBUTES**
```
documentId
referenceId (vehicleId/driverId/incidentId)
referenceType
documentType (RegistrationCopy/InsuranceCopy/AccidentPhoto/InspectionReport)
fileUrl
uploadedAt
```

**RELATIONSHIPS — OBJECT**
```
CARDINALITY        OBJECT
N : 1               Vehicle / Driver / IncidentReport (polymorphic)
```

**BUSINESS RULES**
```
Accident-related photos mandatory for insurance claim processing
```

---
