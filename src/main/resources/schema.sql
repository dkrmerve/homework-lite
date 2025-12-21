-- Employees
CREATE TABLE IF NOT EXISTS employees (
                                         id BIGINT NOT NULL AUTO_INCREMENT,
                                         name VARCHAR(120) NOT NULL,
    role VARCHAR(120) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id)
    ) ENGINE=InnoDB;

-- Events
CREATE TABLE IF NOT EXISTS events (
                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                      employee_id BIGINT NOT NULL,
                                      type VARCHAR(20) NOT NULL,
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_events_employee
    FOREIGN KEY (employee_id) REFERENCES employees(id)
    ON DELETE CASCADE
    ) ENGINE=InnoDB;

-- Index (MySQL 8: no "IF NOT EXISTS" support for CREATE INDEX)
SET @db := DATABASE();
SET @idx_exists := (
  SELECT COUNT(1)
  FROM information_schema.statistics
  WHERE table_schema = @db
    AND table_name = 'events'
    AND index_name = 'idx_events_emp_time'
);

SET @sql := IF(
  @idx_exists = 0,
  'CREATE INDEX idx_events_emp_time ON events(employee_id, timestamp)',
  'SELECT 1'
);

PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;
