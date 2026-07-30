-- Seed customers to match in-memory CustomerRepository (IDs 1, 2, 3)
INSERT IGNORE INTO customer (id, name, account_number, registered_country)
VALUES
    (1, 'Rahul Sharma', 'ACC1001', 'India'),
    (2, 'Priya Verma',  'ACC1002', 'India'),
    (3, 'John Smith',   'ACC1003', 'USA'),
    (59381, 'Sample Customer USA', 'ACC59381', 'USA'),
    (78124, 'Sample Customer UK', 'ACC78124', 'UK'),
    (42679, 'Sample Customer Germany', 'ACC42679', 'Germany');

