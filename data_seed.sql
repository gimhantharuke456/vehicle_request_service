INSERT INTO cab_companies (id, name, registration_no, address, contact_person, email, remarks, license_status, active, created_at, updated_at)
VALUES (1, 'City Cabs', 'REG001', '123 Main St, Colombo', 'John Doe', 'contact@citycabs.com', 'Reliable service', 'VALID', true, NOW(), NOW())
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO cab_company_phone_numbers (company_id, phone_number) VALUES (1, '0112345678')
ON DUPLICATE KEY UPDATE phone_number=phone_number;

INSERT INTO cab_company_phone_numbers (company_id, phone_number) VALUES (1, '0771234567')
ON DUPLICATE KEY UPDATE phone_number=phone_number;

INSERT INTO cab_companies (id, name, registration_no, address, contact_person, email, remarks, license_status, active, created_at, updated_at)
VALUES (2, 'Uber Lanka', 'REG002', '456 Galle Rd, Colombo', 'Jane Smith', 'support@uberlanka.com', 'International standard', 'VALID', true, NOW(), NOW())
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO cab_company_phone_numbers (company_id, phone_number) VALUES (2, '0119876543')
ON DUPLICATE KEY UPDATE phone_number=phone_number;

INSERT INTO cab_companies (id, name, registration_no, address, contact_person, email, remarks, license_status, active, created_at, updated_at)
VALUES (3, 'PickMe', 'REG003', '789 High Level Rd, Nugegoda', 'Kamal Perera', 'info@pickme.lk', 'Local favorite', 'VALID', true, NOW(), NOW())
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO cab_company_phone_numbers (company_id, phone_number) VALUES (3, '1331')
ON DUPLICATE KEY UPDATE phone_number=phone_number;
