DROP DATABASE IF EXISTS imemodb;
DROP USER IF EXISTS imemouser;
CREATE USER imemouser WITH PASSWORD 's5!KIQcqR3Ga]k-43HIty+KsAs1';
CREATE DATABASE imemodb
    WITH OWNER = imemouser
    ENCODING = 'UTF8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1;
GRANT CONNECT ON DATABASE imemodb TO imemouser;
\c imemodb;
CREATE SCHEMA on10;
CREATE SEQUENCE on10.i_memo_num_seq START WITH 1 NO CYCLE;
CREATE TABLE on10.i_memos (
    num INTEGER PRIMARY KEY,
    body VARCHAR(4096),
    due_date  DATE,
    done CHAR(1)
);
GRANT USAGE ON SCHEMA on10 TO imemouser;
GRANT ALL ON on10.i_memo_num_seq TO imemouser;
GRANT SELECT, INSERT, UPDATE, DELETE ON on10.i_memos TO imemouser;
ALTER USER imemouser SET search_path TO on10;
