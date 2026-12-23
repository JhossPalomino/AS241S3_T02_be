
-- Categorías
INSERT INTO category (category_name, active) VALUES ('Medicamento en tableta', 'A');
INSERT INTO category (category_name, active) VALUES ('Jarabe', 'A');
INSERT INTO category (category_name, active) VALUES ('Medicamento inyectable', 'A');
INSERT INTO category (category_name, active) VALUES ('Suplemento alimenticio', 'A');
INSERT INTO category (category_name, active) VALUES ('Producto natural', 'A');
INSERT INTO category (category_name, active) VALUES ('Apto para niños', 'A');
INSERT INTO category (category_name, active) VALUES ('Cuidado personal', 'A');

-- Productos
INSERT INTO product (id_category, product_name, description, price, stock, expiration_date)
VALUES (1, 'Paracetamol', 'Analgesico y antipiretico', 4.50, 100, TO_DATE('2025-12-31', 'YYYY-MM-DD'));
INSERT INTO product (id_category, product_name, description, price, stock, expiration_date)
VALUES (2, 'Ibuprofeno', 'Antiinflamatorio no esteroideo', 6.80, 200, TO_DATE('2026-06-15', 'YYYY-MM-DD'));

-- Usuarios
INSERT INTO usuario (names, last_names, email, phone_number, user_type, active, dni, registration_date, document_type, document_number)
VALUES ('Carlos', 'Gonzalez', 'carlosg@email.com', '987654321', 'C', 'A', '12345678', TO_DATE('2025-05-01', 'YYYY-MM-DD'), 'CC', '73829145');
INSERT INTO usuario (names, last_names, email, phone_number, user_type, active, dni, registration_date, document_type, document_number)
VALUES ('Maria', 'Fernandez', 'mariaf@email.com', '956789432', 'A', 'A', '87654321', TO_DATE('2024-02-09', 'YYYY-MM-DD'), 'PASAPORTE', 'P12345678');

-- Órdenes
INSERT INTO "order" (id_user, status, order_date, total, payment_method, active)
VALUES (1, 'P', TO_TIMESTAMP('2025-05-03 14:30:00', 'YYYY-MM-DD HH24:MI:SS'), 18.50, 'T', 'A');
INSERT INTO "order" (id_user, status, order_date, total, payment_method, active)
VALUES (2, 'C', TO_TIMESTAMP('2025-05-04 10:15:00', 'YYYY-MM-DD HH24:MI:SS'), 9.50, 'F', 'A');

-- Detalles de orden
INSERT INTO order_details (id_order, id_product, quantity, subtotal, active)
VALUES (1, 1, 2, 9.00, 'A');
INSERT INTO order_details (id_order, id_product, quantity, subtotal, active)
VALUES (1, 1, 1, 5.00, 'A');
INSERT INTO order_details (id_order, id_product, quantity, subtotal, active)
VALUES (2, 1, 1, 9.50, 'A');