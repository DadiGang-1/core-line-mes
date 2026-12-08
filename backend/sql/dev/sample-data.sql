USE core_line_test;

INSERT INTO production_site (id, name, address, enabled, created_at, updated_at) VALUES
(1, 'Santeny', 'Santeny', true, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(2, 'Le Plessis-Pâté', 'Le Plessis-Pâté', false, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000');

INSERT INTO conversion_format (id, format_key, name, version, input_extension, output_extension, handler_key, handler_version, settings_json, enabled, created_at) VALUES
(4, 'dubus-xml-lot', 'DUBUS_V1', 1, '.xml', '.lot', 'dubus-lot', '1.0.0', '{}', false, '2026-12-08 08:00:00.000000'),
(1, 'dubus-lot-lot', 'DUBUS_V2', 2, '.lot', '.lot', 'dubus-lot', '1.0.0', '{}', true, '2026-12-08 08:00:00.000000'),
(2, 'mvr-lot-lot', 'MVR_V1', 1, '.lot', '.lot', 'mvr-lot', '1.0.0', '{}', true, '2026-12-08 08:00:00.000000'),
(5, 'graf-xml-wel', 'GRAF_V1', 1, '.xml', '.wel', 'graf-wel', '1.0.0', '{}', false, '2026-12-08 08:00:00.000000'),
(6, 'graf-xml-wel', 'GRAF_V2', 2, '.xml', '.wel', 'graf-wel', '1.0.0', '{}', false, '2026-12-08 08:00:00.000000'),
(3, 'graf-lot-wel', 'GRAF_V3', 3, '.lot', '.wel', 'graf-wel', '1.0.0', '{}', true, '2026-12-08 08:00:00.000000');

INSERT INTO machine (id, production_site_id, conversion_format_id, name, initial_batch_number, enabled, created_at, updated_at) VALUES
(1, 1, 1, 'DUBUS', 0, true, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(2, 1, 2, 'MVR', 0, true, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(3, 1, 3, 'GRAF', 0, true, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(4, 1, null, 'P1000', 0, false, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(5, 2, null, 'FAZ_IV', 0, false, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000'),
(6, 2, null, 'GRAF', 0, false, '2026-12-08 08:00:00.000000', '2026-12-08 08:00:00.000000');

INSERT INTO machine_batch (id, machine_id, batch_number, status, opened_at, closed_at, updated_at) VALUES
(1, 1, 0, 'PAUSED', null, null, '2026-12-08 08:00:00.000000'),
(2, 2, 0, 'PAUSED', null, null, '2026-12-08 08:00:00.000000'),
(3, 3, 0, 'PAUSED', null, null, '2026-12-08 08:00:00.000000');

INSERT INTO machine_rotation_config (id, machine_id, traverse, meneau, side_3, side_4, f1, f2, f4, output_code, processing_condition) VALUES
(1 , 3, false, false, false, true, false, false, false, '1432', '0001000'),
(2 , 3, false, false, false, true, true, false, false, '2143', '0001100'),
(3 , 3, false, false, false, true, false, true, false, '3214', '0001010'),
(4 , 3, false, false, false, true, false, false, true, '1432', '0001001'),
(5 , 3, true, false, false, true, false, false, false, '43215', '1001000'),
(6 , 3, true, false, false, true, true, false, false, '21435', '1001100'),
(7 , 3, true, false, false, true, false, true, false, '43215', '1001010'),
(8 , 3, true, false, false, true, false, false, true, '43215', '1001001'),
(9 , 3, false, true, false, true, false, false, false, '14325', '0101000'),
(10, 3, false, true, false, true, true, false, false, '14325', '0101100'),
(11, 3, false, true, false, true, false, true, false, '32145', '0101010'),
(12, 3, false, true, false, true, false, false, true, '14325', '0101001'),
(13, 3, false, false, true, false, false, false, false, '432', '0010000'),
(14, 3, true, false, true, false, false, false, false, '4325', '1010000');

INSERT INTO machine_directory_config (id, machine_id, watch_directory, generation_directory, enabled, last_scan_at, updated_at) VALUES
(1, 1, 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_Dubus\\Source', 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_Dubus\\generation', true, null, '2026-12-08 08:00:00.000000'),
(2, 2, 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_MVR\\source', 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_MVR\\generation', true, null, '2026-12-08 08:00:00.000000'),
(3, 3, 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_Graf\\source', 'C:\\Users\\david\\OneDrive - ALU PVC CREATION\\Bureau\\LOT_Graf\\generation', true, null, '2026-12-08 08:00:00.000000');
