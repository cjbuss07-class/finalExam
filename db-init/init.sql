CREATE TABLE IF NOT EXISTS employees (
    employee_id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    department VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS assets (
    asset_id SERIAL PRIMARY KEY,
    asset_name VARCHAR(100) NOT NULL,
    serial_number VARCHAR(100) UNIQUE NOT NULL,
    status VARCHAR(50) DEFAULT 'Available',
    employee_id INT REFERENCES employees(employee_id) ON DELETE SET NULL
);

INSERT INTO employees (first_name, last_name, email, department) VALUES 
('Craig', 'Buss', 'craig.buss@itccloud.com', 'Cybersecurity'),
('Jane', 'Doe', 'jane.doe@itccloud.com', 'IT Operations')
ON CONFLICT (email) DO NOTHING;

INSERT INTO assets (asset_name, serial_number, status, employee_id) VALUES 
('MacBook Pro 16', 'SN-MAC-98765', 'Assigned', 1),
('Dell Latitude', 'SN-DELL-12345', 'Available', NULL)
ON CONFLICT (serial_number) DO NOTHING;