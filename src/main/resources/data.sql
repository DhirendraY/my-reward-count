
-- Customers
INSERT INTO customers (id, name) VALUES (1, 'Alice');
INSERT INTO customers (id, name) VALUES (2, 'Bob');
INSERT INTO customers (id, name) VALUES (3, 'Charlie');

-- Purchases for a rolling 3-month window (example)
-- Alice: multiple transactions across months
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (1001, 1, DATE '2024-01-10', 120.00);
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (1002, 1, DATE '2024-01-25', 75.25);
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (1003, 1, DATE '2024-02-05', 55.00);
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (1004, 1, DATE '2024-03-15', 200.00);

-- Bob: transactions including below-threshold and above-threshold
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (2001, 2, DATE '2024-01-12', 40.00); -- 0 points
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (2002, 2, DATE '2024-02-20', 99.99); -- 49 points
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (2003, 2, DATE '2024-02-28', 130.00); -- 2*30 + 50 = 110

-- Charlie: single month burst
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (3001, 3, DATE '2024-03-01', 51.00); -- 1 point
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (3002, 3, DATE '2024-03-02', 101.00); -- 2*1 + 50 = 52
INSERT INTO purchases (id, customer_id, purchase_date, price) VALUES (3003, 3, DATE '2024-03-03', 150.00); -- 2*50 + 50 = 150
