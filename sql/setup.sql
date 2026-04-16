-- ============================================================
-- Emergency Response Database - SQL Setup Script
-- ============================================================

CREATE DATABASE IF NOT EXISTS emergency_response_db;
USE emergency_response_db;

-- ============================================================
-- TABLE: incidents
-- ============================================================
CREATE TABLE IF NOT EXISTS incidents (
    incident_id    INT PRIMARY KEY,
    location       VARCHAR(100)  NOT NULL,
    emergency_type VARCHAR(50)   NOT NULL,
    date_time      DATETIME      NOT NULL,
    severity       VARCHAR(20)   NOT NULL
);

-- ============================================================
-- TABLE: response_team
-- ============================================================
CREATE TABLE IF NOT EXISTS response_team (
    team_id        INT PRIMARY KEY,
    team_name      VARCHAR(100)  NOT NULL,
    contact_number VARCHAR(15)   NOT NULL
);

-- ============================================================
-- TABLE: dispatch  (links incidents <-> response_team)
-- ============================================================
CREATE TABLE IF NOT EXISTS dispatch (
    dispatch_id INT PRIMARY KEY AUTO_INCREMENT,
    incident_id INT NOT NULL,
    team_id     INT NOT NULL,
    FOREIGN KEY (incident_id) REFERENCES incidents(incident_id)  ON DELETE CASCADE,
    FOREIGN KEY (team_id)     REFERENCES response_team(team_id)  ON DELETE CASCADE
);

-- ============================================================
-- SAMPLE DATA
-- ============================================================
INSERT INTO incidents VALUES
(1, '123 Main St',      'Fire',    '2024-01-15 08:30:00', 'High'),
(2, '456 Oak Ave',      'Medical', '2024-01-16 14:15:00', 'Critical'),
(3, '789 Pine Rd',      'Police',  '2024-01-17 22:45:00', 'Medium'),
(4, 'City Hall Plaza',  'Fire',    '2024-01-18 11:00:00', 'Low'),
(5, 'Downtown Bridge',  'Medical', '2024-01-19 09:20:00', 'High');

INSERT INTO response_team VALUES
(1, 'Alpha Fire Unit',    '555-0101'),
(2, 'Beta Medical Squad', '555-0202'),
(3, 'Gamma Police Force', '555-0303');

INSERT INTO dispatch (incident_id, team_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 1),
(5, 2);

-- ============================================================
-- TEST QUERIES
-- ============================================================
SELECT * FROM incidents;
SELECT * FROM response_team;
SELECT
    d.dispatch_id,
    i.incident_id,
    i.location,
    i.emergency_type,
    t.team_name,
    t.contact_number
FROM dispatch d
JOIN incidents     i ON d.incident_id = i.incident_id
JOIN response_team t ON d.team_id     = t.team_id;
