# Vehicle Request Service API Documentation

## Base URL
```
http://localhost:8085/api
```

---

## Vehicle Requests API

### 1. Create Vehicle Request

**Endpoint:** `POST /vehicle-requests`

**Description:** Create a new vehicle request for a specific cab company.

**Request Body:**
```json
{
  "vehicleType": "SUV",
  "status": "PENDING",
  "needDate": "2025-12-10T10:00:00",
  "numberOfDays": 3,
  "withDriver": true,
  "contactEmail": "customer@example.com",
  "contactNumber": "0771234567",
  "additionalNote": "Need a spacious vehicle for family trip",
  "companyId": 1
}
```

**Request Fields:**
| Field | Type | Required | Description |
|-------|------|----------|-------------|
| vehicleType | String | Yes | Type of vehicle needed (e.g., SUV, Sedan, Van) |
| status | String | Yes | Request status (e.g., PENDING, APPROVED, REJECTED) |
| needDate | DateTime | Yes | Date and time when vehicle is needed (ISO 8601 format) |
| numberOfDays | Integer | Yes | Number of days the vehicle is needed |
| withDriver | Boolean | Yes | Whether a driver is required |
| contactEmail | String | Yes | Contact email for the request |
| contactNumber | String | Yes | Contact phone number |
| additionalNote | String | No | Any additional notes or requirements |
| companyId | Long | Yes | ID of the cab company to handle the request |

**Success Response:**
- **Status Code:** `201 Created`
```json
{
  "id": 1,
  "vehicleType": "SUV",
  "status": "PENDING",
  "needDate": "2025-12-10T10:00:00",
  "numberOfDays": 3,
  "withDriver": true,
  "contactEmail": "customer@example.com",
  "contactNumber": "0771234567",
  "additionalNote": "Need a spacious vehicle for family trip",
  "cabCompany": {
    "id": 1,
    "name": "City Cabs",
    "registrationNo": "REG001",
    "address": "123 Main St, Colombo",
    "contactPerson": "John Doe",
    "phoneNumbers": ["0112345678", "0771234567"],
    "email": "contact@citycabs.com",
    "remarks": "Reliable service",
    "licenseStatus": "VALID",
    "active": true,
    "createdAt": "2025-12-03T07:00:00",
    "updatedAt": "2025-12-03T07:00:00"
  },
  "createdAt": "2025-12-03T07:52:00",
  "updatedAt": "2025-12-03T07:52:00"
}
```

**Error Responses:**
- **Status Code:** `400 Bad Request`
```json
{
  "error": "Cab company not found with id: 999"
}
```

- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "An unexpected error occurred",
  "message": "Database connection failed"
}
```

---

### 2. Get All Vehicle Requests

**Endpoint:** `GET /vehicle-requests`

**Description:** Retrieve all vehicle requests with their associated cab company information.

**Success Response:**
- **Status Code:** `200 OK`
```json
[
  {
    "id": 1,
    "vehicleType": "SUV",
    "status": "PENDING",
    "needDate": "2025-12-10T10:00:00",
    "numberOfDays": 3,
    "withDriver": true,
    "contactEmail": "customer@example.com",
    "contactNumber": "0771234567",
    "additionalNote": "Need a spacious vehicle for family trip",
    "cabCompany": {
      "id": 1,
      "name": "City Cabs",
      "registrationNo": "REG001",
      "address": "123 Main St, Colombo",
      "contactPerson": "John Doe",
      "phoneNumbers": ["0112345678", "0771234567"],
      "email": "contact@citycabs.com",
      "remarks": "Reliable service",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-03T07:52:00",
    "updatedAt": "2025-12-03T07:52:00"
  },
  {
    "id": 2,
    "vehicleType": "Sedan",
    "status": "APPROVED",
    "needDate": "2025-12-15T14:00:00",
    "numberOfDays": 1,
    "withDriver": false,
    "contactEmail": "another@example.com",
    "contactNumber": "0779876543",
    "additionalNote": null,
    "cabCompany": {
      "id": 2,
      "name": "Uber Lanka",
      "registrationNo": "REG002",
      "address": "456 Galle Rd, Colombo",
      "contactPerson": "Jane Smith",
      "phoneNumbers": ["0119876543"],
      "email": "support@uberlanka.com",
      "remarks": "International standard",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-03T07:45:00",
    "updatedAt": "2025-12-03T07:50:00"
  }
]
```

**Error Responses:**
- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "Failed to retrieve vehicle requests",
  "message": "Database connection failed"
}
```

---

### 3. Get Vehicle Request by ID

**Endpoint:** `GET /vehicle-requests/{id}`

**Description:** Retrieve a specific vehicle request by its ID with associated cab company information.

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | The ID of the vehicle request |

**Example:** `GET /vehicle-requests/1`

**Success Response:**
- **Status Code:** `200 OK`
```json
{
  "id": 1,
  "vehicleType": "SUV",
  "status": "PENDING",
  "needDate": "2025-12-10T10:00:00",
  "numberOfDays": 3,
  "withDriver": true,
  "contactEmail": "customer@example.com",
  "contactNumber": "0771234567",
  "additionalNote": "Need a spacious vehicle for family trip",
  "cabCompany": {
    "id": 1,
    "name": "City Cabs",
    "registrationNo": "REG001",
    "address": "123 Main St, Colombo",
    "contactPerson": "John Doe",
    "phoneNumbers": ["0112345678", "0771234567"],
    "email": "contact@citycabs.com",
    "remarks": "Reliable service",
    "licenseStatus": "VALID",
    "active": true,
    "createdAt": "2025-12-03T07:00:00",
    "updatedAt": "2025-12-03T07:00:00"
  },
  "createdAt": "2025-12-03T07:52:00",
  "updatedAt": "2025-12-03T07:52:00"
}
```

**Error Responses:**
- **Status Code:** `404 Not Found`
```json
{
  "error": "Vehicle request not found with id: 999"
}
```

- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "An unexpected error occurred",
  "message": "Database connection failed"
}
```

---

### 4. Update Vehicle Request

**Endpoint:** `PUT /vehicle-requests/{id}`

**Description:** Update an existing vehicle request. All fields are optional - only provided fields will be updated.

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| id | Long | The ID of the vehicle request to update |

**Request Body (all fields optional):**
```json
{
  "vehicleType": "Van",
  "status": "APPROVED",
  "needDate": "2025-12-12T10:00:00",
  "numberOfDays": 5,
  "withDriver": false,
  "contactEmail": "newemail@example.com",
  "contactNumber": "0771111111",
  "additionalNote": "Updated requirements",
  "companyId": 2
}
```

**Request Fields:**
| Field | Type | Required | Description |
|-------|------|----------|-------------|
| vehicleType | String | No | Type of vehicle needed |
| status | String | No | Request status |
| needDate | DateTime | No | Date and time when vehicle is needed |
| numberOfDays | Integer | No | Number of days the vehicle is needed |
| withDriver | Boolean | No | Whether a driver is required |
| contactEmail | String | No | Contact email for the request |
| contactNumber | String | No | Contact phone number |
| additionalNote | String | No | Any additional notes or requirements |
| companyId | Long | No | ID of the cab company to handle the request |

**Example - Partial Update (only status):**
```json
{
  "status": "APPROVED"
}
```

**Success Response:**
- **Status Code:** `200 OK`
```json
{
  "id": 1,
  "vehicleType": "Van",
  "status": "APPROVED",
  "needDate": "2025-12-12T10:00:00",
  "numberOfDays": 5,
  "withDriver": false,
  "contactEmail": "newemail@example.com",
  "contactNumber": "0771111111",
  "additionalNote": "Updated requirements",
  "cabCompany": {
    "id": 2,
    "name": "Uber Lanka",
    "registrationNo": "REG002",
    "address": "456 Galle Rd, Colombo",
    "contactPerson": "Jane Smith",
    "phoneNumbers": ["0119876543"],
    "email": "support@uberlanka.com",
    "remarks": "International standard",
    "licenseStatus": "VALID",
    "active": true,
    "createdAt": "2025-12-03T07:00:00",
    "updatedAt": "2025-12-03T07:00:00"
  },
  "createdAt": "2025-12-03T07:52:00",
  "updatedAt": "2025-12-03T08:00:00"
}
```

**Error Responses:**
- **Status Code:** `404 Not Found`
```json
{
  "error": "Vehicle request not found with id: 999"
}
```

- **Status Code:** `404 Not Found` (when updating with invalid company)
```json
{
  "error": "Cab company not found with id: 999"
}
```

- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "An unexpected error occurred",
  "message": "Database connection failed"
}
```

---

### 5. Get Vehicle Requests by Company ID

**Endpoint:** `GET /vehicle-requests/company/{companyId}`

**Description:** Retrieve all vehicle requests for a specific cab company.

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| companyId | Long | The ID of the cab company |

**Example:** `GET /vehicle-requests/company/1`

**Success Response:**
- **Status Code:** `200 OK`
```json
[
  {
    "id": 1,
    "vehicleType": "SUV",
    "status": "PENDING",
    "needDate": "2025-12-10T10:00:00",
    "numberOfDays": 3,
    "withDriver": true,
    "contactEmail": "customer@example.com",
    "contactNumber": "0771234567",
    "additionalNote": "Need a spacious vehicle for family trip",
    "cabCompany": {
      "id": 1,
      "name": "City Cabs",
      "registrationNo": "REG001",
      "address": "123 Main St, Colombo",
      "contactPerson": "John Doe",
      "phoneNumbers": ["0112345678", "0771234567"],
      "email": "contact@citycabs.com",
      "remarks": "Reliable service",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-03T07:52:00",
    "updatedAt": "2025-12-03T07:52:00"
  },
  {
    "id": 3,
    "vehicleType": "Van",
    "status": "APPROVED",
    "needDate": "2025-12-20T09:00:00",
    "numberOfDays": 7,
    "withDriver": true,
    "contactEmail": "group@example.com",
    "contactNumber": "0775555555",
    "additionalNote": "Group tour",
    "cabCompany": {
      "id": 1,
      "name": "City Cabs",
      "registrationNo": "REG001",
      "address": "123 Main St, Colombo",
      "contactPerson": "John Doe",
      "phoneNumbers": ["0112345678", "0771234567"],
      "email": "contact@citycabs.com",
      "remarks": "Reliable service",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-03T08:00:00",
    "updatedAt": "2025-12-03T08:05:00"
  }
]
```

**Error Responses:**
- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "Failed to retrieve vehicle requests for company",
  "message": "Database connection failed"
}
```

---

### 6. Get Vehicle Requests by Contact Email

**Endpoint:** `GET /vehicle-requests/email/{contactEmail}`

**Description:** Retrieve all vehicle requests associated with a specific contact email address.

**Path Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| contactEmail | String | The contact email address |

**Example:** `GET /vehicle-requests/email/customer@example.com`

**Success Response:**
- **Status Code:** `200 OK`
```json
[
  {
    "id": 1,
    "vehicleType": "SUV",
    "status": "PENDING",
    "needDate": "2025-12-10T10:00:00",
    "numberOfDays": 3,
    "withDriver": true,
    "contactEmail": "customer@example.com",
    "contactNumber": "0771234567",
    "additionalNote": "Need a spacious vehicle for family trip",
    "cabCompany": {
      "id": 1,
      "name": "City Cabs",
      "registrationNo": "REG001",
      "address": "123 Main St, Colombo",
      "contactPerson": "John Doe",
      "phoneNumbers": ["0112345678", "0771234567"],
      "email": "contact@citycabs.com",
      "remarks": "Reliable service",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-03T07:52:00",
    "updatedAt": "2025-12-03T07:52:00"
  },
  {
    "id": 5,
    "vehicleType": "Sedan",
    "status": "COMPLETED",
    "needDate": "2025-12-05T14:00:00",
    "numberOfDays": 2,
    "withDriver": false,
    "contactEmail": "customer@example.com",
    "contactNumber": "0771234567",
    "additionalNote": null,
    "cabCompany": {
      "id": 3,
      "name": "PickMe",
      "registrationNo": "REG003",
      "address": "789 High Level Rd, Nugegoda",
      "contactPerson": "Kamal Perera",
      "phoneNumbers": ["1331"],
      "email": "info@pickme.lk",
      "remarks": "Local favorite",
      "licenseStatus": "VALID",
      "active": true,
      "createdAt": "2025-12-03T07:00:00",
      "updatedAt": "2025-12-03T07:00:00"
    },
    "createdAt": "2025-12-02T10:00:00",
    "updatedAt": "2025-12-03T08:00:00"
  }
]
```

**Error Responses:**
- **Status Code:** `500 Internal Server Error`
```json
{
  "error": "Failed to retrieve vehicle requests by email",
  "message": "Database connection failed"
}
```

---

## Common Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Request successful |
| 201 Created | Resource created successfully |
| 400 Bad Request | Invalid request data or business logic error |
| 404 Not Found | Requested resource not found |
| 500 Internal Server Error | Unexpected server error |

---

## Data Models

### VehicleRequest
```json
{
  "id": "Long",
  "vehicleType": "String",
  "status": "String",
  "needDate": "DateTime (ISO 8601)",
  "numberOfDays": "Integer",
  "withDriver": "Boolean",
  "contactEmail": "String",
  "contactNumber": "String",
  "additionalNote": "String (nullable)",
  "cabCompany": "CabCompany object",
  "createdAt": "DateTime (ISO 8601)",
  "updatedAt": "DateTime (ISO 8601)"
}
```

### CabCompany (nested in VehicleRequest)
```json
{
  "id": "Long",
  "name": "String",
  "registrationNo": "String",
  "address": "String",
  "contactPerson": "String",
  "phoneNumbers": "Array of Strings",
  "email": "String",
  "remarks": "String",
  "licenseStatus": "String",
  "active": "Boolean",
  "createdAt": "DateTime (ISO 8601)",
  "updatedAt": "DateTime (ISO 8601)"
}
```

---

## Example Usage with cURL

### Create a Vehicle Request
```bash
curl -X POST http://localhost:8085/api/vehicle-requests \
  -H "Content-Type: application/json" \
  -d '{
    "vehicleType": "SUV",
    "status": "PENDING",
    "needDate": "2025-12-10T10:00:00",
    "numberOfDays": 3,
    "withDriver": true,
    "contactEmail": "customer@example.com",
    "contactNumber": "0771234567",
    "additionalNote": "Need a spacious vehicle for family trip",
    "companyId": 1
  }'
```

### Get All Vehicle Requests
```bash
curl -X GET http://localhost:8085/api/vehicle-requests
```

### Get Vehicle Request by ID
```bash
curl -X GET http://localhost:8085/api/vehicle-requests/1
```

### Update Vehicle Request
```bash
curl -X PUT http://localhost:8085/api/vehicle-requests/1 \
  -H "Content-Type: application/json" \
  -d '{
    "status": "APPROVED"
  }'
```

### Get Vehicle Requests by Company ID
```bash
curl -X GET http://localhost:8085/api/vehicle-requests/company/1
```

### Get Vehicle Requests by Contact Email
```bash
curl -X GET http://localhost:8085/api/vehicle-requests/email/customer@example.com
```

---

## Notes

- All datetime fields use ISO 8601 format: `YYYY-MM-DDTHH:mm:ss`
- The `additionalNote` field is optional and can be `null`
- When updating, only include fields you want to change
- The `cabCompany` object is automatically populated in responses based on the `companyId`
- Timestamps (`createdAt`, `updatedAt`) are automatically managed by the system
