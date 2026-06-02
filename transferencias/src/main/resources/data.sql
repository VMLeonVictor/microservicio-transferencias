-- Cuentas iniciales
INSERT INTO cuentas (id, numero_cuenta, cliente_id, saldo) VALUES
  (1, '123456', 'C001', 50000.00),
  (2, '654321', 'C002', 75000.00),
  (3, '789012', 'C003', 100000.00);

-- Transferencias iniciales
INSERT INTO transferencias (id, cuenta_origen, cuenta_destino, monto, comision, concepto, cliente_id) VALUES
  ('T001', '123456', '654321', 15000.00, 0.00, 'Pago colegiatura', 'C001'),
  ('T002', '654321', '789012', 60000.00, 300.00, 'Compra automóvil', 'C002'),
  ('T003', '789012', '123456', 25000.00, 0.00, 'Pago servicios', 'C003');