USE core_line_test;

DELIMITER $$

DROP PROCEDURE IF EXISTS GetCurrentBatchNumberPerMachineEnabledByProductionSite$$
CREATE PROCEDURE GetCurrentBatchNumberPerMachineEnabledByProductionSite()
BEGIN
    SELECT
        ps.id AS production_site_id,
        m.id AS machine_id,
        m.name AS machine_name,
        COALESCE(MAX(mb.batch_number), m.initial_batch_number) AS current_batch_number
    FROM machine AS m
    JOIN production_site AS ps ON ps.id = m.production_site_id
    LEFT JOIN machine_batch AS mb ON mb.machine_id = m.id
    WHERE m.enabled = TRUE
    GROUP BY ps.id, m.id, m.name, m.initial_batch_number
    ORDER BY ps.id, current_batch_number DESC;
END$$

DELIMITER ;

CALL GetCurrentBatchNumberPerMachineEnabledByProductionSite();

DELIMITER $$

DROP PROCEDURE IF EXISTS GetCurrentBatchNumberPerMachineEnabledByProductionSiteID$$
CREATE PROCEDURE GetCurrentBatchNumberPerMachineEnabledByProductionSiteID(
    IN p_site_id BIGINT
)
BEGIN
    SELECT
        ps.id AS production_site_id,
        m.id AS machine_id,
        m.name AS machine_name,
        COALESCE(MAX(mb.batch_number), m.initial_batch_number) AS current_batch_number
    FROM machine AS m
    JOIN production_site AS ps ON ps.id = m.production_site_id
    LEFT JOIN machine_batch AS mb ON mb.machine_id = m.id
    WHERE m.enabled = TRUE
      AND ps.id = p_site_id
    GROUP BY ps.id, m.id, m.name, m.initial_batch_number
    ORDER BY current_batch_number DESC;
END$$

DELIMITER ;

CALL GetCurrentBatchNumberPerMachineEnabledByProductionSiteID(1);
CALL GetCurrentBatchNumberPerMachineEnabledByProductionSiteID(2);

DELIMITER $$

DROP PROCEDURE IF EXISTS GetConversionFormatPerMachine$$
CREATE PROCEDURE GetConversionFormatPerMachine()
BEGIN
    SELECT
        m.id AS machine_id,
        m.name AS machine_name,
        cf.format_key AS format_key
    FROM machine AS m
    JOIN conversion_format AS cf ON cf.id = m.conversion_format_id
    WHERE m.conversion_format_id IS NOT NULL;
END$$

DELIMITER ;

CALL GetConversionFormatPerMachine();

DELIMITER $$

DROP PROCEDURE IF EXISTS GetConversionFormatPerMachineByID$$
CREATE PROCEDURE GetConversionFormatPerMachineByID(
    IN p_machine_id BIGINT
)
BEGIN
    SELECT
        m.id AS machine_id,
        m.name AS machine_name,
        cf.format_key AS format_key
    FROM machine AS m
    JOIN conversion_format AS cf ON cf.id = m.conversion_format_id
    WHERE m.id = p_machine_id
      AND m.conversion_format_id IS NOT NULL;
END$$

DELIMITER ;

CALL GetConversionFormatPerMachineByID(1);
CALL GetConversionFormatPerMachineByID(2);
CALL GetConversionFormatPerMachineByID(3);