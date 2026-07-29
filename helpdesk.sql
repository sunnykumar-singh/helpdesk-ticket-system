CREATE DATABASE IF NOT EXISTS helpdesk;
USE helpdesk;

CREATE TABLE tickets (
    id INT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    status VARCHAR(20) NOT NULL
);